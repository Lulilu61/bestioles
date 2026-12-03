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