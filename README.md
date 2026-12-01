# TP 3 — Guide touristique REST

Projet Jakarta REST du cours RABAT-IA. Le service utilise Java 25, Maven, Payara 7 et LangChain4j. Le BOM LangChain4j dans `dependencyManagement` fixe les versions compatibles des modules.

## Lancer le projet

1. Démarrer Payara avec la variable d’environnement `GEMINI_KEY` configurée.
2. À la racine du projet, construire le WAR avec `.\mvnw.cmd package`.
3. Déployer `target/tp3-lahlou-1.0-SNAPSHOT.war` dans Payara.

Le projet expose des routes REST sous `/api`. L’adresse d’accueil du WAR renvoie 404.

## Consulter le guide

- `GET /api/guide/lieu/{ville_ou_pays}` demande deux visites.
- Ajouter `?nb=3` pour obtenir trois visites. Le nombre doit être un entier positif.
- La réponse JSON contient le lieu, la liste des visites et le prix estimé d’un repas en devise locale.

Après un déploiement avec le contexte par défaut :

```text
http://localhost:8080/tp3-lahlou-1.0-SNAPSHOT/api/guide/lieu/Lyon?nb=3
```

La route d’introduction `/api/hello-world` renvoie un texte simple. Sa variante `/api/hello-world/personnes/{nom}` illustre volontairement le statut HTTP 500 demandé dans l’exercice préparatoire.

[Énoncé du TP 3](http://richard.grin.free.fr/emsi/rabat-ia/tp/tp3-rest/index.html)
