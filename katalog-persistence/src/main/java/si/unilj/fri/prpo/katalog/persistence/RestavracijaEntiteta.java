package si.unilj.fri.prpo.katalog.persistence;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "restavracija")
public class RestavracijaEntiteta {

    @Id
    @Column(length = 64)
    private String id;

    @Column(nullable = false, length = 120)
    private String ime;

    @Column(nullable = false, length = 60)
    private String kuhinja;

    @Column(nullable = false, length = 200)
    private String naslov;

    @Column(name = "povprecna_ocena", precision = 2, scale = 1)
    private BigDecimal povprecnaOcena;

    protected  RestavracijaEntiteta() {}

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof RestavracijaEntiteta r && id != null && id.equals(r.id);
    }

    @Override
    public int hashCode() {
        return RestavracijaEntiteta.class.hashCode();
    }
}