# Dostava hrane - katalog

## Domena

Oblačni sistem za dostavo hrane. Stranke pregledujejo restavracije in menije, oddajo in plačajo naročilo, sledijo dostavi in naročilo ocenijo. Restavracije upravljajo svoj meni ter sprejemajo ali zavračajo naročila.

Ta repozitorij vsebuje storitev **katalog**, ki skrbi za restavracije, njihove menije (jedi in cene) in povprečne ocene restavracij. Podatki o restavracijah so vnaprej pripravljeni (testni podatki).

## Člani in lastništvo

| Član | Vloga |
|---|---|
| Matic Klemenc | lastnik storitve |

## Zagon in testi

### Zahteve

- JDK 25
- Maven ni potreben, ker projekt uporablja Maven Wrapper (`mvnw`)
- Docker (za bazo PostgreSQL v testih in pri zagonu)

### Gradnja in testi

```shell
./mvnw verify
```

Na Windowsu namesto `./mvnw` uporabi `.\mvnw.cmd`.

Ukaz generira kodo iz pogodbe, jo prevede in zažene teste (RestAssured), ki preverijo vsako statusno kodo iz pogodbe.

Testi in način `quarkus:dev` bazo zaženejo sami (Quarkus Dev Services zažene PostgreSQL v Dockerju in jo po koncu odstrani), zato `docker-compose.yml` zanje ni potreben.

### Zagon

Za razvoj:

```shell
./mvnw quarkus:dev
```

Storitev teče na `http://localhost:8080`, Swagger UI pa na `http://localhost:8080/q/swagger-ui`.

Za zapakirano aplikacijo z bazo iz `docker-compose.yml`:

```shell
docker compose up -d
./mvnw package -DskipTests
DB_PASSWORD=katalog java -jar katalog-api/target/quarkus-app/quarkus-run.jar
```

Na Windowsu (PowerShell) geslo nastaviš z `$env:DB_PASSWORD="katalog"` pred ukazom `java -jar`.

Swagger UI je na voljo tudi v zapakirani aplikaciji, na `/q/swagger-ui`.

### Vsebnik

Slika se zgradi z večstopenjskim `Dockerfile` (gradnja z Mavenom, izvajanje z JRE) in je objavljena kot `matick1/katalog`.

```shell
docker compose up -d
docker build -t matick1/katalog:1.0.2 .
docker run --rm -p 8081:8080 \
  -e DB_URL=jdbc:postgresql://host.docker.internal:5433/katalog \
  -e DB_PASSWORD=katalog \
  matick1/katalog:1.0.2
```

Storitev je nato na `http://localhost:8081`. Na Windowsu (PowerShell) namesto `\` na koncu vrstice uporabi `` ` ``.

Stanje storitve vrnejo končne točke za preverjanje zdravja, ki jih uporablja Kubernetes:

| Končna točka | Vprašanje | Preverja |
|---|---|---|
| `/q/health/live` | Ali proces teče? | samo proces |
| `/q/health/ready` | Ali lahko sprejema zahteve? | tudi povezavo z bazo |
| `/q/health/started` | Ali se je že zagnala? | zagon |

Odgovor `200` pomeni `UP`, `503` pa `DOWN`.

Celotno aplikacijo (katalog, plačila, naročila in njihove baze) zaženeš z enim ukazom v repozitoriju [namestitev](https://github.com/PRPO-projekt-dostave-hrane/namestitev).
