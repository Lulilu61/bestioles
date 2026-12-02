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
`spring-boot-starter-parent` (4.2.0), qui ...

## Étape 4 : Test généré
**Prédiction :** la commande ./mvnw.cmd verify va vérifier les dépendances.

**Résultat :**
```
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

 BUILD SUCCESS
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
On va obtenir successiment :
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

**Observation :** Après avoir remplacé "Bonjour" par "Salut" et enregistré, `/hello` renvoit toujours "Bonjour" 

Après `./mvnw.cmd compile`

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
``"status":404,"error":"Not Found"``

