import java.time.LocalDate;

public class ValidationGeologue {

    // Dates limites pour le cycle de formation des géologues
    private static final LocalDate DATE_MINIMUM_CYCLE = LocalDate.of(2021, 6, 1);
    private static final LocalDate DATE_MAXIMUM_CYCLE = LocalDate.of(2024, 6, 1);

    // Heures minimales requises pour les activités des géologues
    private static final int HEURES_MINIMUM_CYCLE = 55;
    private static final int HEURES_MINIMUM_COURS = 22;
    private static final int HEURES_MINIMUM_PROJET_RECHERCHE = 3;
    private static final int HEURES_MINIMUM_GROUPE_DISCUSSION = 1;

    // Méthode pour valider le cycle de formation des géologues
    public static boolean validerCycle(String cycleAVerifier, FormulaireSortant sortie) {
        boolean estValide = cycleAVerifier.equals("2021-2024");
        if (!estValide) {
            sortie.ajouterErreur("Le cycle " + cycleAVerifier + " n'est pas valide pour les géologues. Seul le cycle '2021-2024' est supporté.");
        }
        return estValide;
    }

    public static void validerHeuresTotales(Activite[] toutesLesActivites, FormulaireSortant sortie) {
        int heuresCumulees = calculerHeuresCumulees(toutesLesActivites);
        int heuresCours = calculerHeuresParCategorie(toutesLesActivites, "cours");
        int heuresProjetRecherche = calculerHeuresParCategorie(toutesLesActivites, "projet de recherche");
        int heuresGroupeDiscussion = calculerHeuresParCategorie(toutesLesActivites, "groupe de discussion");

        verifierHeuresMinimales(heuresCumulees, heuresCours, heuresProjetRecherche, heuresGroupeDiscussion, sortie);
    }

    private static int calculerHeuresCumulees(Activite[] toutesLesActivites) {
        int heuresCumulees = 0;
        for (Activite activite : toutesLesActivites) {
            if (estDansCycle(activite)) {
                heuresCumulees += activite.getHeures();
            }
        }
        return heuresCumulees;
    }

    private static int calculerHeuresParCategorie(Activite[] toutesLesActivites, String categorie) {
        int heures = 0;
        for (Activite activite : toutesLesActivites) {
            if (estDansCycle(activite) && activite.getCategorie().equalsIgnoreCase(categorie)) {
                heures += activite.getHeures();
            }
        }
        return heures;
    }



    // Vérifie si l'activité est dans le cycle de formation des géologues
    private static boolean estDansCycle(Activite activite) {
        LocalDate dateActivite = LocalDate.parse(activite.getDate());
        return !dateActivite.isBefore(DATE_MINIMUM_CYCLE) && !dateActivite.isAfter(DATE_MAXIMUM_CYCLE);
    }

    // Vérifie si les heures minimales sont respectées pour les géologues
    private static void verifierHeuresMinimales(int heuresCumulees, int heuresCours, int heuresProjetRecherche, int heuresGroupeDiscussion, FormulaireSortant sortie) {
        verifierHeuresCycle(heuresCumulees, sortie);
        verifierHeuresCours(heuresCours, sortie);
        verifierHeuresProjetRecherche(heuresProjetRecherche, sortie);
        verifierHeuresGroupeDiscussion(heuresGroupeDiscussion, sortie);
    }

    private static void verifierHeuresCycle(int heuresCumulees, FormulaireSortant sortie) {
        if (heuresCumulees < HEURES_MINIMUM_CYCLE) {
            sortie.ajouterErreur("Il manque " + (HEURES_MINIMUM_CYCLE - heuresCumulees) + " heures de formation pour compléter le cycle des géologues.");
        }
    }

    private static void verifierHeuresCours(int heuresCours, FormulaireSortant sortie) {
        if (heuresCours < HEURES_MINIMUM_COURS) {
            sortie.ajouterErreur("Il manque " + (HEURES_MINIMUM_COURS - heuresCours) + " heures dans la catégorie 'cours' pour les géologues.");
        }
    }

    private static void verifierHeuresProjetRecherche(int heuresProjetRecherche, FormulaireSortant sortie) {
        if (heuresProjetRecherche < HEURES_MINIMUM_PROJET_RECHERCHE) {
            sortie.ajouterErreur("Il manque " + (HEURES_MINIMUM_PROJET_RECHERCHE - heuresProjetRecherche) + " heures dans la catégorie 'projet de recherche' pour les géologues.");
        }
    }

    private static void verifierHeuresGroupeDiscussion(int heuresGroupeDiscussion, FormulaireSortant sortie) {
        if (heuresGroupeDiscussion < HEURES_MINIMUM_GROUPE_DISCUSSION) {
            sortie.ajouterErreur("Il manque " + (HEURES_MINIMUM_GROUPE_DISCUSSION - heuresGroupeDiscussion) + " heure dans la catégorie 'groupe de discussion' pour les géologues.");
        }
    }


    /**
     *  ajoute cette ligne pour le verificateur de formulaire:
     *
     *  ValidationGeologue.validerCycleEtHeures(formulaireEntrant.getCycle(), formulaireEntrant.getAllActivite(), formulaireSortant);
     *
     **/


    public static void validerCycleEtHeures(String cycle, Activite[] activites, FormulaireSortant sortie) {
        if (validerCycle(cycle, sortie)) {
            validerHeuresTotales(activites, sortie);
        }
    }
    public static void finValidation(FormulaireSortant sortie, String fichierDeSortie) throws Exception {
        sortie.ecrireLesResultatAuFichier(fichierDeSortie);
    }
}