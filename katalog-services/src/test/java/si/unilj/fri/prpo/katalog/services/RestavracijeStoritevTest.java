package si.unilj.fri.prpo.katalog.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import si.unilj.fri.prpo.katalog.persistence.RestavracijaEntiteta;
import si.unilj.fri.prpo.katalog.persistence.RestavracijeRepozitorij;
import si.unilj.fri.prpo.katalog.services.izjeme.NiNajdenoException;

@ExtendWith(MockitoExtension.class)
class RestavracijeStoritevTest {
    
    @Mock
    RestavracijeRepozitorij repozitorij;

    RestavracijeStoritev storitev;

    @BeforeEach
    void pripravi() {
        storitev = new RestavracijeStoritev(repozitorij);
    }

    private RestavracijaEntiteta napoli() {
        return new RestavracijaEntiteta("r-1", "Pizzeria Napoli", "italijanska", "Italijanska ulica 23", new BigDecimal("4.6"));
    }

    @Test
    void seznamVrneRestavracijeIzRepozitorija() {
        when(repozitorij.poisci("italijanska", 10, 0)).thenReturn(List.of(napoli()));

        List<Restavracija> seznam = storitev.seznam("italijanska", 10, 0);

        assertEquals(1, seznam.size());
        assertEquals("r-1", seznam.get(0).id());
        assertEquals("Pizzeria Napoli", seznam.get(0).ime());
    }

    @Test
    void najdiVrneRestavracijo() {
        when(repozitorij.najdi("r-1")).thenReturn(Optional.of(napoli()));

        Restavracija restavracija = storitev.najdi("r-1");

        assertEquals("italijanska", restavracija.kuhinja());
        assertEquals(new BigDecimal("4.6"), restavracija.povprecnaOcena());
    }

    @Test
    void najdiNeobstojecoVrzeNiNajdeno() {
        when(repozitorij.najdi("r-99")).thenReturn(Optional.empty());

        assertThrows(NiNajdenoException.class, () -> storitev.najdi("r-99"));
    }
}
