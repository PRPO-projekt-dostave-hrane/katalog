package si.unilj.fri.prpo.katalog.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import jakarta.transaction.Transactional;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.OptimisticLockException;

import si.unilj.fri.prpo.katalog.persistence.JedEntiteta;
import si.unilj.fri.prpo.katalog.persistence.JediRepozitorij;
import si.unilj.fri.prpo.katalog.persistence.RestavracijeRepozitorij;
import si.unilj.fri.prpo.katalog.services.izjeme.NiNajdenoException;
import si.unilj.fri.prpo.katalog.services.izjeme.VerzijaException;

@ApplicationScoped
public class JediStoritev {
    private final JediRepozitorij jedi;
    private final RestavracijeRepozitorij restavracije;

    @Inject
    JediStoritev(JediRepozitorij jedi, RestavracijeRepozitorij restavracije) {
        this.jedi = jedi;
        this.restavracije = restavracije;
    }

    public List<Jed> seznam(String restavracijaId) {
        preveriRestavracijo(restavracijaId);
        return jedi.poRestavraciji(restavracijaId).stream()
        .map(Jed::vDomeno)
        .toList();
    }

    public Jed najdi(String restavracijaId, String jedId) {
        JedEntiteta jed = najdiEntiteto(restavracijaId, jedId);
        return Jed.vDomeno(jed);
    }

    @Transactional
    public Jed dodaj(String restavracijaId, PodatkiJedi podatki) {
        preveriRestavracijo(restavracijaId);
        JedEntiteta jed = new JedEntiteta("j-" + UUID.randomUUID(), restavracijaId,
        podatki.ime(), podatki.opis(), new BigDecimal(podatki.znesek()), podatki.valuta(), podatki.razpolozljiva());
        jedi.shrani(jed);
        return Jed.vDomeno(jed);
    }

    @Transactional
    public void izbrisi(String restavracijaId, String jedId) {
        preveriRestavracijo(restavracijaId);
        if (!jedi.izbrisi(restavracijaId, jedId)) {
            throw new NiNajdenoException("Jed ni bila najdena.");
        }
    }

    @Transactional
    public Jed spremeni(String restavracijaId, String jedId, PodatkiJedi sprememba, String pricakovanaVerzija) {
        JedEntiteta jed = najdiEntiteto(restavracijaId, jedId);

        if (!String.valueOf(jed.getVerzija()).equals(pricakovanaVerzija)) {
            throw new VerzijaException("ETag se ne ujema s trenutno verzijo jedi.");
        }

        if (sprememba.ime() != null) {
            jed.setIme(sprememba.ime());
        }
        if (sprememba.opis() != null) {
            jed.setOpis(sprememba.opis());
        }
        if (sprememba.znesek() != null) {
            jed.setZnesek(new BigDecimal(sprememba.znesek()));
        }
        if (sprememba.valuta() != null) {
            jed.setValuta(sprememba.valuta());
        }
        if (sprememba.razpolozljiva() != null) {
            jed.setRazpolozljiva(sprememba.razpolozljiva());
        }

        try {
            jedi.flush();
        } catch (OptimisticLockException e) {
            throw new VerzijaException("Jed je medtem spremenil nekdo drug.");
        }
        return Jed.vDomeno(jed);
    }

    private void preveriRestavracijo(String restavracijaId) {
        if (!restavracije.obstaja(restavracijaId)) {
            throw new NiNajdenoException("Restavracija ni bila najdena.");
        }
    }

    private JedEntiteta najdiEntiteto(String restavracijaId, String jedId) {
        preveriRestavracijo(restavracijaId);
        return jedi.najdi(restavracijaId, jedId)
        .orElseThrow(() -> new NiNajdenoException("Jed ni bila najdena."));
    }
}