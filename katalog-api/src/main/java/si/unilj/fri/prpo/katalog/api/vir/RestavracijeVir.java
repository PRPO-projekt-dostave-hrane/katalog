package si.unilj.fri.prpo.katalog.api.vir;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.Response;

import si.unilj.fri.prpo.katalog.api.RestavracijeApi;
import si.unilj.fri.prpo.katalog.api.model.SeznamRestavracij;
import si.unilj.fri.prpo.katalog.services.Restavracija;
import si.unilj.fri.prpo.katalog.services.RestavracijeStoritev;

@ApplicationScoped
public class RestavracijeVir implements RestavracijeApi {
    private final RestavracijeStoritev storitev;

    @Inject 
    RestavracijeVir(RestavracijeStoritev storitev) {
        this.storitev = storitev;
    }

    @Override
    public Response seznamRestavracij(String kuhinja, Integer limit, Integer offset) {
        SeznamRestavracij seznam = new SeznamRestavracij().items(
            storitev.seznam(kuhinja, limit, offset).stream()
            .map(RestavracijeVir::vDto)
            .toList()
        );
        return Response.ok(seznam).build();
    }

    @Override
    public Response podrobnostiRestavracije(String restavracijaId) {
        return Response.ok(vDto(storitev.najdi(restavracijaId))).build();
    }

    private static si.unilj.fri.prpo.katalog.api.model.Restavracija vDto(Restavracija r) {
        return new si.unilj.fri.prpo.katalog.api.model.Restavracija()
        .id(r.id())
        .ime(r.ime())
        .kuhinja(r.kuhinja())
        .naslov(r.naslov())
        .povprecnaOcena(r.povprecnaOcena());
    }
}
