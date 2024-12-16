# Projet Validation de Formulaire

## Description du Projet

C'est un logiciel qui consiste à effectuer la validation des déclarations d'activités de formation continue pour les membres d'un ordre professionnel. Les membres de chaque ordre doivent compléter un certain nombre d'heures de formation sur une période de cycle spécifique. Le logiciel, sans interface utilisateur, est conçu pour traiter les déclarations sous format JSON, validant les informations selon des règles définies.

## Table des Matières

- [Technologies Utilisées](#technologies-utilisées)
- [Pré-requis](#pré-requis)
- [Instructions d'Installation](#instructions-dinstallation)
- [Instructions d'Utilisation](#instructions-dutilisation)
- [Documentation](#documentation)
- [Exigences Fonctionnelles](#exigences-fonctionnelles)
- [Exemples de Fichiers](#exemples-de-fichiers)

## Technologies Utilisées

- **Langage** : Java (openjdk-23)
- **Bibliothèques** :
  - json-simple 1.1.1
  - JUnit (tests) :
    - junit-jupiter-api-5.8.1.jar
    - junit-jupiter-params-5.8.1.jar
    - junit-platform-engine-1.8.1.jar
    - junit-jupiter-5.8.1.jar
    - junit-jupiter-engine-5.8.1.jar
    - junit-platform-commons-1.8.1.jar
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

1. Dans IntelliJ, aller à **Edit Configuration** -> **New Application**.
2. Définir la classe `FormationContinue` comme classe principale.
3. Ajouter en argument `input.json` et `output.json`.
4. Exécuter le programme avec Java 23. Le fichier `output.json` contiendra les résultats de validation, incluant les erreurs ou avertissements si des règles n'ont pas été respectées.

### Options Supplémentaires

- Pour afficher les statistiques :
  ```bash
  java -jar FormationContinue -S
  ```
- Pour réinitialiser les statistiques :
  ```bash
  java -jar FormationContinue -SR
  ```
  Un message de confirmation sera affiché à la console.

### Gestion de Versions avec GitLab

Voici les commandes utilisées pour mettre à jour le projet :

- Initialiser le dépôt Git :
  ```bash
  git init
  ```
- Ajouter les fichiers :
  ```bash
  git add .
  ```
- Committer les modifications :
  ```bash
  git commit -m "Message de commit"
  ```
- Mettre à jour le dépôt distant :
  ```bash
  git push
  ```
- Autres commandes courantes :
  - `git pull` : Mettre à jour le travail local à partir du dépôt distant.
  - `git merge` : Fusionner les modifications entre branches.
  - `git checkout nom_de_la_branche` : Se déplacer vers une branche spécifique.

## Documentation

### Classes Principales

- **`FormationContinue`** : Classe principale qui gère le processus de validation.
- **`LectureDeFichierJSON`** : Lit et analyse les fichiers JSON d'entrée pour extraire les données.
- **`CreateurDeFichierSortieJSON`** : Crée et manipule les fichiers JSON de sortie en affichant les erreurs ou résultats.
- **`Formulaire`** : Représente le formulaire à valider.
- **`VerificateurDeFormulaire`** : Contient les méthodes de validation pour les formulaires.
  - **Sous-classes spécialisées** :
    - `VerificateurDeFormulairePsychologues`
    - `VerificateurFormulaireArchitectes`
    - `VerificateurDeFormulaireGeologues`
    - `VerificateurDeFormulairePodiatres` (nouveau)
- **`GestionnaireDeStatistiques`** : Gère les statistiques sur les déclarations (nouveau).
- **`ExitManager`** : Gère les sorties du système (nouveau).

## Exigences Fonctionnelles

1. Validation de la structure du fichier JSON d'entrée.
2. Validation des cycles de formation acceptés.
3. Validation du numéro de permis selon des formats précis.
4. Contrôle des heures minimales et maximales pour chaque ordre professionnel :
   - **Architectes** : Minimum de 40 heures par cycle, dont 17 heures dans les catégories principales.
   - **Géologues** : Minimum de 55 heures par cycle, sans transfert d'heures.
   - **Psychologues** : Minimum de 90 heures par cycle, sans transfert d'heures.
   - **Podiatres** (nouveau) : Minimum de 60 heures par cycle avec des exigences spécifiques pour certaines catégories.
5. Validation des activités (catégories reconnues, durées, dates, etc.).
6. Calcul et gestion des statistiques des déclarations (nouveau).

## Exemples de Fichiers

### Fichier d'entrée `input.json`

```json
{
  "numero_de_permis": "A0001",
  "cycle": "2023-2025",
  "heures_transferees_du_cycle_precedent": 2,
  "ordre": "Géologues",
  "sexe": 1,
  "nom": "Lyafy",
  "prenom": "Mehdi",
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

### Fichier de sortie `output.json`

```json
{
  "complet": false,
  "erreurs": [
    "L'activité Visite d'établissements architecturaux est dans une catégorie non reconnue. Elle sera ignorée.",
    "Il manque 2 heures de formation pour compléter le cycle."
  ]
}
```


