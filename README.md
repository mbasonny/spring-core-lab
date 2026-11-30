<p align="center">
  <img src="docs/logo.svg" alt="Spring Core Lab" width="460">
</p>

<p align="center">
  <a href="https://github.com/mbasonny/spring-core-lab/actions/workflows/ci.yml"><img alt="CI" src="https://github.com/mbasonny/spring-core-lab/actions/workflows/ci.yml/badge.svg"></a>
  <img alt="Java 11" src="https://img.shields.io/badge/Java-11-1D1A4A">
  <img alt="Spring Boot 2.1" src="https://img.shields.io/badge/Spring%20Boot-2.1.18-4B3BCF">
  <img alt="License MIT" src="https://img.shields.io/badge/license-MIT-F29E4C">
</p>

<p align="center">
  <img src="docs/screenshot.png" alt="Spring Core Lab landing page" width="900">
</p>

**Français** · [English](#en)

## FR

**Spring Core Lab** est un laboratoire interactif qui revisite les fondamentaux du conteneur Spring — couplage fort contre couplage faible, inversion de contrôle, configuration XML / par classe / par annotations, injection par constructeur, par mutateur et autowiring par type ou par nom. Chaque mécanisme est un petit exercice exécutable : on l'ouvre dans le navigateur, on modifie ses paramètres, on le lance et on lit la *trace* de ce que le conteneur a créé, injecté puis détruit, à côté du vrai code source. Ces exercices servent de support pour expliquer clairement, en entrevue comme auprès de développeurs juniors, pourquoi l'injection par constructeur et la programmation par interface rendent le code testable.

### Fonctionnalités

- **16 exercices exécutables** répartis en 3 modules Maven indépendants :
  - **Couplage** (`lab-coupling`) : couplage fort, couplage faible « à la main », inversion de contrôle par XML ;
  - **Inversion de contrôle** (`lab-ioc`) : premier bean XML avec *placeholders*, configuration par classe (`@Configuration`/`@Bean`), *component scan* avec `@Value` (SpEL) et `@Qualifier`, portées *singleton*/*prototype*, cycle de vie complet (`@PostConstruct`, `InitializingBean`, `initMethod` et leurs équivalents de destruction) ;
  - **Injection de dépendances** (`lab-injection`) : constructeur, mutateur, autowiring `byType` / `byName` / `constructor`, `@Primary` / `@Qualifier` / `List<T>`, testabilité constructeur vs champ, autowiring ambigu (`NoUniqueBeanDefinitionException`).
- **Trace du conteneur** : chaque exécution crée son propre `ApplicationContext` isolé, enregistre les beans prêts (via un `BeanPostProcessor`), les injections, les callbacks de cycle de vie, puis le ferme.
- **Paramètres modifiables** (fournisseur de données, ton, portée, mode d'autowiring…) injectés dans les `${…}` des fichiers XML ou les `@Value`, avec validation.
- **Code source réel** de chaque exercice affiché dans l'interface (copié dans le jar au build).
- **API REST** documentée ci-dessous, avec gestion d'erreurs uniforme (400/404/415/500).
- Adaptateurs externes **simulés** (SMS, e-mail, passerelle Mobile Money en *sandbox*) : tout fonctionne hors ligne.

### Architecture

Petits modules Java indépendants, chacun illustrant un mécanisme du conteneur Spring ; une application Spring Boot les expose.

```mermaid
flowchart LR
    subgraph Navigateur
        L["/ (landing)"]
        X["/lab (explorateur)"]
    end
    subgraph lab-web ["lab-web — Spring Boot 2.1"]
        PC[PageController<br/>Thymeleaf]
        API[ExerciseApiController<br/>/api/**]
        CAT[ExerciseCatalog]
        RUN[ExerciseRunner]
        SRC[SourceRepository]
    end
    subgraph Modules ["Modules d'exercices (jar)"]
        C[lab-coupling]
        I[lab-ioc]
        J[lab-injection]
        CORE[lab-core<br/>LabExercise · Trace · LabContexts]
    end
    L & X --> PC
    X -- fetch JSON --> API
    API --> CAT --> C & I & J
    API --> RUN
    API --> SRC
    C & I & J --> CORE
    RUN -. "new ApplicationContext()<br/>par exécution" .-> CTX[(Contexte isolé)]
```

Points de conception :

- `lab-web` **ne scanne que son propre paquet** : les modules contiennent des `@Component` destinés uniquement aux contextes isolés des exercices ; chaque module est importé explicitement via sa classe `*LabModule`.
- `LabContexts` enregistre la `Trace` comme bean singleton (`labTrace`) et les paramètres comme `PropertySource` prioritaire de chaque contexte d'exercice.
- `ExerciseRunner` valide les paramètres (`ParameterSpec`) et transforme une exception du conteneur en résultat « échoué » plutôt qu'en erreur HTTP 500 : un conteneur qui refuse de démarrer fait partie de la leçon.

### Stack technique

| Couche | Technologie | Version |
|---|---|---|
| Langage | Java | 11 |
| Framework | Spring Boot (Web, Thymeleaf, Validation, Actuator) | 2.1.18.RELEASE |
| Conteneur IoC | Spring Framework (`spring-context`) | 5.1.19 |
| Build | Maven (+ Maven Wrapper) | 3.9.9 |
| Frontend | Thymeleaf + CSS + JavaScript (sans build) | 3.0 |
| Tests | JUnit 5, Mockito, AssertJ, Spring Test (MockMvc, TestRestTemplate) | 5.3 / 2.23 / 3.11 |
| Conteneurisation | Docker, Docker Compose | `eclipse-temurin:11-jre` |
| CI | GitHub Actions | — |

### Structure du projet

```
spring-core-lab/
├── pom.xml                  # POM parent (spring-boot-starter-parent 2.1.18)
├── lab-core/                # contrat commun : LabExercise, Trace, ExerciseRunner, LabContexts
├── lab-coupling/            # 1.x — couplage fort / faible / IoC
│   └── src/main/resources/coupling/applicationIOC.xml
├── lab-ioc/                 # 2.x — XML, @Configuration, component scan, portées, cycle de vie
├── lab-injection/           # 3.x — constructeur, mutateur, autowiring, qualifiers, ambiguïté
├── lab-web/                 # application Spring Boot : pages Thymeleaf + API REST
│   └── src/main/resources/{templates,static}
├── docs/                    # logo et captures
├── Dockerfile · docker-compose.yml · .env.example
└── .github/workflows/ci.yml
```

### Prérequis

- **JDK 11** (Temurin, OpenJDK…) — seul requis pour le mode développement, Maven est fourni par `./mvnw` ;
- ou **Docker** 24+ avec **Docker Compose** v2 pour tout lancer sans JDK.

### Lancer en local

**Option A — Docker Compose (tout-en-un)**

```bash
git clone https://github.com/mbasonny/spring-core-lab.git
cd spring-core-lab
docker compose up --build -d
# → http://localhost:8115  (landing)   http://localhost:8115/lab  (le labo)
docker compose down -v
```

> Si votre version de Docker Compose plante pendant le build (*panic* dans `build_bake.go`), relancez avec
> `COMPOSE_BAKE=false docker compose up --build -d`.

**Option B — mode développement**

```bash
./mvnw install -DskipTests                       # compile les modules une première fois
./mvnw -pl lab-web spring-boot:run -Dspring-boot.run.profiles=dev
# → http://localhost:8115
```

Le profil `dev` désactive le cache Thymeleaf et passe les journaux du lab en DEBUG. Après une modification d'un module d'exercices, relancez `./mvnw install -DskipTests` avant `spring-boot:run`.

**Option C — jar exécutable**

```bash
./mvnw package -DskipTests
java -jar lab-web/target/spring-core-lab.jar
```

**Comptes de démonstration :** aucun. Le labo est public et ne nécessite pas d'authentification (la stack du projet n'inclut pas Spring Security) : cliquez sur « Open the lab ».

### Tests

```bash
./mvnw verify
```

59 tests, répartis par module :

| Module | Ce qui est testé |
|---|---|
| `lab-core` | validation des paramètres, valeurs par défaut, échec transformé en résultat, contexte tracé |
| `lab-coupling` | `UserManager` testé avec un *mock* Mockito et un *fake*, contexte XML chargé par `@ContextConfiguration` |
| `lab-ioc` | placeholders XML, `@Bean` conditionnel, component scan (annotations et XML), portées, ordre exact du cycle de vie |
| `lab-injection` | les 5 techniques XML, `@Primary`/`@Qualifier`/`List<T>`, testabilité (constructeur vs `ReflectionTestUtils`), ambiguïté |
| `lab-web` | API avec MockMvc (`@WebMvcTest`), pages Thymeleaf, application complète sur port aléatoire exécutant les 16 exercices |

### Configuration

| Variable | Défaut | Description |
|---|---|---|
| `SERVER_PORT` | `8115` | port HTTP de l'application |
| `APP_PORT` | `8115` | port publié sur l'hôte par Docker Compose |
| `SPRING_PROFILES_ACTIVE` | `default` | `dev` pour le rechargement des templates et les logs DEBUG |
| `LAB_GITHUB_URL` | `https://github.com/mbasonny/spring-core-lab` | lien affiché dans la navigation |
| `JAVA_TOOL_OPTIONS` | `-Xmx384m -XX:+UseSerialGC` | options JVM dans le conteneur |

Voir `.env.example`. Aucun secret n'est nécessaire.

### Aperçu de l'API

| Méthode | Chemin | Description |
|---|---|---|
| `GET` | `/api/modules` | les 3 modules et leur nombre d'exercices |
| `GET` | `/api/exercises?module=IOC` | liste des exercices (filtre optionnel `COUPLING`, `IOC`, `INJECTION`) |
| `GET` | `/api/exercises/{id}` | détail : concept, à retenir, paramètres, fichiers source |
| `GET` | `/api/exercises/{id}/sources` | contenu des fichiers source de l'exercice |
| `POST` | `/api/exercises/{id}/run` | exécute l'exercice ; corps `{"params": {...}}` optionnel |
| `GET` | `/actuator/health`, `/actuator/info` | santé et informations de l'application |

```bash
curl -s -X POST localhost:8115/api/exercises/injection-ambiguity/run \
     -H 'Content-Type: application/json' -d '{"params":{"autowire":"byType"}}'
```

La pile ne comprend pas springdoc/OpenAPI ; l'API est volontairement petite et décrite ici.

### Contribuer

Forkez, créez une branche `feat/…` ou `fix/…`, utilisez les *Conventional Commits* et lancez `./mvnw verify` avant d'ouvrir une *pull request*. Tous les détails, dont la marche à suivre pour ajouter un exercice, sont dans [CONTRIBUTING.md](CONTRIBUTING.md).

### Licence

[MIT](LICENSE) © 2019 Sonny MBA

---

## EN

**Spring Core Lab** is an interactive lab that revisits the fundamentals of the Spring container — tight versus loose coupling, inversion of control, XML / class-based / annotation configuration, constructor and setter injection, and autowiring by type or by name. Every mechanism is a small runnable exercise: open it in the browser, change its parameters, run it and read the *trace* of what the container created, injected and destroyed, right next to the real source code. These exercises are my support for explaining clearly, in interviews and to junior developers, why constructor injection and programming to interfaces make code testable.

### Features

- **16 runnable exercises** in 3 independent Maven modules:
  - **Coupling** (`lab-coupling`): tight coupling, loose coupling wired by hand, inversion of control with XML;
  - **Inversion of Control** (`lab-ioc`): a first XML bean with placeholders, class-based configuration (`@Configuration`/`@Bean`), component scanning with `@Value` (SpEL) and `@Qualifier`, singleton/prototype scopes, the full lifecycle (`@PostConstruct`, `InitializingBean`, `initMethod` and their destruction counterparts);
  - **Dependency Injection** (`lab-injection`): constructor, setter, autowiring `byType` / `byName` / `constructor`, `@Primary` / `@Qualifier` / `List<T>`, constructor-vs-field testability, ambiguous autowiring (`NoUniqueBeanDefinitionException`).
- **Container trace**: each run builds its own isolated `ApplicationContext`, records beans as they become ready (through a `BeanPostProcessor`), injections and lifecycle callbacks, then closes it.
- **Editable parameters** (data provider, tone, scope, autowire mode…) flow into the XML `${…}` placeholders or `@Value`, and are validated.
- **Real source code** of every exercise shown in the UI (copied into the jar at build time).
- **REST API** described below, with uniform error handling (400/404/415/500).
- **Simulated** external adapters (SMS, e-mail, Mobile Money gateway sandbox): everything runs offline.

### Architecture

Small independent Java modules, each illustrating one mechanism of the Spring container; a Spring Boot application exposes them. See the Mermaid diagram in the French section above — the components are:

- `lab-core` — the exercise contract (`LabExercise`, `ExerciseInfo`, `ParameterSpec`), the `Trace`, the `ExerciseRunner` and `LabContexts`, which builds isolated XML or annotation contexts that expose the trace as the `labTrace` bean and the parameters as the top-priority property source;
- `lab-coupling`, `lab-ioc`, `lab-injection` — the demo classes, XML files and exercises, each module registering its exercises in a `*LabModule` `@Configuration`;
- `lab-web` — Spring Boot: `PageController` (Thymeleaf landing page and lab), `ExerciseApiController` (`/api/**`), `ExerciseCatalog`, `SourceRepository`, `ApiExceptionHandler`. It **only scans its own package**, so the `@Component` classes of the exercise modules live exclusively in the exercises' isolated contexts.

```
Browser ──► PageController (Thymeleaf: /, /lab)
   │
   └─ fetch JSON ──► ExerciseApiController ──► ExerciseCatalog ──► lab-coupling | lab-ioc | lab-injection
                                │                                         │
                                └──► ExerciseRunner ── new ApplicationContext per run (LabContexts, Trace)
```

### Tech stack

| Layer | Technology | Version |
|---|---|---|
| Language | Java | 11 |
| Framework | Spring Boot (Web, Thymeleaf, Validation, Actuator) | 2.1.18.RELEASE |
| IoC container | Spring Framework (`spring-context`) | 5.1.19 |
| Build | Maven (+ Maven Wrapper) | 3.9.9 |
| Frontend | Thymeleaf + CSS + vanilla JavaScript (no build step) | 3.0 |
| Tests | JUnit 5, Mockito, AssertJ, Spring Test (MockMvc, TestRestTemplate) | 5.3 / 2.23 / 3.11 |
| Containers | Docker, Docker Compose | `eclipse-temurin:11-jre` |
| CI | GitHub Actions | — |

### Project structure

See the tree in the French section: one parent POM, `lab-core`, three exercise modules, `lab-web`, `docs/`, Docker files and the CI workflow.

### Prerequisites

- **JDK 11** — the only requirement for dev mode; Maven ships with `./mvnw`;
- or **Docker** 24+ with **Docker Compose** v2 to run everything without a JDK.

### Run locally

**Option A — Docker Compose (all-in-one)**

```bash
git clone https://github.com/mbasonny/spring-core-lab.git
cd spring-core-lab
docker compose up --build -d
# → http://localhost:8115  (landing)   http://localhost:8115/lab  (the lab)
docker compose down -v
```

> If your Docker Compose version panics during the build (`build_bake.go`), run
> `COMPOSE_BAKE=false docker compose up --build -d`.

**Option B — dev mode**

```bash
./mvnw install -DskipTests                       # build the modules once
./mvnw -pl lab-web spring-boot:run -Dspring-boot.run.profiles=dev
# → http://localhost:8115
```

The `dev` profile disables the Thymeleaf cache and logs the lab packages at DEBUG. After changing an exercise module, run `./mvnw install -DskipTests` again before `spring-boot:run`.

**Option C — executable jar**

```bash
./mvnw package -DskipTests
java -jar lab-web/target/spring-core-lab.jar
```

**Demo accounts:** none. The lab is public and needs no login (the project's stack does not include Spring Security): click "Open the lab".

### Tests

```bash
./mvnw verify
```

59 tests: parameter validation and traced contexts (`lab-core`), Mockito/fake-based tests of loosely coupled code and XML contexts loaded with `@ContextConfiguration` (`lab-coupling`), placeholders, conditional `@Bean`, scanning, scopes and the exact lifecycle order (`lab-ioc`), every injection technique, qualifiers, testability and ambiguity (`lab-injection`), and MockMvc API tests, Thymeleaf page tests and a full application test on a random port running all 16 exercises (`lab-web`).

### Configuration

| Variable | Default | Description |
|---|---|---|
| `SERVER_PORT` | `8115` | application HTTP port |
| `APP_PORT` | `8115` | host port published by Docker Compose |
| `SPRING_PROFILES_ACTIVE` | `default` | `dev` for template reloading and DEBUG logs |
| `LAB_GITHUB_URL` | `https://github.com/mbasonny/spring-core-lab` | link shown in the navigation |
| `JAVA_TOOL_OPTIONS` | `-Xmx384m -XX:+UseSerialGC` | JVM options inside the container |

See `.env.example`. No secret is required.

### API overview

| Method | Path | Description |
|---|---|---|
| `GET` | `/api/modules` | the 3 modules and their exercise counts |
| `GET` | `/api/exercises?module=IOC` | exercise list (optional filter `COUPLING`, `IOC`, `INJECTION`) |
| `GET` | `/api/exercises/{id}` | details: concept, takeaway, parameters, source files |
| `GET` | `/api/exercises/{id}/sources` | content of the exercise's source files |
| `POST` | `/api/exercises/{id}/run` | runs the exercise; optional body `{"params": {...}}` |
| `GET` | `/actuator/health`, `/actuator/info` | health and application info |

```bash
curl -s -X POST localhost:8115/api/exercises/ioc-scopes/run \
     -H 'Content-Type: application/json' -d '{"params":{"requests":"5"}}'
```

The stack does not include springdoc/OpenAPI; the API is intentionally small and documented here.

### Contributing

Fork, create a `feat/…` or `fix/…` branch, use Conventional Commits and run `./mvnw verify` before opening a pull request. Full details, including how to add an exercise, are in [CONTRIBUTING.md](CONTRIBUTING.md).

### License

[MIT](LICENSE) © 2019 Sonny MBA
