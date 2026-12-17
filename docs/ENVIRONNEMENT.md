# Environnement de développement

Ce document fige les outils et les versions utilisés pour le projet
Benkan. Il ne contient que des valeurs réellement mesurées, avec
l'endroit où elles ont été mesurées.

## 1. Outils de développement

### Rôle de chaque outil

| Outil | Rôle dans le projet |
|---|---|
| Git | Gestion des versions du code source (historique, branches, commits). |
| Node.js | Environnement d'exécution JavaScript. Nécessaire pour les outils de `admin/` (Angular) et de `mobile/` (Expo). |
| npm | Gestionnaire de paquets livré avec Node.js. Installe les dépendances JavaScript et exécute les scripts (`npm test`, `npm run build`...). |
| JDK (Java) | Compile et exécute l'API Spring Boot de `api/`. |
| Angular CLI (`ng`) | Outil en ligne de commande d'Angular : crée le projet `admin/`, le compile, lance le serveur de développement et les tests. |
| Maven Wrapper (`mvnw`) | Fourni dans `api/`. Télécharge automatiquement la bonne version de Maven : il n'est pas nécessaire d'installer Maven sur le poste. |

### Versions mesurées dans l'environnement de travail de Claude

Mesure du 2026-12-10, dans un conteneur Linux (Ubuntu 24.04.5 LTS,
x86_64). Node.js, le JDK et Angular CLI y ont été installés dans les
mêmes versions que celles annoncées pour le poste Windows, afin que
les vérifications soient faites dans des conditions proches.

| Outil | Commande | Résultat mesuré |
|---|---|---|
| Git | `git --version` | git version 2.43.0 |
| Node.js | `node --version` | v24.17.0 |
| npm | `npm --version` | 11.13.0 |
| Java (JDK) | `java -version` | openjdk version "25.0.3" 2026-04-21 LTS, Temurin-25.0.3+9 |
| Angular CLI | `ng version` | Angular CLI 22.0.3 (Node.js 24.17.0, npm 11.13.0) |

Remarque : le JDK Temurin 25.0.3+9 a été téléchargé depuis les
binaires officiels Adoptium, et son empreinte SHA-256 a été vérifiée.
Node.js 24.17.0 a été téléchargé depuis nodejs.org, avec la même
vérification.

### Poste de développement Windows : à mesurer

Ces versions n'ont pas été mesurées par Claude. Pour les relever,
exécuter dans un terminal (PowerShell) puis compléter le tableau :

```
git --version
node --version
npm --version
java -version
ng version
```

| Outil | Résultat mesuré sur le poste Windows |
|---|---|
| Git | à compléter |
| Node.js | à compléter |
| npm | à compléter |
| Java (JDK) | à compléter |
| Angular CLI | à compléter |

## 2. Compatibilité vérifiée dans la documentation officielle

Consultée le 2026-12-10.

- **Spring Boot** (https://docs.spring.io/spring-boot/system-requirements.html) :
  Spring Boot 4.2.0 demande au minimum Java 17 et est compatible
  jusqu'à Java 27 inclus. Il demande Maven 3.6.3 ou plus récent.
  Spring Initializr (https://start.spring.io) propose 4.2.0 comme
  version stable par défaut.
- **Angular** (https://angular.dev/reference/versions) : Angular 22.x
  demande Node.js `^22.22.3 || ^24.15.0 || ^26.0.0` et TypeScript
  `>=6.0.0 <6.1.0`. Node.js 24.17.0 est donc compatible.
- **Expo** (https://docs.expo.dev/get-started/create-a-project/) :
  commande officielle de création : `npx create-expo-app@latest`.

## 3. Versions figées des projets

Relevées le 2026-12-10 dans les fichiers du dépôt (`pom.xml`,
`maven-wrapper.properties`, `package.json`) et, pour les paquets npm,
avec `npm ls --depth=0` (version réellement installée d'après le
fichier `package-lock.json`).

### api/ (Spring Boot)

Généré avec Spring Initializr (https://start.spring.io) : projet
Maven, langage Java, paquet `com.benkan.api`.

| Élément | Version | Source |
|---|---|---|
| Spring Boot | 4.2.0 | `pom.xml` (parent `spring-boot-starter-parent`) |
| Java cible | 25 | `pom.xml` (propriété `java.version`) |
| Maven (via `mvnw`) | 3.10.2 | `.mvn/wrapper/maven-wrapper.properties` |
| Maven Wrapper | 3.3.4 | `.mvn/wrapper/maven-wrapper.properties` |

Dépendances choisies : Spring Web (`spring-boot-starter-webmvc`),
Validation (`spring-boot-starter-validation`), Actuator
(`spring-boot-starter-actuator`), plus leurs dépendances de test
générées par Initializr. Aucune base de données, aucune sécurité.

### admin/ (Angular)

Généré avec `ng new` (Angular CLI 22.0.3) : routage, styles CSS, sans
rendu côté serveur (SSR), composants standalone, mode strict, tests
avec Vitest (valeur par défaut d'Angular 22).

| Élément | Version installée | Contrainte dans `package.json` |
|---|---|---|
| Angular (`@angular/core`) | 22.3.3 | `^22.0.0` |
| Angular CLI du projet (`@angular/cli`) | 22.3.1 | `^22.0.3` |
| `@angular/build` | 22.3.1 | `^22.0.3` |
| TypeScript | 6.0.3 | `~6.0.2` |
| RxJS | 7.8.2 | `~7.8.0` |
| Vitest | 4.1.12 | `^4.0.8` |

Remarque : le symbole `^` autorise npm à installer la dernière version
mineure. C'est pourquoi le projet utilise Angular 22.3.x, alors que le
CLI installé globalement est en 22.0.3. Les deux sont compatibles
(même version majeure 22). Les commandes `npm run ...` utilisent le
CLI local du projet.

### mobile/ (Expo / React Native)

Généré avec la commande officielle
`npx create-expo-app@latest mobile --template blank-typescript --no-agents-md`
(create-expo-app 5.0.0).

| Élément | Version installée | Contrainte dans `package.json` |
|---|---|---|
| Expo SDK (`expo`) | 58.1.4 | `~58.1.4` |
| React Native | 0.88.2 | `0.88.2` |
| React | 19.3.0 | `19.3.0` |
| TypeScript | 6.0.3 | `~6.0.3` |
| `expo-status-bar` | 58.0.6 | `~58.0.6` |
| `@types/react` | 19.3.3 | `~19.3.0` |

Historique : le projet a été généré le 2026-12-10 avec Expo 58.1.2.
Le 2026-12-17, `npx expo install --check` a signalé la version 58.1.4
comme attendue. Le projet a été mis à jour avec
`npx expo install --fix`, puis revérifié (contrôle des versions,
contrôle des types, bundle Android).

## 4. Vérifications réalisées (2026-12-10)

Toutes ont été lancées dans l'environnement Linux décrit en section 1,
pas sur le poste Windows.

| Projet | Commande | Résultat |
|---|---|---|
| api | `./mvnw verify` | BUILD SUCCESS, 1 test exécuté, 0 échec (Java 25.0.3) |
| api | `java -jar target/api-0.0.1-SNAPSHOT.jar` puis `GET /actuator/health` | `{"status":"UP"}` |
| admin | `npx ng build` | Compilation réussie |
| admin | `npx ng test --watch=false` | 1 fichier de test, 2 tests réussis |
| mobile | `npx expo install --check` | « Dependencies are up to date » |
| mobile | `npx tsc --noEmit` | Aucune erreur de type |
| mobile | `npx expo export --platform android` | Bundle JavaScript Android généré (595 modules) |
| mobile | `npx expo-doctor@latest` | 18/20 contrôles réussis. Les 2 échecs viennent du réseau : l'environnement de vérification n'avait pas accès à `exp.host` ni à React Native Directory. Ces deux contrôles ne sont donc pas vérifiés. |

Non vérifié :
- exécution de l'application mobile sur un téléphone, un émulateur
  Android ou Expo Go ;
- ouverture de l'interface `admin/` dans un navigateur (`ng serve`) ;
- toutes les commandes ci-dessus sur le poste Windows.

Point connu : `npm audit` signale dans `mobile/` 3 vulnérabilités de
gravité modérée dans `minimatch`, une dépendance indirecte d'Expo. Le
correctif automatique (`npm audit fix --force`) installerait Expo 52,
un retour en arrière majeur. Il n'a donc pas été appliqué.
