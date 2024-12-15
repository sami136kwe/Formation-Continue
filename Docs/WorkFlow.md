### Workflow Git pour le Projet

Ce document décrit le workflow Git à utiliser pour le projet. Nous avons adopté une approche de Feature Branch pour structurer le développement et faciliter la collaboration.

---

### **1. Structure des Branches**
Le projet utilise une branche principale et plusieurs branches de fonctionnalités pour organiser le travail.

- **`main`** : Branche de production contenant la version stable du projet.

#### **Branches de fonctionnalités mises à jour :**
1. **`Ajouts-nouvelle-conditions`** : Ajout et validation des nouvelles règles exigées par le client.
2. **`CI/CD`** : Mise en place et gestion du pipeline d'intégration et déploiement continu.
3. **`statistique`** : Gestion des statistiques globales et des options comme `-S` et `-SR`.
4. **`BugFixFinal`** : Résolution finale des bogues identifiés.
5. **`Ajouts Tests`** : Ajout de nouveaux tests unitaires et de couverture.
6. **`CompiledbugFix`** : Correction des problèmes liés à la compilation.
7. **`AjoutsFonctionnalite20caracteres`** : Ajout de la fonctionnalité de vérification des descriptions d'activités d'au moins 20 caractères.
8. **`TestsBug`** : Création de tests spécifiques pour reproduire et résoudre des bogues.
9. **`AjoutsTests`** : Inclusion et amélioration des tests supplémentaires.

---

### **2. Workflow de Développement**

#### **Étapes mises à jour pour intégrer les nouvelles fonctionnalités :**

1. **Créer une branche de fonctionnalité :**
   Utilisez le format suivant pour nommer vos branches :
   ```bash
   git checkout main
   git checkout -b feature/nom-de-la-fonctionnalite
   ```

   Exemple :
   ```bash
   git checkout -b feature/statistiques
   ```

2. **Développer les fonctionnalités :**
   Travaillez sur la branche dédiée et faites des commits réguliers en utilisant des messages clairs :
   ```bash
   git add .
   git commit -m "Ajout de la gestion des statistiques avec la commande -S"
   ```

3. **Créer une Merge Request :**
   Une fois terminé, créez une MR pour une relecture par vos collègues.

4. **Fusionner et supprimer la branche :**
   Fusionnez la branche dans `main` une fois approuvée et supprimez-la :
   ```bash
   git checkout main
   git merge feature/nom-de-la-fonctionnalite
   git branch -d feature/nom-de-la-fonctionnalite
   git push origin main
   ```

---

### **3. Nouvelles Règles de Collaboration**

- Ajoutez des tests unitaires pour chaque nouvelle fonctionnalité avant de fusionner.
- Documentez les messages d’erreur et validez qu’ils répondent aux exigences du client.
- Assurez-vous que toutes les branches passent les pipelines CI/CD avant de fusionner dans `main`.
- Suivez une granularité des commits (commits atomiques et descriptifs).

---


