
# Projet Validation de Formulaire



## Description du Projet
Cest un logiciel qui consiste a faire la validation des déclarations d'activités de formation continue pour les membres d'un ordre professionnel. Les membres de chaque ordre doivent compléter un certain nombre d'heures de formation sur une période de cycle spécifique. Le logiciel, sans interface utilisateur, est conçu pour traite les déclarations sous format JSON, validant les informations selon des règles définies.

## Table des Matières
1. [Technologies Utilisées](#technologies-utilisées)
2. [Pré-requis](#pré-requis)
3. [Instructions d'Installation](#instructions-dinstallation)
4. [Instructions d'Utilisation](#instructions-dutilisation)
5. [Documentation](#documentation)
6. [Exigences fonctionnelles](#exigences-fonctionnelles)

## Technologies Utilisées
- **Langage** : Java (openjdk-23)
- **Libraries** :
  - `json-simple 1.1.1`
- **Tests** : JUnit
  - `junit-jupiter-api-5.8.1.jar`
  - `junit-jupiter-params-5.8.1.jar`
  - `junit-platform-engine-1.8.1.jar`
  - `junit-jupiter-5.8.1.jar`
  - `junit-jupiter-engine-5.8.1.jar`
  - `junit-platform-commons-1.8.1.jar`

- **Environnement de Développement** : IntelliJ IDEA
- **Système de Contrôle de Version** : GitLab (dépôt nommé `inf2050-a24-projet-equipe17`)
- **Formats des Fichiers** : JSON pour les fichiers d'entrée et de sortie (encodage UTF-8)

## Pré-requis
- **Java** : JDK 23 installé
- **IntelliJ IDEA** : Environnement de développement intégré
- **Git** : Pour cloner le dépôt GitLab

## Instructions d'Installation
1. Cloner le dépôt depuis GitLab :
   ```bash
   git clone https://gitlab.uqam.ca/inf2050-a24-projet-equipe17
   ```
2. Ouvrir le projet dans IntelliJ IDEA.
3. Configurer le projet pour utiliser Java JDK 23.

## Instructions d'Utilisation
Pour exécuter le programme et effectuer la validation des déclarations d'activités de formation continue :

1. Dans IntelliJ, aller à `Edit Configuration` -> `New Application`.
2. Définir la classe `FormationContinue` comme classe la `main`.
3. Ajouter en argument `input.json` et `output.json`.
4. Exécuter le programme avec Java 23. Le fichier `output.json` contiendra les résultats de validation, incluant les erreurs ou avertissements si des règles n'ont pas été respectées.

##### Étapes pour mettre à jour le projet sur GitLab
Au fil du projet on mettait à jour le projet à travers des commandes, voici les commandes utiliser :
- `git init` : initialisez le dépôt Git dans votre répertoire de projet.

- `git status` : vérifiez l'état de vos fichiers et répertoires

- `git add .` : ajoutez tous les fichiers et répertoires à l'index Git.

- `git commit -m "Message de commit"` : committez vos modifications avec un message de commit.

- `git push` : mettez à jour votre dépôt GitLab avec les modifications.
- `git checkout main`: dirriger vers la branche main
- `git pull` : Met à jour le travail local à partir du dépôt distant.
- `git checkout nom_de_la_branche` : Se déplace vers la branche spécifiée.
- `git merge`: Fusionne la branche courante avec une autre (`main`), pour mettre à jour les modifications.

## Documentation
Le logiciel valide les informations selon plusieurs règles et exigences pour les ordres professionnels (architectes, géologues, psychologues). Les règles sont définies en fonction du type d'ordre, du cycle de formation, des catégories reconnues, des heures minimales et maximales, ainsi que des conditions de transfert d'heures.

- `FormationContinue` : Classe principale qui gère le processus de validation.
- `LectureDeFichierJSON` : Cette classe lit et analyse les fichiers JSON d'entrée. Elle extrait les données des formulaires de formation continue pour les ordres professionnels et les convertit en objets Java que le programme peut traiter.
- `CreateurDeFichierSortieJSON` : Gère la création et la manipulation d'un fichier JSON de sortie, permettant d'ajouter des erreurs, de vérifier si un dossier est complet, d'afficher les résultats, et de sauvegarder le contenu formaté dans un fichier.
- `Formulaire` : Représente le formulaire à valider, avec des méthodes pour lire le JSON d'entrée.
- `FormulaireEntrant` et `FormulaireSortant` : Gèrent respectivement la lecture et l'écriture des fichiers JSON.
- `Activite` : Représente une activité dans le formulaire.
- `Utilitaire` : Contient des méthodes utilitaires pour la validation.
- `VerificateurDePermis` : Valide les numéros de permis.
- `VerificateurDeFormulaire` : Contient les méthodes de validation pour le formulaire (cycle, catégories, heures).
- `VerificateurDeFormulairePsychologues`, `VerificateurFormulaireArchitectes`, et `VerificateurDeFormulaireGeologues` : Héritent de `VerificateurDeFormulaire` et appliquent des règles de validation spécifiques aux psychologues, architectes, et géologues respectivement.

### Exigences Fonctionnelles
1. Validation de la structure du fichier JSON d'entrée.
2. Vérification du cycle de formation (uniquement les cycles spécifiés sont acceptés).
3. Validation du numéro de permis (lettre suivie de 4 chiffres, parmi les lettres A, R, S ou Z.).
4. Contrôle de la durée minimale et maximale des heures selon les règles de chaque ordre :
   - **Architectes** : Minimum de 40 heures par cycle, dont 17 heures dans les catégories principales.
   - **Géologues** : Minimum de 55 heures par cycle, sans transfert d'heures.
   - **Psychologues** : Minimum de 90 heures par cycle, sans transfert d'heures.
5. Validation des catégories reconnues et des dates des activités, avec gestion des heures pour les activités répétées sur plusieurs jours.

### Exemples de Fichiers
#### Fichier d'entrée `input.json`
```json
{
  "numero_de_permis": "A0001",
  "cycle": "2023-2025",
  "heures_transferees_du_cycle_precedent": 2,
  "ordre": "Géologues",
  "activites": [
    {
      "description": "Cours sur la déontologie",
      "categorie": "cours",
      "heures": 14,
      "date": "2024-03-20"
    }
  ]
}
```

#### Fichier de sortie `output.json`
```json
{
  "complet": false,
  "erreurs": [
    "L'activité Visite d'établissements architecturaux est dans une catégorie non reconnue. Elle sera ignorée.",
    "Il manque 2 heures de formation pour compléter le cycle."
  ]
}
```

