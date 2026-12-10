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

À compléter après la génération des trois projets.
