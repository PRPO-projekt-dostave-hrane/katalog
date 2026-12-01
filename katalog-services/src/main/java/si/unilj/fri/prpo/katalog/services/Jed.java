package si.unilj.fri.prpo.katalog.services;

import si.unilj.fri.prpo.katalog.persistence.JedEntiteta;

public record Jed(String id, String ime, String opis, String znesek, String valuta, boolean razpolozljiva) {

    static Jed vDomeno(JedEntiteta e) {
        return new Jed(e.getId(), e.getIme(), e.getOpis(), e.getZnesek(), e.getValuta(), e.getRazpolozljiva());
    }

    public String verzija() {
        return Integer.toHexString(hashCode());
    }
}
