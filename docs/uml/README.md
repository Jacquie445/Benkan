# Diagrammes UML de Benkan (PlantUML)

Ce dossier contient le **code source PlantUML** de tous les diagrammes UML du
projet. Les diagrammes sont écrits en texte, versionnés avec Git et exportés en
images pour le mémoire.

> Statut : aucun diagramme n'est encore validé. Le périmètre de la première
> version de l'application doit d'abord être figé.

## Organisation

```
docs/uml/
├── README.md            ce fichier
├── commun/
│   ├── style.iuml       style commun (police, couleurs, résolution)
│   └── modele.puml      modèle à copier pour un nouveau diagramme
├── cas-utilisation/     diagrammes de cas d'utilisation
├── sequence/            diagrammes de séquence
├── activite/            diagrammes d'activité
├── classes/             diagramme de classes
├── etats/               diagrammes d'états-transitions
├── deploiement/         diagramme de déploiement
└── images/              exports PNG ou SVG insérés dans le mémoire
```

## Conventions

**Un fichier `.puml` par diagramme**, nommé en minuscules, sans accent ni
espace, avec un préfixe selon le type :

| Type | Préfixe | Exemple |
|---|---|---|
| Cas d'utilisation | `cu-` | `cu-global.puml`, `cu-travailleuse.puml` |
| Séquence | `seq-` | `seq-authentification.puml` |
| Activité | `act-` | `act-recherche.puml` |
| Classes | `cls-` | `cls-domaine.puml` |
| États | `etat-` | `etat-signalement.puml` |
| Déploiement | `dep-` | `dep-architecture.puml` |

**Chaque fichier** :

- commence par l'en-tête du modèle (`commun/modele.puml`) : sujet, numéro de
  figure, auteure, date, statut, besoin concerné ;
- inclut le style commun avec `!include ../commun/style.iuml` ;
- n'a pas de `title` : la légende est ajoutée dans Word, sous la figure.

**Cohérence** : les noms des acteurs, des cas d'utilisation et des classes
doivent être **identiques** dans tous les diagrammes, dans la base de données,
dans le code et dans le texte du mémoire.

**Export** : l'image exportée porte le même nom que son fichier source
(`sequence/seq-authentification.puml` donne `images/seq-authentification.png`).
Toujours régénérer l'image après une modification du `.puml`.

## Créer un nouveau diagramme

1. Copier `commun/modele.puml` dans le bon sous-dossier.
2. Le renommer selon la convention ci-dessus.
3. Remplir l'en-tête, remplacer le contenu d'exemple.
4. Vérifier l'aperçu, exporter l'image dans `images/`.
5. Commit : `docs(uml): ajout du diagramme de séquence d'authentification`.

## Afficher et exporter les diagrammes

**Dans VS Code** : installer l'extension « PlantUML » (auteur : jebbs). Elle
utilise Java, déjà installé sur nos PC. Ouvrir un fichier `.puml` puis
`Alt + D` pour l'aperçu. L'export se fait par la palette de commandes
(« PlantUML: Export Current Diagram »).

**En ligne de commande**, avec `plantuml.jar` téléchargé depuis le site
officiel de PlantUML :

```
java -jar plantuml.jar -tpng -o ../images docs/uml/sequence/*.puml
```

Si l'aperçu signale qu'il ne trouve pas « dot » (Graphviz), installer
Graphviz : certains types de diagrammes en ont besoin selon la version de
PlantUML.

## Diagrammes prévus (à confirmer après validation du périmètre)

- [ ] Cas d'utilisation : global, puis un par acteur
- [ ] Séquence : scénarios principaux
- [ ] Activité : mêmes scénarios que les séquences
- [ ] États : cycle de vie d'un signalement, d'une mise en relation
- [ ] Classes : modèle du domaine
- [ ] Déploiement : application mobile, interface web, API, base de données
