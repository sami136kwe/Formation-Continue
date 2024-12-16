# Projet Validation de Formulaire

## Description du Projet

C'est un logiciel qui consiste à effectuer la validation des déclarations d'activités de formation continue pour les membres d'un ordre professionnel. Les membres de chaque ordre doivent compléter un certain nombre d'heures de formation sur une période de cycle spécifique. Le logiciel, sans interface utilisateur, est conçu pour traiter les déclarations sous format JSON, validant les informations selon des règles définies.

---

## Table des Matières

- [Technologies Utilisées](#technologies-utilisées)
- [Pré-requis](#pré-requis)
- [Instructions d'Installation](#instructions-dinstallation)
- [Instructions d'Utilisation](#instructions-dutilisation)
- [Exécution de l'Application](#exécution-de-lapplication)
- [Documentation](#documentation)
- [Exigences Fonctionnelles](#exigences-fonctionnelles)
- [Exemples de Fichiers](#exemples-de-fichiers)

---

## Technologies Utilisées

- **Langage** : Java (openjdk-21)
- **Outil de Construction** : Apache Maven
- **Bibliothèques** :
  - **`json-simple` (v1.1.1)** : Pour lire et écrire des fichiers JSON.
  - **`JUnit` (v5.7.0 et v5.9.0)** : Framework de tests unitaires pour valider les fonctionnalités.
    - **`junit-jupiter-api`** : API principale de JUnit pour définir et exécuter des tests.
    - **`junit-jupiter-engine`** : Moteur d'exécution pour les tests JUnit 5.
  - **`Mockito` (v3.6.28)** : Pour créer des mocks et simuler des comportements lors des tests unitaires.
- **Plugins Maven** :
  - **`maven-shade-plugin` (v3.2.4)** : Pour empaqueter l'application en un fichier JAR exécutable avec toutes les dépendances incluses.
  - **`jacoco-maven-plugin` (v0.8.12)** : Pour mesurer la couverture des tests.
- **Environnement de Développement** : IntelliJ IDEA
- **Système de Contrôle de Version** : GitLab
- **Formats des Fichiers** : JSON pour les fichiers d'entrée et de sortie (encodage UTF-8)

---

## Pré-requis

- **Java** : JDK 21 installé
- **Maven** : Outil de gestion de dépendances
- **IntelliJ IDEA** : Environnement de développement intégré
- **Git** : Pour cloner le dépôt GitLab

---

## Instructions d'Installation

1. Cloner le dépôt depuis GitLab :
   ```bash
   git clone https://gitlab.uqam.ca/inf2050-a24-projet-equipe17
   ```
2. Ouvrir le projet dans IntelliJ IDEA.
3. Configurer le projet pour utiliser Java JDK 21.
4. Installer les dépendances et compiler le projet avec Maven :
   ```bash
   mvn clean package
   ```

---

## Instructions d'Utilisation

Pour exécuter le programme et effectuer la validation des déclarations d'activités de formation continue :

1. Dans IntelliJ, aller à **Edit Configuration** -> **New Application**.
2. Définir la classe `FormationContinue` comme classe principale.
3. Ajouter en argument `input.json` et `output.json`.
4. Exécuter le programme avec Java 21. Le fichier `output.json` contiendra les résultats de validation, incluant les erreurs ou avertissements si des règles n'ont pas été respectées.

---

## Exécution de l'Application

Une fois le projet compilé, l'application peut être exécutée directement avec les commandes suivantes :

### Compilation du projet

Assurez-vous de compiler et empaqueter le projet avant exécution :
```bash
mvn clean package
```

### Commandes pour exécuter le JAR

1. **Naviguer dans le répertoire cible :**
   ```bash
   cd .\target\
   ```

2. **Réinitialiser les statistiques :**
   Cette commande réinitialise les statistiques des déclarations traitées :
   ```bash
   java -jar .\equipe17-1.0-SNAPSHOT.jar -SR
   ```

3. **Afficher les statistiques :**
   Cette commande affiche un résumé des statistiques sans modifier les fichiers existants :
   ```bash
   java -jar .\equipe17-1.0-SNAPSHOT.jar -S
   ```

4. **Valider un fichier JSON :**
   Spécifiez un fichier d'entrée et un fichier de sortie pour traiter une déclaration :
   ```bash
   java -jar .\equipe17-1.0-SNAPSHOT.jar ..\src\main\Ressources\input.json ..\src\main\Ressources\output.json
   ```

---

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

---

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

---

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

