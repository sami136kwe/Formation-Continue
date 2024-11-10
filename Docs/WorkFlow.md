
# Workflow Git pour le Projet

Ce document décrit le workflow Git à utiliser pour le projet. Nous avons adopté une approche de *Feature Branch* pour structurer le développement et faciliter la collaboration.

## 1. Structure des Branches

Le projet utilise une branche principale et des branches temporaires pour les fonctionnalités.

- **main** : Branche de production contenant la version stable du projet.

### Branches de fonctionnalités :

- **psychologue** : Branche de fonctionnalité dédiée aux tâches et ajouts requis pour les psychologues.

- **add-order-field-and-validator** : Branche pour l’ajout du champ `ordre` et les fonctionnalités pour les architectes.

- **fonctionnalites** : Branche pour la fonctionnalité géologues.

- **architectes** : Branche pour ajouter des méthodes, tests et corrections pour les architectes.

- **updatejsonreader** : Branche créée pour la séparation du parseur JSON en deux classes suivant le principe de responsabilité unique (SRP).

- **Javadoc** : Cette branche est dédiée à la documentation du code. Elle contient les modifications apportées uniquement pour documenter les classes, méthodes, et attributs en utilisant le format de Javadoc. Cela permet de garder la documentation à jour sans toucher aux fonctionnalités ou à la logique de l'application.

- **Refactoring** : Cette branche est utilisée pour améliorer le code sans en modifier le comportement. Les modifications incluent la simplification du code, la réorganisation de la structure, et l'optimisation de la lisibilité et de la maintenabilité. Le but est d'améliorer la qualité du code sans affecter les fonctionnalités existantes.





## 2. Workflow de Développement

### Étapes pour Développer une Nouvelle Fonctionnalité

1. **Créer une branche de fonctionnalité**

   Nommer la branche selon le format `feature/nom-de-la-fonctionnalite` pour décrire brièvement la fonctionnalité en cours.

   ```bash
   git checkout main
   git checkout -b feature/nom-de-la-fonctionnalite
   ```

2. **Développer la fonctionnalité**

   Travailler sur la branche (par exemple, `add-order-field-and-validator`, `psychologues`, `fonctionnalites`,`architectes`,`updatejsonreader`,`Javadoc`,`Refactoring`) et faire des commits réguliers. Utiliser des messages de commit clairs pour expliquer les changements.

   ```bash
   git add .
   git commit -m "Description des changements apportés"
   ```

3. **Créer une Merge Request**

   Une fois la fonctionnalité terminée, ouvrir une *Merge Request* (MR) pour réviser la branche avant fusion. Les membres de l’équipe examinent le code, proposent des modifications, et approuvent la MR si elle est prête.

4. **Intégrer la fonctionnalité dans main**

   Basculer sur `main`, fusionner la branche de fonctionnalité et résoudre les éventuels conflits :

   ```bash
   git checkout main
   git merge feature/nom-de-la-fonctionnalite
   ```

5. **Supprimer la branche de fonctionnalité**

   Une fois fusionnée, supprimer la branche localement et éventuellement à distance pour garder le dépôt propre :

   ```bash
   git branch -d feature/nom-de-la-fonctionnalite
   git push origin main
   ```

## 3. Règles de Collaboration

1. Créer une branche par fonctionnalité pour éviter les conflits et faciliter la relecture.
2. Utiliser des messages de commit clairs pour chaque changement.
3. Faire des *Pull Requests* (PR) pour réviser les branches avant fusion.
4. Effectuer des *Merge Requests* pour permettre des revues de code avant de fusionner les branches.
5. Éviter de travailler directement sur `main` pour préserver la stabilité de la version de production et de développement.

