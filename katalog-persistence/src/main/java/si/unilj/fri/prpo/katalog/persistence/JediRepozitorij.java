package si.unilj.fri.prpo.katalog.persistence;

import java.util.List;
import java.util.Optional;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class JediRepozitorij implements PanacheRepositoryBase<JedEntiteta, String> {
    
    public Optional<JedEntiteta> najdi(String restavracijaId, String jedId) {
        return find("restavracijaId = ?1 and id = ?2", restavracijaId, jedId).firstResultOptional();
    }

    public List<JedEntiteta> poRestavraciji(String restavracijaId) {
        return list("restavracijaId", Sort.by("id"), restavracijaId);
    }

    public void shrani(JedEntiteta jed) {
        persist(jed);
    }

    public boolean izbrisi(String restavracijaId, String jedId) {
        return delete("restavracijaId = ?1 and id = ?2", restavracijaId, jedId) > 0;
    }
}
