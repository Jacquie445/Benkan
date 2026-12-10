# Benkan

Application mobile inclusive de mise en relation entre particuliers et
employées de maison au Mali. Projet de mémoire de Master 2 en Génie
Logiciel (TechnoLAB-ISTA, 2025-2026), réalisé en binôme par deux
étudiantes. Thème officiel : « Conception et développement d'une
application mobile inclusive de mise en relation entre particuliers et
employées de maison au Mali ». Ne jamais le modifier.

## Statut
Phase de conception. Le périmètre de la première version n'est PAS
encore validé. Ne pas ajouter de fonctionnalité métier sans demande
explicite et validée.

## Stack (à figer dans docs/ENVIRONNEMENT.md)
- api/ : Spring Boot (Java), API REST
- admin/ : Angular (TypeScript), interface web pour agents et
  administrateurs
- mobile/ : React Native avec Expo (TypeScript)
- Base de données : pas encore choisie (PostgreSQL envisagé, décision
  à valider). Ne pas configurer de base de données tant que ce n'est
  pas validé.

## Principes du produit
- L'inclusion numérique est l'axe central : parcours courts, audio,
  pictogrammes, faible consommation de données, utilisation possible
  par des personnes peu alphabétisées.
- Respect de la dignité des travailleuses. Protection des données
  personnelles dès la conception : collecter le minimum, aucun
  document d'identité en clair.
- Pas de critères de recherche discriminatoires (âge, situation
  familiale) tant qu'une analyse juridique et éthique ne les valide
  pas.

## Règles de travail
- Avancer par petites étapes. Un commit par tâche, message au format
  feat:, fix:, docs:, test:, chore:, rédigé en français.
- Expliquer chaque choix technique en termes simples : les
  étudiantes doivent pouvoir le défendre devant un jury. Après chaque
  tâche, résumer ce qui a été fait, les fichiers clés, comment le
  tester, et ce qu'il faut comprendre.
- Ne jamais présenter une fonctionnalité comme réalisée, testée ou
  déployée si elle ne l'est pas réellement. Rapporter les résultats
  réels des commandes, y compris les échecs.
- Ne jamais inventer de données, de références, d'URL ou de versions.
  Vérifier dans la documentation officielle.
- Ajouter une dépendance seulement si elle est justifiée
  (utilité, compatibilité, faisabilité) et demander avant.
- Ne jamais committer de secret, de clé, de jeton, de mot de passe
  ni de donnée réelle. Utiliser des données de test fictives et un
  fichier .env.example.
- Demander avant toute décision structurante ou tout changement de
  stack, et signaler toute contradiction avec les documents du projet.
- Ne pas exécuter git push sans accord explicite.
- Garder le code, la base, les diagrammes et la documentation
  cohérents entre eux.

## Contexte académique
L'école teste l'usage de l'IA. Le code doit rester lisible,
commenté là où c'est utile, et compréhensible par des étudiantes.
