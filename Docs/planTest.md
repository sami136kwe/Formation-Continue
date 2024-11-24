# 1. Exigences Fonctionnalités à tester

| Identifiants des fonctionnalités | Description des fonctionnalités |
|----------------------------------|--------------------------------|
| EF-001                           | Validation du cycle et des dates des activités (cycle "2023-2025" uniquement, dates conformes au format ISO 8601). |
| EF-002                           | Validation du numéro de permis selon le format : une lettre (A, T, M, K) suivie de 4 chiffres. |
| EF-003                           | Validation des catégories d'activités reconnues. Les catégories non reconnues sont ignorées avec un message d'erreur. |
| EF-004                           | Validation des heures transférées du cycle précédent (maximum 7 heures, pas de valeurs négatives). |
| EF-005                           | Calcul du total des heures de formation pour le cycle. Minimum requis : 40 heures. |
| EF-006                           | Validation des heures pour les catégories principales (cours, atelier, séminaire, etc.) : minimum de 17 heures requis. |
| EF-007                           | Validation des plafonds d'heures pour certaines catégories : présentation (23 heures), groupe de discussion (17 heures), etc. |

---

# 2. Suites et cas de tests

| Identifiants des fonctionnalités | Identifiants des suites de tests | Description des suites de tests                   | Nombre de cas de tests |
|----------------------------------|----------------------------------|--------------------------------------------------|------------------------|
| EF-001                           | ST-001                           | Validation des cycles et des dates des activités. | 3                      |
| EF-002                           | ST-002                           | Validation des numéros de permis.                 | 3                      |
| EF-003                           | ST-003                           | Validation des catégories d'activités.            | 2                      |
| EF-004                           | ST-004                           | Validation des heures transférées du cycle précédent. | 3                      |
| EF-005                           | ST-005                           | Calcul des heures totales pour le cycle.         | 2                      |
| EF-006                           | ST-006                           | Validation des heures minimales pour les catégories principales. | 2                      |
| EF-007                           | ST-007                           | Validation des plafonds pour les catégories spécifiques. | 4                      |

---

# 3. Cas de tests

| Identifiant des suites de tests | Identifiant des cas de tests | Description des cas de test | Préconditions | Sortie attendue | Priorité |
|----------------------------------|------------------------------|-----------------------------|---------------|-----------------|----------|
| ST-001                           | CT-001                       | Vérification d'un cycle valide et d'une date valide. | Cycle "2023-2025" et dates conformes. | Aucun message d'erreur. | Haute |
|                                  | CT-002                       | Cycle invalide. | Cycle non supporté (exemple : "2021-2023"). | Message : "Cycle invalide". | Haute |
|                                  | CT-003                       | Activité avec date hors intervalle. | Date non conforme au cycle (exemple : avant le 1er avril 2023). | Activité ignorée, message produit. | Moyenne |
| ST-002                           | CT-004                       | Numéro de permis valide. | Numéro de permis conforme (exemple : A1234). | Aucun message d'erreur. | Haute |
|                                  | CT-005                       | Numéro de permis invalide. | Format de permis incorrect (exemple : B5678). | Message : "Numéro de permis invalide". | Haute |
|                                  | CT-006                       | Numéro de permis invalide (lettre incorrecte). | Numéro de permis (exemple : C1234). | Message : "Numéro de permis invalide". | Haute |
| ST-003                           | CT-007                       | Activité avec une catégorie valide. | Catégorie reconnue (exemple : cours). | Activité incluse dans les calculs. | Moyenne |
|                                  | CT-008                       | Activité avec une catégorie non reconnue. | Catégorie absente (exemple : voyage). | Activité ignorée, message produit. | Moyenne |
| ST-004                           | CT-009                       | Heures transférées correctes. | Heures transférées <= 7 (exemple : 5 heures). | Heures acceptées pour les calculs. | Moyenne |
|                                  | CT-010                       | Heures transférées supérieures à 7. | Valeur non conforme (exemple : 10 heures). | Message produit, seules 7 heures comptabilisées. | Moyenne |
|                                  | CT-011                       | Heures transférées négatives. | Heures non conformes (exemple : -3 heures). | Message produit, | heures non acceptées. | Haute | ```markdown
| ST-005                           | CT-012                       | Total des heures de formation valide. | Heures totales >= 40. | Aucun message d'erreur. | Haute |
|                                  | CT-013                       | Total des heures de formation invalide. | Heures totales < 40. | Message : "Minimum de 40 heures requis". | Haute |
| ST-006                           | CT-014                       | Heures minimales pour les catégories principales respectées. | Heures pour chaque catégorie >= 17. | Aucun message d'erreur. | Haute |
|                                  | CT-015                       | Heures minimales pour les catégories principales non respectées. | Heures pour une catégorie < 17. | Message : "Minimum de 17 heures requis pour cette catégorie". | Haute |
| ST-007                           | CT-016                       | Plafond d'heures pour présentation respecté. | Heures de présentation <= 23. | Aucun message d'erreur. | Haute |
|                                  | CT-017                       | Plafond d'heures pour présentation dépassé. | Heures de présentation > 23. | Message : "Plafond d'heures dépassé pour la présentation". | Haute |
|                                  | CT-018                       | Plafond d'heures pour groupe de discussion respecté. | Heures de groupe de discussion <= 17. | Aucun message d'erreur. | Haute |
|                                  | CT-019                       | Plafond d'heures pour groupe de discussion dépassé. | Heures de groupe de discussion > 17. | Message : "Plafond d'heures dépassé pour le groupe de discussion". | Haute |




# DDC1

## 1. Exigences Fonctionnelles

| Identifiants des fonctionnalités | Description des fonctionnalités |
|----------------------------------|--------------------------------|
| EF-001                           | Validation des règles de formation continue pour plusieurs ordres professionnels (architectes, géologues, psychologues). |
| EF-002                           | Validation du champ "ordre" dans le fichier d'entrée avec les valeurs possibles : architectes, géologues, psychologues. |
| EF-003                           | Validation des cycles de formation continue pour les architectes : "2020-2022", "2018-2020", et "2023-2025". |
| EF-004                           | Validation des heures maximales par activité dans une journée (ne doit pas dépasser 10 heures). |
| EF-005                           | Validation des heures minimales par cycle pour les architectes (42 heures). |
| EF-006                           | Validation des heures minimales par cycle pour les géologues (55 heures) et les psychologues (90 heures). |
| EF-007                           | Validation des heures minimales par catégorie pour les géologues et psychologues. |
| EF-008                           | Validation de l'absence de transfert d'heures pour les géologues et psychologues. |
| EF-009                           | Validation des heures d'activités (doivent être des entiers positifs). |
| EF-010                           | Validation du format du numéro de permis (lettre majuscule suivie de 4 chiffres, lettres A, R, S ou Z). |
| EF-011                           | Validation de la description de chaque activité (doit avoir plus de 20 caractères). |
| EF-012                           | Gestion des erreurs de structure de fichier d'entrée (manque de champs, règles non respectées). |
| EF-013                           | Production d'un fichier JSON de sortie en cas d'erreur de validation. |

---

## 2. Suites et Cas de Tests

| Identifiants des fonctionnalités | Identifiants des suites de tests | Description des suites de tests                   | Nombre de cas de tests |
|----------------------------------|----------------------------------|--------------------------------------------------|------------------------|
| EF-001                           | ST-001                           | Validation des règles de formation continue.      | 3                      |
| EF-002                           | ST-002                           | Validation du champ "ordre".                      | 3                      |
| EF-003                           | ST-003                           | Validation des cycles de formation pour architectes. | 3                      |
| EF-004                           | ST-004                           | Validation des heures maximales par activité.     | 2                      |
| EF-005                           | ST-005                           | Validation des heures minimales pour architectes. | 2                      |
| EF-006                           | ST-006                           | Validation des heures minimales pour géologues et psychologues. | 2                      |
| EF-007                           | ST-007                           | Validation des heures minimales par catégorie.    | 4                      |
| EF-008                           | ST-008                           | Validation de l'absence de transfert d'heures.    | 2                      |
| EF-009                           | ST-009                           | Validation des heures d'activités.                | 3                      |
| EF-010                           | ST-010                           | Validation du format du numéro de permis.         | 3                      |
| EF-011                           | ST-011                           | Validation de la description des activités.       | 2                      |
| EF-012                           | ST-012                           | Gestion des erreurs de structure de fichier.      | 3                      |
| EF-013                           | ST-013                           | Production de fichier JSON en cas d'erreur.      | 2                      |

---

## 3. Cas de Tests

| Identifiant des suites de tests | Identifiant des cas de tests | Description des cas de test | Préconditions | Sortie attendue | Priorité |
|----------------------------------|------------------------------|-----------------------------|---------------|-----------------|----------|
| ST-001                           | CT-001                       | Vérification des règles pour architectes. | Données valides pour architectes. | Aucun message d'erreur. | Haute |
|                                  | CT-002                       | Vérification des règles pour géologues. | Données valides pour géologues. | Aucun message d'erreur. | Haute |
|                                  | CT-003                       | Vérification des règles pour psychologues. | Données valides pour psychologues. | Aucun message d'erreur. | Haute |
| ST-002                           | CT-004                       | Champ "ordre" valide. | Champ "ordre" avec valeur valide. | Aucun message d'erreur. | Haute |
|                                  | CT-005                       | Champ "ordre" invalide. | Champ "ordre" avec valeur inval ide. | Message : "Ordre professionnel invalide". | Haute |
|                                  | CT-006                       | Champ "ordre" manquant. | Fichier d'entrée sans champ "ordre". | Message : "Champ 'ordre' manquant". | Haute |
| ST-003                           | CT-007                       | Cycle valide pour architectes. | Cycle "2020-2022" avec dates valides. | Aucun message d'erreur. | Haute |
|                                  | CT-008                       | Cycle invalide pour architectes. | Cycle "2020-2023" avec dates non valides. | Message : "Cycle invalide". | Haute |
|                                  | CT-009                       | Cycle valide pour géologues. | Cycle "2021-2024" avec dates valides. | Aucun message d'erreur. | Haute |
| ST-004                           | CT-010                       | Activité avec heures <= 10. | Activité avec 8 heures. | Aucun message d'erreur. | Haute |
|                                  | CT-011                       | Activité avec heures > 10. | Activité avec 12 heures. | Message : "Heures maximales dépassées, seules 10 heures comptabilisées". | Haute |
| ST-005                           | CT-012                       | Heures minimales pour architectes respectées. | Total d'heures >= 42. | Aucun message d'erreur. | Haute |
|                                  | CT-013                       | Heures minimales pour architectes non respectées. | Total d'heures < 42. | Message : "Minimum de 42 heures requis". | Haute |
| ST-006                           | CT-014                       | Heures minimales pour géologues respectées. | Total d'heures >= 55. | Aucun message d'erreur. | Haute |
|                                  | CT-015                       | Heures minimales pour psychologues respectées. | Total d'heures >= 90. | Aucun message d'erreur. | Haute |
| ST-007                           | CT-016                       | Heures minimales par catégorie pour géologues respectées. | Heures pour "cours" >= 22. | Aucun message d'erreur. | Haute |
|                                  | CT-017                       | Heures minimales par catégorie pour psychologues respectées. | Heures pour "cours" >= 25. | Aucun message d'erreur. | Haute |
| ST-008                           | CT-018                       | Vérification de l'absence de transfert d'heures. | Données valides sans transfert. | Aucun message d'erreur. | Haute |
|                                  | CT-019                       | Vérification de l'existence de transfert d'heures. | Données avec transfert d'heures. | Message : "Transfert d'heures non autorisé". | Haute |
| ST-009                           | CT-020                       | Validation des heures d'activités. | Heures d'activités valides. | Aucun message d'erreur. | Haute |
|                                  | CT-021                       | Validation des heures d'activités négatives. | Heures d'activités < 0. | Message : "Les heures d'activités doivent être des entiers positifs". | Haute |
| ST-010                           | CT-022                       | Validation du format du numéro de permis valide. | Numéro de permis "A1234". | Aucun message d'erreur. | Haute |
|                                  | CT-023                       | Validation du format du numéro de permis invalide. | Numéro de permis "B5678". | Message : "Numéro de permis invalide". | Haute |
| ST-011                           | CT-024                       | Validation de la description d'activité valide. | Description > 20 caractères. | Aucun message d'erreur. | Haute |
|                                  | CT-025                       | Validation de la description d'activité invalide. | Description < 20 caractères. | Message : "La description doit contenir plus de 20 caractères". | Haute |
| ST-012                           | CT-026                       | Gestion des erreurs de structure de fichier. | Fichier d'entrée avec champs manquants. | Message : "Fichier d'entrée invalide, cycle incomplet". | Haute |
|                                  | CT-027                       | Gestion des erreurs de structure de fichier valide. | Fichier d'entrée valide. | Aucun message d'erreur. | Haute |
| ST-013                           | CT-028                       | Production de fichier JSON en cas d'erreur. | Fichier d'entrée invalide. | Fichier JSON produit avec message d'erreur. | Haute |
|                                  | CT-029                       | Production de fichier JSON valide. | Fichier d'entrée valide. | Fichier JSON produit sans message d'erreur. | Haute |



# DDC2

## 1. Exigences Fonctionnelles

| Identifiants des fonctionnalités | Description des fonctionnalités |
|----------------------------------|--------------------------------|
| EF-001                           | Validation de la somme des heures des activités dans une même journée (ne doit pas dépasser 10 heures). |
| EF-002                           | Ajout de nouveaux champs : nom, prénom, sexe. |
| EF-003                           | Validation du champ sexe selon la norme ISO 5218 (valeurs acceptées : 0, 1, 2). |
| EF-004                           | Validation du format du numéro de permis pour chaque ordre professionnel. |
| EF-005                           | Validation du numéro de permis pour les architectes (lettre suivie de 4 chiffres). |
| EF-006                           | Validation du numéro de permis pour les psychologues (5 chiffres, trait d'union, 2 chiffres). |
| EF-007                           | Validation du numéro de permis pour les géologues (2 lettres suivies de 4 chiffres). |
| EF-008                           | Validation du numéro de permis pour les podiatres (5 chiffres). |
| EF-009                           | Accumulation et stockage des statistiques dans un fichier à chaque exécution. |
| EF-010                           | Calcul des statistiques à chaque exécution, incluant le nombre total de déclarations traitées, complètes, incomplètes, etc. |
| EF-011                           | Affichage des statistiques à la console avec l'option "-S". |
| EF-012                           | Réinitialisation des statistiques avec l'option "-SR". |
| EF-013                           | Validation des déclarations pour les podiatres avec des règles similaires à celles des géologues, mais avec des heures minimales différentes. |

---

## 2. Suites et Cas de Tests

| Identifiants des fonctionnalités | Identifiants des suites de tests | Description des suites de tests                   | Nombre de cas de tests |
|----------------------------------|----------------------------------|--------------------------------------------------|------------------------|
| EF-001                           | ST-001                           | Validation des heures des activités.              | 2                      |
| EF-002                           | ST-002                           | Validation des nouveaux champs.                   | 3                      |
| EF-003                           | ST-003                           | Validation du champ sexe.                         | 3                      |
| EF-004                           | ST-004                           | Validation des numéros de permis.                 | 3                      |
| EF-005                           | ST-005                           | Validation des numéros de permis pour architectes. | 2                      |
| EF-006                           | ST-006                           | Validation des numéros de permis pour psychologues. | 2                      |
| EF-007                           | ST-007                           | Validation des numéros de permis pour géologues.  | 2                      |
| EF-008                           | ST-008                           | Validation des numéros de permis pour podiatres.  | 2                      |
| EF-009                           | ST-009                           | Accumulation des statistiques.                     | 2                      |
| EF-010                           | ST-010                           | Calcul et affichage des statistiques.             | 3                      |
| EF-011                           | ST-011                           | Réinitialisation des statistiques.                | 2                      |
| EF-012                           | ST-012                           | Validation des déclarations pour podiatres.      | 2                      |

---

## 3. Cas de Tests

| Identifiant des suites de tests | Identifiant des cas de tests | Description des cas de test                                            | Préconditions                                          | Sortie attendue | Priorité |
|----------------------------|------------------------------|------------------------------------------------------------------------|--------------------------------------------------------|-----------------|----------|
| ST-001                     | CT-001                       | Vérification que la somme des heures <= 10.                            | Activités avec heures cumulées <= 10.                  | Aucun message d'erreur. | Haute |
|                            | CT-002                       | Vérification que la somme des heures > 10.                             | Activités avec heures cumulées > 10.                   | Message : "La somme des heures ne doit pas dépasser 10". | Haute |
| ST-002                     | CT-003                       | Vérification du champ nom valide.                                      | Champ "nom" avec une chaîne de caractères.             | Aucun message d'erreur. | Haute |
|                            | CT-004                       | Vérification du champ prénom valide.                                   | Champ "prénom" avec une chaîne de caractères.          | Aucun message d'erreur. | Haute |
|                            | CT-003                       | Vérification du champ nom invalide.                                    | Champ "nom" avec une chaîne de caractères invalide.    |message d'erreur. | Haute |
|                            | CT-004                       | Vérification du champ prénom invalide.                                 | Champ "prénom" avec une chaîne de caractères invalide. |message d'erreur. | Haute |
|                            | CT-005                       | Vérification du champ sexe valide.                                     | Champ "sexe" avec valeur 0, 1 ou 2.                    | Aucun message d'erreur. | Haute |
|                            | CT-005                       | Vérification du champ sexe invalide.                                   | Champ "sexe" avec valeur 0, 1 ou 2.                    | message d'erreur. | Haute |
| ST-003                     | CT-006                       | Vérification du champ sexe inval                                       |                                                        | Champ "sexe" avec valeur invalide. | Message : "Valeur du sexe invalide". | Haute |
| ST-004                     | CT-007                       | Vérification du format du numéro de permis valide pour architectes.    | Numéro de permis "A1234".                              | Aucun message d'erreur. | Haute |
|                            | CT-008                       | Vérification du format du numéro de permis invalide pour architectes.  | Numéro de permis "B5678".                              | Message : "Numéro de permis invalide". | Haute |
| ST-005                     | CT-009                       | Vérification du format du numéro de permis valide pour psychologues.   | Numéro de permis "83723-34".                           | Aucun message d'erreur. | Haute |
|                            | CT-010                       | Vérification du format du numéro de permis invalide pour psychologues. | Numéro de permis "12345-67".                           | Message : "Numéro de permis invalide". | Haute |
| ST-006                     | CT-011                       | Vérification du format du numéro de permis valide pour géologues.      | Numéro de permis "DS3822".                             | Aucun message d'erreur. | Haute |
|                            | CT-012                       | Vérification du format du numéro de permis invalide pour géologues.    | Numéro de permis "AB1234".                             | Message : "Numéro de permis invalide". | Haute |
| ST-007                     | CT-013                       | Vérification du format du numéro de permis valide pour podiatres.      | Numéro de permis "83453".                              | Aucun message d'erreur. | Haute |
|                            | CT-014                       | Vérification du format du numéro de permis invalide pour podiatres.    | Numéro de permis "12345".                              | Message : "Numéro de permis invalide". | Haute |
| ST-008                     | CT-015                       | Vérification de l'accumulation des statistiques.                       | Exécution du logiciel.                                 | Statistiques mises à jour. | Haute |
| ST-009                     | CT-016                       | Vérification de l'affichage des statistiques à la console.             | Option "-S" spécifiée.                                 | Statistiques affichées. | Haute |
| ST-010                     | CT-017                       | Vérification de la réinitialisation des statistiques.                  | Option "-SR" spécifiée.                                | Message de confirmation affiché. | Haute |
| ST-011                     | CT-018                       | Validation des déclarations pour podiatres.                            | Données valides pour podiatres.                        | Aucun message d'erreur. | Haute |
|                            | CT-019                       | Validation des déclarations pour podiatres avec heures insuffisantes.  | Total d'heures < 60.                                   | Message : "Minimum de 60 heures requis". | Haute | ```markdown
| ST-012                     | CT-020                       | Vérification des heures minimales pour podiatres respectées.           | Total d'heures >= 60.                                  | Aucun message d'erreur. | Haute |
|                            | CT-021                       | Vérification des heures minimales pour podiatres non respectées.       | Total d'heures < 60.                                   | Message : "Minimum de 60 heures requis". | Haute |
| ST-013                     | CT-022                       | Vérification de l'absence de transfert d'heures pour podiatres.        | Données valides sans transfert.                        | Aucun message d'erreur. | Haute |
|                            | CT-023                       | Vérification de l'existence de transfert d'heures pour podiatres.      | Données avec transfert d'heures.                       | Message : "Transfert d'heures non autorisé". | Haute |