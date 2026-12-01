package si.unilj.fri.prpo.katalog.api.vir;

import java.net.URI;

import jakarta.ws.rs.core.Response;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;

import si.unilj.fri.prpo.katalog.api.JediApi;
import si.unilj.fri.prpo.katalog.api.model.NovaJed;
import si.unilj.fri.prpo.katalog.api.model.SeznamJedi;
import si.unilj.fri.prpo.katalog.api.model.SpremembaJedi;
import si.unilj.fri.prpo.katalog.api.model.Cena;
import si.unilj.fri.prpo.katalog.services.Jed;
import si.unilj.fri.prpo.katalog.services.JediStoritev;
import si.unilj.fri.prpo.katalog.services.PodatkiJedi;

@ApplicationScoped
public class JediVir implements JediApi {
    private final JediStoritev storitev;

    @Inject 
    JediVir(JediStoritev storitev) {
        this.storitev = storitev;
    }
    
    @Override 
    public Response dodajJed(String restavracijaId, NovaJed novaJed) {
        Jed jed = storitev.dodaj(restavracijaId, new PodatkiJedi(
            novaJed.getIme(),
            novaJed.getOpis(),
            novaJed.getCena().getZnesek(),
            novaJed.getCena().getValuta().toString(),
            novaJed.getRazpolozljiva()
        ));

        URI lokacija = URI.create("/v1/restavracije/" + restavracijaId + "/jedi/" + jed.id());
        return Response.created(lokacija).entity(vDto(jed)).build();
    }

    @Override 
    public Response izbrisiJed(String restavracijaId, String jedId) {
        storitev.izbrisi(restavracijaId, jedId);
        return Response.noContent().build();
    }

    @Override 
    public Response podrobnostiJedi(String restavracijaId, String jedId) {
        Jed jed = storitev.najdi(restavracijaId, jedId);
        return Response.ok(vDto(jed)).header("ETag", etag(jed)).build();
    }

    @Override 
    public Response seznamJedi(String restavracijaId) {
        SeznamJedi seznam = new SeznamJedi().items(
            storitev.seznam(restavracijaId).stream()
            .map(JediVir::vDto)
            .toList()
        );

        return Response.ok(seznam).build();
    }

    @Override 
    public Response spremeniJed(String restavracijaId, String jedId, SpremembaJedi spremembaJedi, String ifMatch) {
        storitev.najdi(restavracijaId, jedId);
        if (ifMatch == null || ifMatch.isBlank()) {
            throw new WebApplicationException("Manjka glava If-Match.", Response.Status.PRECONDITION_REQUIRED);
        }

        Cena cena = spremembaJedi.getCena();
        PodatkiJedi sprememba = new PodatkiJedi(
            spremembaJedi.getIme(),
            spremembaJedi.getOpis(),
            cena == null ? null : cena.getZnesek(),
            cena == null ? null : cena.getValuta().toString(),
            spremembaJedi.getRazpolozljiva()
        );

        Jed jed = storitev.spremeni(restavracijaId, jedId, sprememba, ifMatch.replace("\"", ""));
        return Response.ok(vDto(jed)).header("ETag", etag(jed)).build();
    }

    private static String etag(Jed jed) {
        return "\"" + jed.verzija() + "\"";
    }

    private static si.unilj.fri.prpo.katalog.api.model.Jed vDto(Jed jed) {
        return new si.unilj.fri.prpo.katalog.api.model.Jed()
        .id(jed.id())
        .ime(jed.ime())
        .opis(jed.opis())
        .cena(new Cena().znesek(jed.znesek()).valuta(Cena.ValutaEnum.fromValue(jed.valuta())))
        .razpolozljiva(jed.razpolozljiva());
    }
}