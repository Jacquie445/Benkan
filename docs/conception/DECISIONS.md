# Journal des décisions

Chaque décision importante est notée ici, avec sa date, son contexte et
sa raison. Ce journal sert à garder le projet cohérent et à justifier
les choix devant le jury.

Statuts possibles : **Validée**, **Proposée** (en attente de
validation), **Remplacée** (par une décision plus récente).

## Décisions prises

### D-01 : Spring Boot 4.2.0 avec Java 25 pour l'API
- **Date :** 2026-12-10. **Statut :** Validée.
- **Raison :** version stable par défaut sur Spring Initializr, et
  compatible avec Java 17 à 27 d'après la documentation officielle.
  Java 25 est la version LTS installée sur les postes.
- **Détails :** voir `docs/ENVIRONNEMENT.md`.

### D-02 : Maven avec le lanceur `mvnw`
- **Date :** 2026-12-10. **Statut :** Validée.
- **Raison :** `mvnw` télécharge lui-même la bonne version de Maven.
  Aucune installation de Maven n'est donc nécessaire, et tout le monde
  utilise la même version.

### D-03 : Nom de paquet Java `com.benkan`
- **Date :** 2026-12-10. **Statut :** Validée.
- **Raison :** nom simple, qui ne suppose pas la possession d'un nom
  de domaine. Paquet de l'API : `com.benkan.api`.

### D-04 : Angular sans SSR, styles en CSS, tests avec Vitest
- **Date :** 2026-12-10. **Statut :** Validée.
- **Raison :** l'interface `admin/` est réservée aux agents et aux
  administrateurs. Elle n'a pas besoin de référencement, donc pas de
  rendu côté serveur. CSS simple, sans bibliothèque supplémentaire.
  Vitest est le choix par défaut d'Angular 22.

### D-05 : Expo avec le modèle `blank-typescript`
- **Date :** 2026-12-10. **Statut :** Validée.
- **Raison :** c'est le modèle le plus minimal en TypeScript : pas de
  navigation ni de code d'exemple à supprimer. La navigation sera
  choisie plus tard, quand les parcours seront définis.

### D-06 : Pas de fichier AGENTS.md généré par Expo
- **Date :** 2026-12-10. **Statut :** Validée.
- **Raison :** le projet a déjà `CLAUDE.md`. On évite deux sources de
  règles pour les assistants IA.

### D-07 : Fins de ligne fixées par `.gitattributes`
- **Date :** 2026-12-17. **Statut :** Validée.
- **Raison :** le développement se fait sous Windows. Sans règle, git
  peut convertir `api/mvnw` en CRLF, et le script ne s'exécute plus.

### D-08 : Intégration continue avec GitHub Actions
- **Date :** 2026-12-17. **Statut :** Validée.
- **Raison :** vérifier à chaque push que les trois projets se
  construisent et que leurs tests passent sur une machine neuve.

### D-09 : Endpoint technique `GET /api/version`
- **Date :** 2026-12-17. **Statut :** Validée.
- **Raison :** savoir quelle version de l'API tourne, et disposer d'un
  point simple pour tester plus tard la communication avec `admin/`
  et `mobile/`. Ce n'est pas une fonctionnalité métier.
- **Détails :** les routes de l'application sont préfixées par `/api`.
  La version vient du `pom.xml`, par filtrage Maven, pour n'être écrite
  qu'à un seul endroit.

### D-10 : Pas de licence MIT, suppression de `mobile/LICENSE`
- **Date :** 2026-12-17. **Statut :** Validée.
- **Décision :** aucune licence MIT n'est ajoutée au projet. Le fichier
  `mobile/LICENSE`, généré par le modèle Expo, est supprimé.
- **Raison :** ce fichier contenait la licence MIT d'Expo (copyright
  650 Industries). Le garder pouvait laisser croire que le code de
  Benkan est publié sous cette licence. Les licences des
  bibliothèques Expo restent valables de leur côté : elles sont
  fournies avec chaque paquet dans `node_modules`.

## Décisions en attente

| Sujet | Options envisagées | Remarque |
|---|---|---|
| Base de données | PostgreSQL envisagé | Ne rien configurer avant validation (CLAUDE.md) |
| Navigation mobile | À choisir | Après la définition des parcours |
| Périmètre de la V1 | Voir `PERIMETRE_V1.md` | Bloque tout développement métier |
