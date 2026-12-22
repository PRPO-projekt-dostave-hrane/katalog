package si.unilj.fri.prpo.katalog.persistence;

import java.util.List;
import java.util.Optional;

import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class RestavracijeRepozitorij implements PanacheRepositoryBase<RestavracijaEntiteta, String> {
    
    public Optional<RestavracijaEntiteta> najdi(String id) {
        return findByIdOptional(id);
    }

    public boolean obstaja(String id) {
        return count("id", id) > 0;
    }

    public List<RestavracijaEntiteta> poisci(String kuhinja, int limit, int offset) {
        PanacheQuery<RestavracijaEntiteta> poizvedba = kuhinja == null ? findAll(Sort.by("id")) : find("kuhinja", Sort.by("id"), kuhinja);
        int zadnji = (int) Math.min((long) offset + limit - 1, Integer.MAX_VALUE);
        return poizvedba.range(offset, zadnji).list();
    }
}
