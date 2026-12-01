package si.unilj.fri.prpo.katalog.persistence;

import java.math.BigDecimal;

public class RestavracijaEntiteta {
    private String id;
    private String ime;
    private String kuhinja;
    private String naslov;
    private BigDecimal povprecnaOcena;

    public RestavracijaEntiteta() {}

    public RestavracijaEntiteta(String id, String ime, String kuhinja, String naslov, BigDecimal povprecnaOcena) {
        this.id = id;
        this.ime = ime;
        this.kuhinja = kuhinja;
        this.naslov = naslov;
        this.povprecnaOcena = povprecnaOcena;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getKuhinja() {
        return kuhinja;
    }

    public void setKuhinja(String kuhinja) {
        this.kuhinja = kuhinja;
    }

    public String getNaslov() {
        return naslov;
    }

    public void setNaslov(String naslov) {
        this.naslov = naslov;
    }

    public BigDecimal getPovprecnaOcena() {
        return povprecnaOcena;
    }

    public void setPovprecnaOcena(BigDecimal povprecnaOcena) {
        this.povprecnaOcena = povprecnaOcena;
    }
}