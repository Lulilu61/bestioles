# TP n°1 :
## Étape 2 : Dépendances

| artifactId                          | scope   |
|-------------------------------------|---------|
| spring-boot-starter-webmvc          | —       |
| spring-boot-devtools                | runtime |
| spring-boot-starter-actuator        | —       |
| spring-boot-starter-actuator-test   | test    |
| spring-boot-starter-webmvc-test     | test    |

**Dépendances avec une balise `<version>` :** 0

**Origine des versions :** les dépendances héritent leur version du parent
`spring-boot-starter-parent` (4.2.0), qui hérite lui-même de spring-boot-dependencies, dont le bloc <dependencyManagement> fixe une version pour chaque dépendance Spring Boot.

## Étape 4 : Test généré
**Prédiction :** la commande ./mvnw.cmd verify va vérifier les dépendances.

**Résultat :**
```
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  22.811 s
[INFO] Finished at: 2026-12-02T11:55:49+01:00
```

## Étape 5 : Lancement application

**Résultat :**
```
Started BestiolesApplication in 3.418 seconds (process running for 4.002)
```

## Étape 6 : Health Check
**Commande :**
```
curl.exe localhost:8080/actuator/health
```
**Résultat :**
```
{"groups":["liveness","readiness"],"status":"UP"}
```

## Étape 8 : Appels

  ```bash
   curl.exe "localhost:8080/hello?name=Lea"
   curl.exe localhost:8080/hello
   curl.exe "localhost:8080/hello?name="
   ```
**Prédiction :**
On va obtenir successivement :
- Bonjour Lea !
- Bonjour monde !
- Bonjour monde !

**Résultats :**
```bash
   Bonjour Lea !
   Bonjour monde !
   Bonjour monde !
   ```

## Étape 9 : DevTools

**Observation :** Après avoir remplacé "Bonjour" par "Salut" et enregistré, `/hello` renvoie toujours "Bonjour" 

Après `./mvnw.cmd compile` DevTools a redémarré l'application et /hello renvoie "Salut". Le redémarrage est aussi plus rapide que le premier démarrage (0,38 s contre 3,4 s) car DevTools garde les bibliothèques en mémoire et ne recharge que mes classes.

**Ligne de redémarrage :**
``Started BestiolesApplication in 0.38 seconds (process running for 55.983)``

**Pourquoi les durées diffèrent :**
0.38 seconds est le temps de redémarrage de l'application Spring, et « process running for 55.983 » est le temps écoulé depuis le lancement du processus Java. Après la recompilation, DevTools a redémarré uniquement l'application, sans relancer Java (même PID 24052).

## Étape 10

**Commande :**
``curl.exe -i localhost:8080/hello``

**Prédiction :**
Spring ne va pas trouver HelloController qui est dans un autre sous-package que BestiolesApplication, il ne remonte pas dans le package parent donc on va récupérer une erreur 404.

**Résultat :**
``HTTP/1.1 404``
``{"timestamp":"2026-12-02T14:20:53.644Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource hello for request '/hello'.\r\n\tat org.springframework.web.servlet.resource.ResourceHttpRequestHandler.handleRequest(ResourceHttpRequestHandler.java:527)\r\n\tat org.springframework.web.servlet.mvc.HttpRequestHandlerAdapter.handle(HttpRequestHandlerAdapter.java:50)\r\n\tat org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:963)\r\n\tat org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:866)\r\n\tat org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1001)\r\n\tat org.springframework.web.servlet.FrameworkServlet.doGet(FrameworkServlet.java:890)\r\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:622)\r\n\tat org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:872)\r\n\tat jakarta.servlet.http.HttpServlet.service(HttpServlet.java:710)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:132)\r\n\tat org.apache.tomcat.websocket.server.WsFilter.doFilter(WsFilter.java:59)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.springframework.web.filter.RequestContextFilter.doFilterInternal(RequestContextFilter.java:100)\r\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93)\r\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.springframework.web.filter.ServerHttpObservationFilter.doFilterInternal(ServerHttpObservationFilter.java:113)\r\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:199)\r\n\tat org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:116)\r\n\tat org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:111)\r\n\tat org.apache.catalina.core.StandardWrapperValve.invoke(StandardWrapperValve.java:164)\r\n\tat org.apache.catalina.core.StandardContextValve.invoke(StandardContextValve.java:77)\r\n\tat org.apache.catalina.authenticator.AuthenticatorBase.invoke(AuthenticatorBase.java:540)\r\n\tat org.apache.catalina.core.StandardHostValve.invoke(StandardHostValve.java:115)\r\n\tat org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:86)\r\n\tat org.apache.catalina.core.StandardEngineValve.invoke(StandardEngineValve.java:71)\r\n\tat org.apache.catalina.connector.CoyoteAdapter.service(CoyoteAdapter.java:347)\r\n\tat org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:411)\r\n\tat org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:71)\r\n\tat org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:1308)\r\n\tat org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:2202)\r\n\tat org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:74)\r\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:947)\r\n\tat org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:481)\r\n\tat org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:74)\r\n\tat java.base/java.lang.Thread.run(Thread.java:1474)\r\n","message":"No static resource hello.","path":"/hello"}``

**Build Succes après changement :**

``[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  9.914 s
[INFO] Finished at: 2026-12-02T15:39:03+01:00``

# TP n°2 :

## Étape 3 : Clock
**Prédiction :**
On n'a pas encore déclaré de Bean Clock donc si je lance il va me dire qu'il est manquant.

**Résultat :**
```
Error creating bean with name 'adoptionService' defined in file [C:\Users\lucie\IdeaProjects\bestioles\target\classes\org\sdvm1\bestioles\services\AdoptionService.class]: Unsatisfied dependency expressed through constructor parameter 1: No qualifying bean of type 'java.time.Clock' available: expected at least 1 bean which qualifies as autowire candidate. Dependency annotations: {}
```
et 
```
***************************
APPLICATION FAILED TO START
***************************

Description:

Parameter 1 of constructor in org.sdvm1.bestioles.service.AdoptionService required a bean of type 'java.time.Clock' that could not be found.


Action:

Consider defining a bean of type 'java.time.Clock' in your configuration.
```

**Numéro du paramètre :** ``Parameter 1``, qui correspond au deuxième paramètre du constructeur, Clock clock, car la numérotation commence à 0 (le paramètre 0 est Notifier notifier, qui a bien été trouvé).


## Étape 6
**adoptionService :**
```
adoptionService {5} 
aliases : []
dependencies [2]
0 : "emailNotifier"
1 : "clock"
type : "org.sdvm1.bestioles.service.AdoptionService"
```

**clock :**
```
clock {5} 
aliases : []
dependencies [2]
0 : "horologeConfig"
type : "java.time.Clock$SystemClock"
```

**Explication :**
clock dépend de horlogeConfig car il est produit par la méthode clock() de HorlogeConfig : Spring doit d'abord créer l'objet HorlogeConfig pour pouvoir appeler cette méthode.

## Étape 7 : SmsNotifier

**Prédiction :**
On va avoir deux beans Notifier et Spring ne va pas savoir lequel choisir.

**Résultat :**
```
***************************
APPLICATION FAILED TO START
***************************

Description:

Parameter 0 of constructor in org.sdvm1.bestioles.service.AdoptionService required a single bean, but 2 were found:
        - emailNotifier: defined in file [C:\Users\lucie\IdeaProjects\bestioles\target\classes\org\sdvm1\bestioles\notif\EmailNotifier.class]
        - smsNotifier: defined in file [C:\Users\lucie\IdeaProjects\bestioles\target\classes\org\sdvm1\bestioles\notif\SmsNotifier.class]

This may be due to missing parameter name information

Action:

Consider marking one of the beans as @Primary, updating the consumer to accept multiple beans, or using @Qualifier to identify the bean that should be consumed

```

**Explication :**
Spring sélectionne les beans par type, et EmailNotifier comme SmsNotifier sont des Notifier, les deux peuvent convenir. Faute d'indication (ni @Primary, ni @Qualifier, ni nom de paramètre correspondant), il refuse de choisir et arrête le démarrage.

## Étape 10 
**Correction :** ajout de @Primary sous @Component dans EmailNotifier.

```
Started BestiolesApplication in 3.023 seconds (process running for 3.698)
```

## Étape 11

**Prédiction :**
On va avoir les beans clock et emailNotifier.

**Résultats :**
```
adoptionService {5}
aliases : []
dependencies [2]
0 : "emailNotifier"
1 : "clock"
```
# TP 03

## Étape 1 : Dépendances ajoutées
Dépendance ajoutée :
```text
 <dependency>
+         <groupId>org.springframework.boot</groupId>
+         <artifactId>spring-boot-starter-validation</artifactId>
+ </dependency>
```

# TP4 - Mapper l'existant

## Étape 1 : Dépendances

Nombre de dépendances : 7

| artifactId                          | scope              | Case cochée                         |
|-------------------------------------|--------------------|-------------------------------------|
| spring-boot-starter-data-jpa        | —                  | Spring Data JPA                     |
| spring-boot-starter-data-jpa-test   | test               | Spring Data JPA                     |
| spring-boot-starter-flyway          | —                  | Flyway Migration                    |
| spring-boot-starter-flyway-test     | test               | Flyway Migration                    |
| flyway-mysql                        | —                  | Flyway Migration + MariaDB Driver   |
| mariadb-java-client                 | runtime            | MariaDB Driver                      |
| spring-boot-docker-compose          | runtime (optional) | Docker Compose Support              |

## Étape 4 : 
**Colonnes acceptant NULL :**
- animal.color
- person.age

**Classes n'ayant pas d'entité :**
- person_animals
- persone_role

Ce sont des tables de jointure.

## Étape 5 :
**Prédiction :**
l'application démarre. `validate` compare chaque entité
à sa table, mais il n'y a encore aucune entité, il n'a rien à vérifier, donc rien à refuser. Les tables qui existent sans entité ne le gênent pas.

**Résultat :**
- Started :
```
Started BestiolesApplication in 119.724 seconds (process running for 120.477)
```

- Flyway :
```
2026-12-03T11:58:30.360+01:00  INFO 19004 --- [bestioles] [  restartedMain] org.flywaydb.core.FlywayExecutor         : Database: jdbc:mariadb://127.0.0.1:63082/bestioles?user=bestioles&password=******** (MariaDB 12.3)
2026-12-03T11:58:30.493+01:00  INFO 19004 --- [bestioles] [  restartedMain] o.f.c.i.s.JdbcTableSchemaHistory         : Schema history table `bestioles`.`flyway_schema_history` does not exist yet
```
- DockerCli : Il y a 1644 lignes DockerCli dans la console (je ne vais pas toutes les coller ici du coup).

## Étape 7 :

La commande ``./mvnw.cmd verify`` entraîne un BUILD FAILURE :
```
[INFO] 
[INFO] Results:
[INFO] 
[ERROR] Errors: 
[ERROR]   BestiolesApplicationTests.contextLoads » IllegalState Failed to load ApplicationContext for [WebMergedContextConfiguration@3bd08435 testClass = org.sdvm1.bestioles.BestiolesApplicationTests, locations = [], classes = [org.sdvm1.bestioles.BestiolesApplication], contextInitializerClasses = [], activeProfiles = [], propertySourceDescriptors = [], propertySourceProperties = ["org.springframework.boot.test.context.SpringBootTestContextBootstrapper=true"], contextCustomizers = [org.springframework.boot.test.context.PropertyMappingContextCustomizer@0, org.springframework.boot.test.context.filter.ExcludeFilterContextCustomizer@1bc715b8, org.springframework.boot.test.json.DuplicateJsonObjectContextCustomizerFactory$DuplicateJsonObjectContextCustomizer@40258c2f, org.springframework.boot.test.autoconfigure.OnFailureConditionReportContextCustomizerFactory$OnFailureConditionReportContextCustomizer@16f7b4af, org.springframework.test.context.support.DynamicPropertiesContextCustomizer@0, org.springframework.boot.micrometer.metrics.test.autoconfigure.MetricsContextCustomizerFactory$MetricsContextCustomizer@1f, org.springframework.boot.webmvc.test.autoconfigure.WebDriverContextCustomizer@24fb6a80, org.springframework.boot.web.server.context.SpringBootTestRandomPortContextCustomizer@6722db6e, org.springframework.boot.test.context.SpringBootTestAnnotation@69c53151], resourceBasePath = "src/main/webapp", contextLoader = org.springframework.boot.test.context.SpringBootContextLoader, parent = null]
[INFO] 
[ERROR] Tests run: 1, Failures: 0, Errors: 1, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[ERROR] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  26.589 s
[INFO] Finished at: 2026-12-03T14:01:09+01:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.6.1:test (default-test) on project bestioles: 
[ERROR] 
[ERROR] See C:\Users\lucie\IdeaProjects\bestioles\target\surefire-reports for the individual test results.
[ERROR] See dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException
```

**Cause :**
Pendant les tests, Docker Compose Support est désactivé par défaut, MariaDB n'est donc pas lancé et aucune URL de base n'est fournie. Spring ne peut pas choisir de driver et l'application ne démarre pas. Avec spring-boot:run, c'est Docker Compose qui fournit cette URL.

## Étape 8 :

le fait de nommer la colonne color "couleur" n'empêche pas le build mais on récupère une erreur :
```
Error creating bean with name 'entityManagerFactory' defined in class path resource [org/springframework/boot/hibernate/autoconfigure/HibernateJpaConfiguration.class]: Unable to build Hibernate SessionFactory  [persistence unit: default] ; nested exception is org.hibernate.tool.schema.spi.SchemaManagementException: Schema validation: missing column [couleur] in table [animal]

Caused by: org.hibernate.tool.schema.spi.SchemaManagementException: Schema validation: missing column [couleur] in table [animal]
```

## Étape 9 :
1er lancement ``./mvnw.cmd spring-boot:run`` :
```
FlywayExecutor : Database: jdbc:mariadb://127.0.0.1:60057/bestioles?user=bestioles&password=******** (MariaDB 12.3)
```
```
docker compose port mariadb 3306                                               
0.0.0.0:59216                  
```

2ème lancement ``./mvnw.cmd spring-boot:run`` :

```
FlywayExecutor: Database: jdbc:mariadb://127.0.0.1:65106/bestioles?user=bestioles&password=******** (MariaDB 12.3)
```
```
docker compose port mariadb 3306
0.0.0.0:65106
```

**Explication :**
C'est Docker Compose Support qui fournit l'URL à chaque démarrage, avec le bon port.

## Étape 10 : flyway_schema_history

**Commande :**
```text
docker compose exec mariadb mariadb -ubestioles -pbestioles bestioles -e "select version, description, checksum, installed_on, success from flyway_schema_history"
```

**Résultat :**
```text
+---------+-------------+------------+---------------------+---------+
| version | description | checksum   | installed_on        | success |
+---------+-------------+------------+---------------------+---------+
| 1       | schema      |  798508587 | 2026-12-03 10:58:31 |       1 |
| 2       | donnees     | 1985602614 | 2026-12-03 10:58:31 |       1 |
+---------+-------------+------------+---------------------+---------+
```

**Écart sur `installed_on` :** les migrations ont été exécutées vers 11:58 à l'heure
de ma machine, mais `installed_on` indique 10:58. MariaDB tourne dans le conteneur
en UTC, alors que ma machine est à l'heure de Paris (UTC+1 en hiver) : la base a
enregistré l'heure UTC, d'où une heure de retard.

## Étape 11 :
Commande :
```text
./mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=8080 --spring.jpa.hibernate.ddl-auto=update"
```
Résultat :
```text
HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
Hibernate: alter table if exists animal add column couleur varchar(50)
```
**Explication :**

En production, update aurait ajouté une colonne couleur vide et l'application l'aurait lue : toutes les couleurs auraient semblé perdues, sans aucune erreur. La base aurait gardé l'ancienne colonne color avec les vraies données, devenue inutilisée, parce que update ajoute mais ne renomme, ne copie et ne supprime jamais rien.

## Étape 12 :
Dans Person → passage de ``private Integer age;`` à ``private String age;``
**Résultat :**
```text
 Schema validation: wrong column type encountered in column [age] in table [person]; found [int (Types#INTEGER)], but expecting [varchar(255) (Types#VARCHAR)]
```

## Étape 13 :

Arrêt du conteneur via ``docker compose down -v``

Relance via `` ./mvnw.cmd spring-boot:run ``

```text
Migrating schema `bestioles` to version "1 - schema"
Migrating schema `bestioles` to version "2 - donnees"
```

Arrêt puis relance :
```text
Schema `bestioles` is up to date. No migration necessary.
```

# TP5

## Étape 2

Commande :
```text
./mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=requetes"
```
# TP 05

## Étape 4:

**Prédiction :** oui il faudra une jointure pour lire findBySpecies(Chat)

| # | Méthode et arguments | Résultat affiché | SQL relevé dans le journal |
| - | -------------------- | ---------------- | -------------------------- |
| 1 | `findFirstByCommonName(Chat)` | `Optional[Species{id=1, commonName ='Chat'}]` | `select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where s1_0.common_name=? limit ?` |
| 2 | `findByLatinNameContainingIgnoreCase(LUPUS)` | `[Species{id=2, commonName ='Chien'}]` | `select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where upper(s1_0.latin_name) like upper(?) escape '\\'` |
| 3 | `findByLastNameOrFirstName(Martin, Karim)` | `[Person{id=2, firstName='Lea', lastName='Martin'}, Person{id=3, firstName='Karim', lastName='Benali'}]` | `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.lastname=? or p1_0.firstname=?` |
| 4 | `findByAgeGreaterThanEqual(30)` | `[Person{id=1, firstName='Henri', lastName='Lamarque'}, Person{id=3, firstName='Karim', lastName='Benali'}]` | `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.age>=?` |
| 5 | `findByActiveTrue()` | `[Person{id=1, firstName='Henri', lastName='Lamarque'}, Person{id=2, firstName='Lea', lastName='Martin'}, Person{id=3, firstName='Karim', lastName='Benali'}, Person{id=4, firstName='Sofia', lastName='Rossi'}]` | `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.active=true` |
| 6 | `findBySpecies(Chat)` | `[Animal{id=2, name='Mia'}, Animal{id=4, name='Nala'}, Animal{id=7, name='Tigrou'}]` | `select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.species_id=?` |
| 7 | `findBySpeciesCommonName(Lapin)` | `[Animal{id=3, name='Caramel'}, Animal{id=6, name='Pomme'}]` | `select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where s1_0.common_name=?` |
| 8 | `findByColorIn([Roux, Gris])` | `[Animal{id=3, name='Caramel'}, Animal{id=6, name='Pomme'}]` | `select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.color in (?,?)` |
| 9 | `countBySex(F)` | `3` | `select count(a1_0.id) from animal a1_0 where a1_0.sex=?` |
| 10 | `findByCommonNameLike(C%)` | `[Species{id=1, commonName ='Chat'}, Species{id=2, commonName ='Chien'}]` | `select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where s1_0.common_name like replace(?,'\\','\\\\')` |
| 11 | `findByAgeEntreTriees(25, 40` | `[Person{id=4, firstName='Sofia', lastName='Rossi'}, Person{id=3, firstName='Karim', lastName='Benali'}]` | `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.age between ? and ? order by p1_0.age` |
| 12 | `findByNameStartingWithNatif(Ca)` | `[Animal{id=3, name='Caramel'}]` | `select * from animal where name like concat(?, '%')` |

**Vérification :** pas de jointure pour findBySpecies : la clé étrangère species_id de animal contient déjà l'identifiant de l'espèce passée en paramètre, donc Hibernate compare directement species_id à cet identifiant. La jointure n'apparaît que pour findBySpeciesCommonName, qui filtre sur une colonne de species.

## Étape 7:

La requête JPQL est analysée par Hibernate au démarrage, quand Spring Data crée le repository : Hibernate connaît les entités et voit que Person n'a pas de champ nom, donc l'application refuse de démarrer. La requête native, elle, n'est pas analysée : Hibernate la transmet telle quelle à MariaDB. Seule la base connaît ses colonnes, et elle ne voit la faute qu'au moment où la requête lui est réellement envoyée, donc à l'exécution.

# TP7 :

**Commande :**
```text
docker compose exec mariadb mariadb -ubestioles -pbestioles bestioles -e "select (select count(*) from animal) animaux, (select count(*) from person) personnes, (select count(*) from person_animals) adoptions; select version, description, checksum, success from flyway_schema_history"
```

**Résultat :**
```text
+---------+-----------+-----------+
| animaux | personnes | adoptions |
+---------+-----------+-----------+
|       7 |         4 |         7 |
+---------+-----------+-----------+
```

```text
| version | description | checksum   | success |
+---------+-------------+------------+---------+
| 1       | schema      |  798508587 |       1 |
| 2       | donnees     | 1985602614 |       1 |
+---------+-------------+------------+---------+
```

# TP8 - Spring Data REST

## Étape 1: dépendances ajoutées:

```text
 <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-rest</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-rest-test</artifactId>
            <scope>test</scope>
        </dependency>
```

## Étape 2: 

**Prédiction :**
Le fait d'avoir ajouté la dépendance crée automatiquement, pour chacun, une API complète : GET, POST, PUT, PATCH, DELETE, et même une URL pour chaque requête dérivée, mais va tout exposer sans distinction.

**Résultat :**
Spring Data REST crée une URL pour chaque repository, nommée d'après l'entité, en minuscules et au pluriel anglais (sauf profile): species, roles, animals, persons et profile.
```text
{
  "_links" : {
    "species" : {
      "href" : "http://localhost:8080/species{?page,size,sort*}",
      "templated" : true
    },
    "roles" : {
      "href" : "http://localhost:8080/roles{?page,size,sort*}",
      "templated" : true
    },
    "animals" : {
      "href" : "http://localhost:8080/animals{?page,size,sort*}",
      "templated" : true
    },
    "persons" : {
      "href" : "http://localhost:8080/persons{?page,size,sort*}",
      "templated" : true
    },
    "profile" : {
      "href" : "http://localhost:8080/profile"
    }
  }
}
```

La commande `curl.exe localhost:8080/persons/3` donne :
```text
{
  "_links" : {
    "self" : {
      "href" : "http://localhost:8080/persons/3"
    },
    "person" : {
      "href" : "http://localhost:8080/persons/3"
    },
    "animals" : {
      "href" : "http://localhost:8080/persons/3/animals"
    }
  },
  "firstName" : "Karim",
  "lastName" : "Benali",
  "age" : 35,
  "login" : "kbenali",
  "active" : true
}
```
Aucun de ces champs ne devraient être visibles pour n'importe qui, en particulier le login, un utilisateur mal intentionné pourrait se servir de n'importe laquelle de ces informations.

## Étape 3 :

Dans application.yaml, ajout de :
```text
  data:
    rest:
      base-path: /api
      default-page-size: 5
      max-page-size: 50
      return-body-on-create: true
```

## Étape 4:
Ajout de l'annotation `@RepositoryRestResource(path = "animaux", collectionResourceRel = "animaux", itemResourceRel = "animal")` sur AnimalRepository.
`curl.exe -i localhost:8080/api/animaux`
→ Erreur 500 : `IllegalStateException: Ambiguous search mapping detected; Both public abstract org.springframework.data.domain.Slice org.sdvm1.bestioles.repository.AnimalRepository.findBySpeciesCommonName`

L'erreur vient du fait que dans AnimalRepository j'ai deux méthodes findBySpeciesCommonName, l'une des deux ayant une pagination. Java accepte la surcharge mais Spring Data REST doit calculer toutes les URL de recherche, et c'est là qu'il tombe sur l'ambiguïté. Toute la ressource animaux est donc bloquée.

**Correction :**
Ajout de `@RestResource(path = "findBySpeciesCommonNamePagine", rel = "findBySpeciesCommonNamePagine")
` sur la méthode `findBySpeciesCommonName` ayant une pagination.

## Étape 6 :
Ajout de l'annotation @JsonIgnore sur le champ password de Person.java.
Mais au TP 4, Person n'avait déjà pas de getter pour le mot de passe (bonne pratique), justement pour qu'il ne puisse pas être lu de l'extérieur. Sans getPassword(), Jackson ne voit pas ce champ, et il ne le met pas dans le JSON donc même sans l'annotation, le password n'apparaîssait pas dans le résultat de la requête.

## Étape 7:

### Ce qui fuit encore

| Ce qui fuit ou manque | Requête | Statut et extrait |
| --------------------- | ------- | ----------------- |
| (cours) Le login est visible par n'importe qui | `curl.exe -i localhost:8080/api/persons/3` | status: 200 - `"login" : "kbenali",`|
| L'API décrit tous les champs de ses entités (profil ALPS) | `curl.exe -i localhost:8080/api/profile/persons` | status 200 - liste des méthodes|
| L'API publie les noms des méthodes Java de ses repositories | `curl.exe -i localhost:8080/api/animaux/search` | status 200 - liste des méthodes de recherche des animaux (ex: findBySpecies) |
| La liste de tous les beans internes est publique | `curl.exe -i localhost:8080/actuator/beans` | status 200 - beans {441} → renvoie la liste complète de tous les beans que Spring a créés au démarrage|
| Les rôles de sécurité sont exposés | `curl.exe -i localhost:8080/api/roles` | status 200 - renvoie la liste des rôles|
| Une valeur invalide révèle les types Java dans le message | `curl.exe -i -X POST localhost:8080/api/animaux -H "Content-Type: application/json" -d "@requete-test/animal-sexe-invalide.json"` | status 400 -"message" : "JSON parse error: Cannot deserialize value of type `org.sdvm1.bestioles.model.Sex` from String \"X\": not one of the values accepted for Enum class: [M, F]"|
| (cours) N'importe qui peut modifier une personne | `curl.exe -i -X PATCH localhost:8080/api/persons/3 -H "Content-Type: application/json" -d "@requete-test/patch-login.json"` | status 200 - "login" : "pirate",|
| N'importe qui peut créer une espèce | `curl.exe -i -X POST localhost:8080/api/species -H "Content-Type: application/json" -d "@requete-test/espece-dragon.json"` | status 201 - "commonName" : "Dragon", "latinName" : "Draco fictivus"|
| N'importe qui peut supprimer une personne | `curl.exe -i -X DELETE localhost:8080/api/persons/4` | status 200 - "firstName" : "Sofia","lastName" : "Rossi",...|

# TP9 : API CRUD

## Étape 4:

**Prédiction :**
L'application devrait tourner mais sans exposer toutes les informations comme c'était le cas avant.

**Commandes :**

`curl.exe localhost:8080/api/animaux/1` → `{"id":1,"name":"Rex","sex":"M","color":"Fauve","espece":"Chien"}`

``curl.exe "localhost:8080/api/animaux?page=0&size=2"`` → `[{"id":3,"name":"Caramel","sex":"M","color":"Roux","espece":"Lapin"},{"id":2,"name":"Mia","sex":"F","color":"Noir","espece":"Chat"},{"id":4,"name":"Nala","sex":"F","color":"Tigré","espece":"Chat"},{"id":5,"name":"Oscar","sex":"M","color":null,"espece":"Chien"},{"id":6,"name":"Pomme","sex":"F","color":"Gris","espece":"Lapin"},{"id":1,"name":"Rex","sex":"M","color":"Fauve","espece":"Chien"},{"id":7,"name":"Tigrou","sex":"M","color":"Tigré","espece":"Chat"}]`

``curl.exe localhost:8080/api/animaux/search`` → status 400 - `.MethodArgumentTypeMismatchException: Method parameter 'id': Failed to convert value of type 'java.lang.String' to required type 'java.lang.Integer'; For input string: \"search\"\r\n\tat org.springframework.web.method.annotation.`

``curl.exe localhost:8080/api`` → ```text
{
  "_links" : {
    "species" : {
      "href" : "http://localhost:8080/api/species{?page,size,sort*}",
      "templated" : true
    },
    "persons" : {
      "href" : "http://localhost:8080/api/persons{?page,size,sort*}",
      "templated" : true
    },
    "roles" : {
      "href" : "http://localhost:8080/api/roles{?page,size,sort*}",
      "templated" : true
    },
    "animaux" : {
      "href" : "http://localhost:8080/api/animaux{?page,size,sort*}",
      "templated" : true
    },
    "profile" : {
      "href" : "http://localhost:8080/api/profile"
    }
  }
}```

``curl.exe -i -X PATCH localhost:8080/api/persons/3 -H "Content-Type: application/json" -d "@patch-login.json"`` → `curl: Failed to open patch-login.json                                   
curl: option -d: error encountered when reading a file
curl: try 'curl --help' for more information` 

## Étape 5

**Commande :**`./mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=8080 --spring.data.rest.detection-strategy=annotated"`

**Résultat :**
``curl.exe -i localhost:8080/api`` expose animaux et profile.
``curl.exe -i localhost:8080/api/persons/2`` donne une erreur 404
``curl.exe -i localhost:8080/api/profile`` expose self et animaux

## Étape 6
`curl.exe -i localhost:8080/api` donne erreur 404
`curl.exe -i localhost:8080/api/profile` donne erreur 404

AnimalForm, avec @NotBlank sur name porte la règle "Un animal a un nom"

## Étape 7 : les codes

| Requête                       | Prévu | Obtenu | Après correction |
| ----------------------------- | ----- | ------ | ---------------- |
| `GET /api/animaux/1`          |  200 |  200 |                  |
| `POST /api/animaux` (Filou)   |  201  |  201  |                  |
| `DELETE /api/animaux/<Filou>` |  204   |  204    |                  |
| `GET /api/animaux/99`         |  404 |  500  |   404            |
| `DELETE /api/animaux/99`      |  404  |  204    |   404          |
| `DELETE /api/animaux/1`       |  500   |  500   |                  |

# TP10 

## 1 : Format des erreurs
**Prédiction :**
Aucune idée de la forme que ça va prendre mais `curl.exe -i -X POST localhost:8080/api/animaux -H "Content-Type: application/json" -d "@requete-test/animal-invalide.json"` est une exception standard de Spring MVC contrairement à`curl.exe -i localhost:8080/api/animaux/99` qui est géré par @ResponseStatus.

`curl.exe -i -X POST localhost:8080/api/animaux -H "Content-Type: application/json" -d "@requete-test/animal-invalide.json"` 
→ HTTP/1.1 400
Content-Type: application/problem+json

`curl.exe -i localhost:8080/api/animaux/99`
→ HTTP/1.1 404
Content-Type: application/json

## Étape 3:


| Commande                       | Code obtenu | Erreur obtenue | 
| ----------------------------- | ----- | ------ |
| `curl.exe -i -X POST localhost:8080/api/animaux -H "Content-Type: application/json" -H "Accept-Language: fr" -d "@requete-test/animal-invalide.json"`        |  400 | `{"detail":"Invalid request content.","status":400,"title":"Données invalides","type":"https://bestioles.sebsy.org/erreurs/donnees-invalides","erreurs":{"name":"ne doit pas être vide","sex":"ne doit pas être nul"}}`|
| `curl.exe -i -X POST localhost:8080/api/animaux -H "Content-Type: application/json" -H "Accept-Language: en" -d "@requete-test/animal-invalide.json"`  |  400  | `{"detail":"Invalid request content.","status":400,"title":"Données invalides","type":"https://bestioles.sebsy.org/erreurs/donnees-invalides","erreurs":{"name":"must not be blank","sex":"must not be null"}}`|
| `curl.exe -i -X POST localhost:8080/api/animaux -H "Content-Type: application/json" -d "@requete-test/animal-invalide.json"` |  400   | `{"detail":"Invalid request content.","status":400,"title":"Données invalides","type":"https://bestioles.sebsy.org/erreurs/donnees-invalides","erreurs":{"name":"ne doit pas être vide","sex":"ne doit pas être nul"}}`|

## Étape 4



