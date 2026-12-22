package si.unilj.fri.prpo.katalog.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;
import java.math.BigDecimal;

import jakarta.persistence.OptimisticLockException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import si.unilj.fri.prpo.katalog.persistence.JedEntiteta;
import si.unilj.fri.prpo.katalog.persistence.JediRepozitorij;
import si.unilj.fri.prpo.katalog.persistence.RestavracijeRepozitorij;
import si.unilj.fri.prpo.katalog.services.izjeme.NiNajdenoException;
import si.unilj.fri.prpo.katalog.services.izjeme.VerzijaException;

@ExtendWith(MockitoExtension.class)
class JediStoritevTest {

    @Mock
    JediRepozitorij jedi;

    @Mock
    RestavracijeRepozitorij restavracije;

    JediStoritev storitev;

    @BeforeEach
    void pripravi() {
        storitev = new JediStoritev(jedi, restavracije);
    }

    private JedEntiteta margherita() {
        return new JedEntiteta("j-1", "r-1", "Margherita", "Paradižnikova omaka", new BigDecimal("9.50"), "EUR", true);
    }

    @Test
    void seznamNeobstojeceRestavracijeVrzeNiNajdeno() {
        when(restavracije.obstaja("r-99")).thenReturn(false);

        assertThrows(NiNajdenoException.class, () -> storitev.seznam("r-99"));
        verify(jedi, never()).poRestavraciji(anyString());
    }

    @Test
    void seznamVrneJediRestavracije() {
        when(restavracije.obstaja("r-1")).thenReturn(true);
        when(jedi.poRestavraciji("r-1")).thenReturn(List.of(margherita()));

        List<Jed> seznam = storitev.seznam("r-1");

        assertEquals(1, seznam.size());
        assertEquals("Margherita", seznam.get(0).ime());
    }

    @Test
    void najdiNeobstojecoJedVrzeNiNajdeno() {
        when(restavracije.obstaja("r-1")).thenReturn(true);
        when(jedi.najdi("r-1", "j-99")).thenReturn(Optional.empty());

        assertThrows(NiNajdenoException.class, () -> storitev.najdi("r-1", "j-99"));
    }

    @Test
    void dodajShraniJedVRestavracijo() {
        when(restavracije.obstaja("r-1")).thenReturn(true);

        Jed jed = storitev.dodaj("r-1", new PodatkiJedi("Calzone", null, "11.00", "EUR", true));

        ArgumentCaptor<JedEntiteta> shranjeno = ArgumentCaptor.forClass(JedEntiteta.class);
        verify(jedi).shrani(shranjeno.capture());
        assertEquals("r-1", shranjeno.getValue().getRestavracijaId());
        assertEquals("Calzone", shranjeno.getValue().getIme());
        assertTrue(jed.id().startsWith("j-"));
    }

    @Test
    void dodajVNeobstojecoRestavracijoVrzeNiNajdeno() {
        when(restavracije.obstaja("r-99")).thenReturn(false);

        assertThrows(NiNajdenoException.class,
                () -> storitev.dodaj("r-99", new PodatkiJedi("Calzone", null, "11.00", "EUR", true)));
        verify(jedi, never()).shrani(any());
    }

    @Test
    void izbrisiNeobstojecoJedVrzeNiNajdeno() {
        when(restavracije.obstaja("r-1")).thenReturn(true);
        when(jedi.izbrisi("r-1", "j-99")).thenReturn(false);

        assertThrows(NiNajdenoException.class, () -> storitev.izbrisi("r-1", "j-99"));
    }

    @Test
    void spremeniZNapacnoVerzijoVrzeVerzijaInNeSpremeni() {
        JedEntiteta entiteta = margherita();
        when(restavracije.obstaja("r-1")).thenReturn(true);
        when(jedi.najdi("r-1", "j-1")).thenReturn(Optional.of(entiteta));

        assertThrows(VerzijaException.class, () -> storitev.spremeni("r-1", "j-1",
                new PodatkiJedi("Nova", null, null, null, null), "napacna"));
        assertEquals("Margherita", entiteta.getIme());
    }

    @Test
    void socasnaSpremembaObFlushVrzeVerzija() {
        JedEntiteta entiteta = margherita();
        String verzija = String.valueOf(entiteta.getVerzija());
        when(restavracije.obstaja("r-1")).thenReturn(true);
        when(jedi.najdi("r-1", "j-1")).thenReturn(Optional.of(entiteta));
        doThrow(new OptimisticLockException()).when(jedi).flush();

        assertThrows(VerzijaException.class, () -> storitev.spremeni("r-1", "j-1",
                new PodatkiJedi("Nova", null, null, null, null), verzija));
    }

    @Test
    void spremeniSPravoVerzijoSpremeniLePodanaPolja() {
        JedEntiteta entiteta = margherita();
        String verzija = String.valueOf(entiteta.getVerzija());
        when(restavracije.obstaja("r-1")).thenReturn(true);
        when(jedi.najdi("r-1", "j-1")).thenReturn(Optional.of(entiteta));

        Jed jed = storitev.spremeni("r-1", "j-1",
                new PodatkiJedi("Nova", null, null, null, null), verzija);

        assertEquals("Nova", jed.ime());
        assertEquals("Paradižnikova omaka", jed.opis());
        assertEquals("9.50", jed.znesek());
        assertEquals("EUR", jed.valuta());
        assertTrue(jed.razpolozljiva());
    }

    @Test
    void spremembaZneskaBrezValuteOhraniValuto() {
        JedEntiteta entiteta = margherita();
        String verzija = String.valueOf(entiteta.getVerzija());
        when(restavracije.obstaja("r-1")).thenReturn(true);
        when(jedi.najdi("r-1", "j-1")).thenReturn(Optional.of(entiteta));

        Jed jed = storitev.spremeni("r-1", "j-1",
                new PodatkiJedi(null, null, "12.00", null, null), verzija);

        assertEquals("12.00", jed.znesek());
        assertEquals("EUR", jed.valuta());
        assertEquals("Margherita", jed.ime());
        assertEquals("Paradižnikova omaka", jed.opis());
        assertTrue(jed.razpolozljiva());
    }
}
