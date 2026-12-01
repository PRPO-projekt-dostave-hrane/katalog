package si.unilj.fri.prpo.katalog.services.izjeme;

public abstract class DomenskaException extends RuntimeException {
    protected DomenskaException(String sporocilo) {
        super(sporocilo);
    }
}
