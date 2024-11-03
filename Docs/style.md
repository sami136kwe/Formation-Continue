# Style de Code

## Langue
La langue utilisée pour nommer les variables, méthodes, classes et rédiger les commentaires est le français.

## Conventions de Nommage
- **Classes et Interfaces** : Les noms de classes et d'interfaces commencent par une majuscule et utilisent le style PascalCase.
- **Méthodes et Variables** : Les noms de méthodes et de variables commencent par une minuscule et utilisent le style camelCase.
- **Constantes** : Les noms de constantes sont en majuscules avec des mots séparés par des tirets bas `_`.

## Structure du Code

### Formulaire

- Contient un objet `ParseurJSON` pour parser des fichiers JSON.
- Prend en parametre le chemin du fichier JSON

### FormulaireEntrant

- Contient des méthodes pour lire et parser le formulaire JSON.
- Le constructeur prend le chemin du fichier JSON en paramètre.

  #### Activite

- Elle contient des variable pour `get` la description, la catégorie, les heures, et la date de l'activité.


### FormulaireSortant

- Contient des méthodes pour écrire le résultat généré par le logiciel.
- Le constructeur prend le chemin du fichier JSON en paramètre.


### ParseurJSON
- La classe pour parser les fichiers JSON.
- Elle contient des méthodes pour lire et écrire et prendre des données du fichier JSON et
  un constructeur qui prend en paramètre le chemin du fichier JSON.


### Utilitaire
- compare des chaînes de caractères qui se trouve dans le fichier json au donnee du tableaux.
- Elle est utilisée par la classe `VerficateurDeFormulaire` et `VerficateurDePermis`.

### VerificateurDeFormulaire
-  on vérifie les données du formulaire.
- Elle contient des méthodes pour vérifier les heures maximum et minimum demander des activités de formation continue,
  les activités de formation continue et les dates valide du cycle.


### VerificateurDePermis
- on vérifie les numéros de permis.
- Elle contient des méthodes pour vérifier la validité de la lettre de la longeur et des valeurs du numéro de permis.
- Elle fait appelle a la classe `Utilitaire`
- Elle possède un constructeur qui prend en paramètre le numéro de permis.

### Tests
- la classe `VerificateurDeFormulaireTest` vérifient les méthodes de la classe `VerificateurDeFormulaire`.
- la classe `VerificateurDePermisTest` vérifient les méthodes de la classe `VerificateurDePermis`.

### Fichiers JSON
- lis et écrits à l'aide de la classe `ParseurJSON`.


  ## Comment exécuter le programme
1- `Edit Configuration` -> `New Application`

2- Mettre la classe `FormationContinue` comme la classe main

3- Mettre en argument `input.json` et `output.json`

4- Exécuter le programme avec le `Java 22`

## Commentaires
- Les commentaires sont rédigés en français.
