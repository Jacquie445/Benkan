# Benkan

Application mobile inclusive de mise en relation entre particuliers et
employées de maison au Mali.

Projet de mémoire de Master 2 en Génie Logiciel (TechnoLAB-ISTA,
2025-2026).

## Statut

**En cours de conception.** Aucune fonctionnalité métier n'est
réalisée et rien n'est publié ni déployé. Le dépôt contient pour
l'instant le socle technique : la structure du projet et trois projets
minimaux générés par les outils officiels.

## Organisation du dépôt

| Dossier | Contenu |
|---|---|
| `api/` | API REST en Spring Boot (Java) |
| `admin/` | Interface web d'administration en Angular (TypeScript) |
| `mobile/` | Application mobile en React Native avec Expo (TypeScript) |
| `docs/` | Documentation du projet : `docs/ENVIRONNEMENT.md` (outils et versions) et `docs/conception/` (périmètre, acteurs, cas d'utilisation, décisions) |

## Prérequis

Les outils et leurs versions sont décrits dans
[docs/ENVIRONNEMENT.md](docs/ENVIRONNEMENT.md).

## Configuration

Le fichier `.env.example` décrit les variables d'environnement
attendues, sans aucune valeur secrète. Ne jamais committer de fichier
`.env` contenant de vraies valeurs.
