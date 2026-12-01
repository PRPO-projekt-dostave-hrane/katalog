package si.unilj.fri.prpo.katalog.services;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import si.unilj.fri.prpo.katalog.persistence.RestavracijeRepozitorij;
import si.unilj.fri.prpo.katalog.services.izjeme.NiNajdenoException;

@ApplicationScoped
public class RestavracijeStoritev {
    private final RestavracijeRepozitorij repozitorij;

    @Inject
    RestavracijeStoritev(RestavracijeRepozitorij repozitorij) {
        this.repozitorij = repozitorij;
    }

    public List<Restavracija> seznam(String kuhinja, int limit, int offset) {
        return repozitorij.poisci(kuhinja, limit, offset).stream()
        .map(Restavracija::vDomeno)
        .toList();
}

    public Restavracija najdi(String id) {
        return repozitorij.najdi(id)
        .map(Restavracija::vDomeno)
        .orElseThrow(() -> new NiNajdenoException("Restavracija ni bila najdena."));
    }
}
