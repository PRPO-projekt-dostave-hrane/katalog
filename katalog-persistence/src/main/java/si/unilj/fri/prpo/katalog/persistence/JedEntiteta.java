package si.unilj.fri.prpo.katalog.persistence;

public class JedEntiteta {
    private String id;
    private String restavracijaId;
    private String ime; 
    private String opis;
    private String znesek;
    private String valuta;
    private boolean razpolozljiva;

    public JedEntiteta() {}

    public JedEntiteta(String id, String restavracijaId, String ime, String opis, String znesek, String valuta, boolean razpolozljiva) {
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

    public String getZnesek() {
        return znesek;
    }

    public void setZnesek(String znesek) {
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
}
