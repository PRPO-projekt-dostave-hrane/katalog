package si.unilj.fri.prpo.katalog.services;

import java.math.BigDecimal;

import si.unilj.fri.prpo.katalog.persistence.RestavracijaEntiteta;

public record Restavracija(String id, String ime, String kuhinja, String naslov, BigDecimal povprecnaOcena) {
    static Restavracija vDomeno(RestavracijaEntiteta e) {
        return new Restavracija(e.getId(), e.getIme(), e.getKuhinja(), e.getNaslov(), e.getPovprecnaOcena());
    }
}