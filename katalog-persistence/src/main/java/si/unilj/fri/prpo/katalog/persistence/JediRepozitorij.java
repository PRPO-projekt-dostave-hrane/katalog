package si.unilj.fri.prpo.katalog.persistence;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class JediRepozitorij {
    private final Map<String, JedEntiteta> jedi = new ConcurrentHashMap<>();

    public JediRepozitorij() {
        shrani(new JedEntiteta("j-1", "r-1", "Margherita",
                "Paradižnikova omaka, mocarela, bazilika", "9.50", "EUR", true));
        shrani(new JedEntiteta("j-2", "r-1", "Tiramisu",
                null, "5.00", "EUR", true));
    }

    public Optional<JedEntiteta> najdi(String restavracijaId, String jedId) {
        return Optional.ofNullable(jedi.get(jedId))
        .filter(j -> j.getRestavracijaId().equals(restavracijaId));
    }

    public List<JedEntiteta> poRestavraciji(String restavracijaId) {
        return jedi.values().stream()
        .filter(j -> j.getRestavracijaId().equals(restavracijaId))
        .sorted(Comparator.comparing(JedEntiteta::getId))
        .toList();
    }

    public void shrani(JedEntiteta jed) {
        jedi.put(jed.getId(), jed);
    }

    public boolean izbrisi(String restavracijaId, String jedId) {
        return najdi(restavracijaId, jedId)
        .map(j -> jedi.remove(jedId, j))
        .orElse(false);
    }
}
