# inf2050-a24-projet-equipe17
#
#
# Projet Validation de Formulaire

Ce projet est destiné à vérifier un formulaire de formation en fonction de règles et critères spécifiques. Il est codé en Java et utilise la bibliothèque JSON.simple1.1.1 pour analyser les fichiers JSON.

#### Étapes pour reproduire le projet
#
##### Étape 1 : Installation des dépendances
#
- Assurez-vous d'avoir Java 22 sur votre système.
- Téléchargez la bibliothèque JSON.simple1.1.1 et ajoutez-la à votre projet.


##### Étape 2 : Création des classes
#
Créez les classes suivantes :

- `FormationContinue` : la classe principale qui lance le processus de validation.
- `VerificateurDeFormulaire` : la classe qui contient les méthodes de validation.
- `Formulaire` : la classe qui représente le formulaire à valider.
- `FormulaireEntrant` : la classe qui lit et parse le fichier JSON d'entrée.
- `FormulaireSortant` : la classe qui écrit les résultats de la validation dans un fichier JSON de sortie.
- `Activite` : la classe qui représente une activité dans le formulaire.
- `ParseurJSON` : la classe qui parse les fichiers JSON.
- `Utilitaire` : la classe qui contient des méthodes utilitaires pour la validation.
- `VerificateurDePermis` : la classe qui valide les numéros de permis.


##### Étape 3 : Configuration des fichiers JSON
#
Créez un fichier JSON d'entrée qui contient les données du formulaire à valider. Le fichier doit avoir la structure suivante :
```bash
1{
2  "numero_de_permis": "XXXXX",
3  "cycle": "XXXX-XXXX",
4  "heures_transferees_du_cycle_precedent": X,
5  "activites": [
6    {
7      "description": "XXXX",
8      "categorie": "XXXX",
9      "heures": X,
10      "date": "XXXX-XX-XX"
11    },
12    ...
13  ]
14}
```
Créez un fichier JSON de sortie qui contiendra les résultats de la validation.

##### Étape 4 : Lancement du projet
#
Voici les classes à implementer :
#
##### FormationContinue
#
- `main` : la méthode principale qui lance le processus de validation. Elle vérifie les arguments de la ligne de commande et appelle la méthode VerifierFormation pour valider le formulaire.

##### VerificateurDeFormulaire
#
- `VerifierFormation` : la méthode qui lance la validation du formulaire. Elle appelle les méthodes de validation pour vérifier les données du formulaire.

- `validerLeCycle` : la méthode qui valide le cycle. Elle vérifie si le cycle est dans les dates acceptées.

- `validerToutesLesCategoriesDesActivites` : la méthode qui valide les catégories des activités. Elle vérifie si les catégories sont dans la liste des catégories acceptées.

- `verificationDesHeuresActivitesPrincipales` : la méthode qui valide les heures des activités principales. Elle vérifie si les heures sont suffisantes pour les activités principales.

- `verificateurHeuresCategoriesSecondaires` : la méthode qui valide les heures des catégories secondaires. Elle vérifie si les heures sont suffisantes pour les catégories secondaires.

- `verificationDesHeuresTotales` : la méthode qui valide les heures totales. Elle vérifie si les heures totales sont suffisantes pour le cycle.


##### Formulaire
#
- `FormulaireInit` : la méthode qui initialise le formulaire. Elle lit et parse le fichier JSON d'entrée.

##### FormulaireEntrant
#
- `formulaireEntrantInit` : la méthode qui lit et parse le fichier JSON d'entrée. Elle initialise les attributs du formulaire.

##### FormulaireSortant
#
- `formulaireSortantInit` : la méthode qui écrit les résultats de la validation dans un fichier JSON de sortie. Elle initialise les attributs du formulaire de sortie.

##### Activite
#
- `Activite` : la méthode qui crée une nouvelle activité. Elle initialise les attributs de l'activité.

##### ParseurJSON
#
- `initializeJSON` : la méthode qui initialise les fichiers JSON. Elle lit et parse les fichiers JSON d'entrée et de sortie.

- `getFichierEntree` : la méthode qui retourne le fichier JSON d'entrée.

- `getAttributEntree` : la méthode qui retourne un attribut du fichier JSON d'entrée.

- `sauvegarderFicherResultat` : la méthode qui écrit les résultats de la validation dans un fichier JSON de sortie.

##### Utilitaire
#
- `comparerStringEtTableau` : la méthode qui compare une chaîne de caractères avec un tableau de chaînes de caractères.

- `comparerCharEtTableau` : la méthode qui compare un caractère avec un tableau de caractères.

- `charEstUnNombre` : la méthode qui vérifie si un caractère est un chiffre.

- `contientSeulementDesNombres` : la méthode qui vérifie si une chaîne de caractères contient uniquement des chiffres.

##### VerificateurDePermis
#
- `numeroDePermisEstValide` : la méthode qui valide un numéro de permis. Elle vérifie si le numéro de permis est dans le format correct.

- `validerNumeroPermis` : la méthode qui valide la longueur d'un numéro de permis.

- `estUneLettreDePermisValide` : la méthode qui valide la première lettre d'un numéro de permis.

- `estUnNombreDePermisValide`: la méthode qui valide les chiffres d'un numéro de permis.

##### TESTS
#
Les tests ont été réalisés à l'aide de la bibliothèque JUnit 5. Les tests sont divisés en plusieurs classes :

##### ActiviteTest
#
- `getDate` : la méthode qui teste la récupération de la date d'une activité.

- `getDescription` : la méthode qui teste la récupération de la description d'une activité.

- `getHeures` : la méthode qui teste la récupération des heures d'une activité.

- `getCategorie` : la méthode qui teste la récupération de la catégorie d'une activité.


##### FormationContinueTest
#
- `testMainAvecZeroArgument` : la méthode qui teste le lancement de la classe FormationContinue avec zero argument.
- `testMainAvecOneArgument` : la méthode qui teste le lancement de la classe FormationContinue avec un argument.
- `testMainAvecUnArgumentNull` : la méthode qui teste le lancement de la classe FormationContinue avec un argument null.
- `testMainAvecUnArgumentVide` : la méthode qui teste le lancement de la classe FormationContinue avec un argument vide.
- `testMainAvecDeuxArgumentsValides` : la méthode qui teste le lancement de la classe FormationContinue avec deux arguments valides.

##### FormulaireEntrantTest
#
- `getCycle` : la méthode qui teste la récupération du cycle d'un formulaire entrant.

- `getNumeroDePermis` : la méthode qui teste la récupération du numéro de permis d'un formulaire entrant.

- `getNombreDactivites` : la méthode qui teste la récupération du nombre d'activités d'un formulaire entrant.

- `getheuresTransferees` : la méthode qui teste la récupération des heures transférées d'un formulaire entrant.

- `getActivite` : la méthode qui teste la récupération d'une activité d'un formulaire entrant.

- `getAllActivite` : la méthode qui teste la récupération de toutes les activités d'un formulaire entrant.

##### FormulaireSortantTest
#
- `testFormulaireSortantInitComplet` : la méthode qui teste l'initialisation d'un formulaire sortant complet.

- `testFichierEntreeInvalide` : la méthode qui teste l'initialisation d'un formulaire sortant avec un fichier d'entrée invalide.

- `testFichierSortieInvalide` : la méthode qui teste l'initialisation d'un formulaire sortant avec un fichier de sortie invalide.

- `testFichierEntreeEtSortieInvalides` : la méthode qui teste l'initialisation d'un formulaire sortant avec des fichiers d'entrée et de sortie invalides.


##### ParseurJSONTest
#
- `initializeJSON` : la méthode qui teste l'initialisation des fichiers JSON.

- `getFichierEntree` : la méthode qui teste la récupération du fichier JSON d'entrée.

- `getAttributEntree` : la méthode qui teste la récupération d'un attribut du fichier JSON d'entrée.

- `sauvegarderFicherResultat` : la méthode qui teste l'écriture des résultats de la validation dans un fichier JSON de sortie.

- `insererErreur` : la méthode qui teste l'insertion d'une erreur dans le fichier JSON de sortie.

- `dossierEstComplet` : la méthode qui teste la mise à jour du statut de complétude du dossier.

- `afficherResultats` : la méthode qui teste l'affichage des résultats de la validation.


##### UtilitaireTest
#
- `comparerStringEtTableau_STRING` : la méthode qui teste la comparaison d'une chaîne de caractères avec un tableau de chaînes de caractères.

- `comparerStringEtTableau_StringNonExitent` : la méthode qui teste la comparaison d'une chaîne de caractères avec un tableau de chaînes de caractères non existant.

- `comparerStringEtTableau_TableauVide` : la méthode qui teste la comparaison d'une chaîne de caractères avec un tableau de chaînes de caractères vide.

- `comparerCharEtTableau_Char` : la méthode qui teste la comparaison d'un caractère avec un tableau de caractères.

- `comparerCharEtTableau_CharNonExistent` : la méthode qui teste la comparaison d'un caractère avec un tableau de caractères non existant.

- `comparerCharEtTableau_TableauVide` : la méthode qui teste la comparaison d'un caractère avec un tableau de caractères vide.

- `charEstUnNombre_Chiffre` : la méthode qui teste si un caractère est un chiffre.

- `charEstUnNombre_PasChiffre` : la méthode qui teste si un caractère n'est pas un chiffre.

- `contientSeulementDesNombres_ChaineChiffre` : la méthode qui teste si une chaîne de caractères contient uniquement des chiffres.

- `contientSeulementDesNombres_ChaineChiffreChar` : la méthode qui teste si une chaîne de caractères contient des chiffres et des caractères.

- `contientSeulementDesNombres_ChaineVide` : la méthode qui teste si une chaîne de caractères vide contient uniquement des chiffres.


##### VerificateurDeFormulaireTest
#
- `testMainAvecZeroArgument` : la méthode qui teste le lancement de la classe VerificateurDeFormulaire avec zero argument.

- `testMainAvecOneArgument` : la méthode qui teste le lancement de la classe VerificateurDeFormulaire avec un argument.

- `testMainAvecUnArgumentNull` : la méthode qui teste le lancement de la classe VerificateurDeFormulaire avec un argument null.

- `testMainAvecUnArgumentVide` : la méthode qui teste le lancement de la classe VerificateurDeFormulaire avec un argument vide.

- `testMainAvecDeuxArgumentsValides` : la méthode qui teste le lancement de la classe VerificateurDeFormulaire avec deux arguments valides.

##### VerificateurDePermisTest
#
- `validerNumeroPermis` : la méthode qui teste la validation d'un numéro de permis.

- `estUneLettreDePermisValide` : la méthode qui teste la validation de la première lettre d'un numéro de permis.

- `estUnNombreDePermisValide` : la méthode qui teste la validation des chiffres d'un numéro de permis.

- `numeroDePermisEstValide` : la méthode qui teste la validation d'un numéro de permis.



Maintenant  il faudra compiler et exécutez la classe FormationContinue en passant les chemins des fichiers JSON d'entrée et de sortie en arguments.


##### Étape 5 : Vérification des résultats

- Vérifiez les résultats de la validation dans le fichier JSON de sortie.
- Les résultats doivent contenir les erreurs et les informations de validation.

#

### 6. Résultat attendu

Après avoir implémenté les classes, les méthodes, les tests, le fichier json des entrées et sorties, nous aurons un projet qui valide un formulaire de formation. Le projet doit lire le fichier JSON d’ entrée, valider les données et écrire le résultat dans un fichier JSON de sortie en excellent état. 
#
##### Étapes pour mettre à jour le projet sur GitLab
Au fil du projet on mettait à jour le projet à travers des commandes, voici les commandes utiliser :
- `git init` : initialisez le dépôt Git dans votre répertoire de projet.

- `git status` : vérifiez l'état de vos fichiers et répertoires

- `git add .` : ajoutez tous les fichiers et répertoires à l'index Git.

- `git commit -m "Message de commit"` : committez vos modifications avec un message de commit.

- `git push` : mettez à jour votre dépôt GitLab avec les modifications.




