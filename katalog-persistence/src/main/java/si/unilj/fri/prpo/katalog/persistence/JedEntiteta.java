package si.unilj.fri.prpo.katalog.persistence;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "jed")
public class JedEntiteta {

    @Id
    @Column(length = 64)
    private String id;

    @Column(name = "restavracija_id", nullable = false, length = 64)
    private String restavracijaId;

    @Column(nullable = false, length = 120)
    private String ime;

    @Column(length = 500)
    private String opis;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal znesek;

    @Column(nullable = false, length = 3)
    private String valuta;

    @Column(nullable = false)
    private boolean razpolozljiva;

    @Version
    private long verzija;

    protected JedEntiteta() {}

    public JedEntiteta(String id, String restavracijaId, String ime, String opis, BigDecimal znesek, String valuta, boolean razpolozljiva) {
        this.id = id;
        this.restavracijaId = restavracijaId;
        this.ime = ime;
        this.opis = opis;
        this.znesek = znesek;
        this.valuta = valuta;
        this.razpolozljiva = razpolozljiva;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRestavracijaId() {
        return restavracijaId;
    }

    public void setRestavracijaId(String restavracijaId) {
        this.restavracijaId = restavracijaId;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public BigDecimal getZnesek() {
        return znesek;
    }

    public void setZnesek(BigDecimal znesek) {
        this.znesek = znesek;
    }

    public String getValuta() {
        return valuta;
    }

    public void setValuta(String valuta) {
        this.valuta = valuta;
    }

    public boolean getRazpolozljiva() {
        return razpolozljiva;
    }

    public void setRazpolozljiva(boolean razpolozljiva) {
        this.razpolozljiva = razpolozljiva;
    }

    public long getVerzija() {
        return verzija;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof JedEntiteta j && id != null && id.equals(j.id);
    }

    @Override
    public int hashCode() {
        return JedEntiteta.class.hashCode();
    }
}
