package si.unilj.fri.prpo.katalog.persistence;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class RestavracijeRepozitorij {
    private final Map<String, RestavracijaEntiteta> restavracije = new ConcurrentHashMap<>();

    public RestavracijeRepozitorij() {
        dodaj(new RestavracijaEntiteta("r-1", "Pizzeria Napoli", "italijanska",
                "Italijanska ulica 23", new BigDecimal("4.6")));
        dodaj(new RestavracijaEntiteta("r-2", "Sushi Koi", "japonska",
                "Japonska ulica 5", null));
        dodaj(new RestavracijaEntiteta("r-3", "Gostilna Pri Lipi", "slovenska",
                "Slovenska cesta 10", new BigDecimal("4.2")));
    }

    private void dodaj(RestavracijaEntiteta restavracija) {
        restavracije.put(restavracija.getId(), restavracija);
    }

    public Optional<RestavracijaEntiteta> najdi(String id) {
        return Optional.ofNullable(restavracije.get(id));
    }

    public boolean obstaja(String id) {
        return restavracije.containsKey(id);
    }

    public List<RestavracijaEntiteta> poisci(String kuhinja, int limit, int offset) {
        return restavracije.values().stream()
        .filter(r -> kuhinja == null || r.getKuhinja().equals(kuhinja))
        .sorted(Comparator.comparing(RestavracijaEntiteta::getId))
        .skip(offset)
        .limit(limit)
        .toList();
    }
}
