# Dossier de conception

Ce dossier regroupe les documents de conception de Benkan. Ce sont pour
l'instant des **squelettes** : ils posent la structure et les questions
à trancher, mais ne contiennent aucune décision métier tant que le
binôme ne l'a pas validée.

| Document | Rôle | État |
|---|---|---|
| [PERIMETRE_V1.md](PERIMETRE_V1.md) | Ce que la première version fera, et ne fera pas | À rédiger et valider |
| [ACTEURS.md](ACTEURS.md) | Qui utilise le système, et avec quels besoins et contraintes | À compléter |
| [CAS_UTILISATION.md](CAS_UTILISATION.md) | Ce que chaque acteur peut faire, sous forme de cas d'utilisation | À rédiger après le périmètre |
| [DECISIONS.md](DECISIONS.md) | Journal des décisions techniques et de conception, avec leurs raisons | Tenu à jour |

## Ordre conseillé

1. Valider le périmètre de la V1.
2. Compléter les acteurs.
3. Rédiger les cas d'utilisation, puis les diagrammes UML (cas
   d'utilisation, classes, séquence), qui doivent rester cohérents
   avec ces documents.

## Règle de cohérence

Toute décision prise ici doit être reportée dans `DECISIONS.md` et,
si besoin, dans `CLAUDE.md` et `docs/ENVIRONNEMENT.md`.
