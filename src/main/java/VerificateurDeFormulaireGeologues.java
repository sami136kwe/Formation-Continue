import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.LocalDate;

public class VerificateurDeFormulaireGeologues extends VerificateurDeFormulaire {
    private static final String ANNEE_MINIMUM_DU_CYCLE_2021_2024 = "2021";
    private static final String ANNEE_MAXIMUM_DU_CYCLE_2021_2024 = "2024";

    private static final int HEURES_DE_COURS_REQUISE = 22;
    private static final int HEURES_DE_PROJET_RECHERCHE_REQUISE = 3;
    private static final int HEURES_DE_GROUPE_DISCUSSION_REQUISE = 1;
    private static final int HEURES_MINIMUM_TOTAL = 55;

    protected static final String ERREUR_HEURES_DE_COURS_BASSE = "Un minimum de 22 heures doivent être déclarées pour la catégorie : cours";
    protected static final String ERREUR_HEURES_DE_PROJET_BASSE = "Un minimum de 3 heures doivent être déclarées pour la catégorie : projet de recherche";
    protected static final String ERREUR_HEURES_DE_GROUPE_BASSE = "Un minimum d'une heure doit être déclarée pour la catégorie : groupe de discussion";
    protected static final String ERREUR_HEURES_TOTAL_BASSE = "Un minimum de 55 heures doivent être déclarées pour le cycle";
    protected static final String ERREUR_DATE_HORS_CYCLE = "Les activités doivent être effectuées entre le 1er juin 2021 et le 1er juin 2024.";

    private int heuresDeCours;
    private int heuresDeProjetRecherche;
    private int heuresDeGroupeDiscussion;



    @Override
    protected boolean validerLeCycle(){
        String cycle = formulaireEntrant.getCycle();
        if (!cycleEstValide()) {
            formulaireSortant.ajouterErreur("Le cycle " + cycle + " n'est pas valide. Seul le cycle '2021-2024' est supporté.");
            return false;
        }
        return true;
    }

    protected boolean cycleEstValide() {
        return (ANNEE_MINIMUM_DU_CYCLE_2021_2024.equals(formulaireEntrant.getCycle().split("-")[0]) &&
                ANNEE_MAXIMUM_DU_CYCLE_2021_2024.equals(formulaireEntrant.getCycle().split("-")[1]));
    }

    @Override
    public void initialisationDuVerificateur(String entree) throws IOException, ParseException {
        super.initialisationDuVerificateur(entree);

        ANNEE_MINUMUM_DU_CYCLE = "2021";
        ANNEE_MAXIMUM_DU_CYCLE = "2024";
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2021, 6, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2024, 6, 1);
        heuresMinimumPourLeCycle = HEURES_MINIMUM_TOTAL;
    }
    protected boolean estUneDateValide(Activite activite) {
        return (LocalDate.parse(activite.getDate()).isAfter(DATE_MINIMUM_ACCEPTE) &&
                LocalDate.parse(activite.getDate()).isBefore(DATE_MAXIMUM_ACCEPTE));
    }
    public int comptabiliserHeuresTotalesDeCours(Activite activite){
        int heuresComptabilisees = 0;
        if (activite.getCategorie().equalsIgnoreCase("cours")) {
            heuresComptabilisees += activite.getHeures();
        }
        return heuresComptabilisees;
    }

    public int comptabiliserHeuresTotalesDeProjetRecherche(Activite activite){
        int heuresComptabilisees = 0;
        if (activite.getCategorie().equalsIgnoreCase("projet de recherche")) {
            heuresComptabilisees += activite.getHeures();
        }
        return heuresComptabilisees;
    }

    public int comptabiliserHeuresTotalesDeGroupeDiscussion(Activite activite){
        int heuresComptabilisees = 0;
        if (activite.getCategorie().equalsIgnoreCase("groupe de discussion")) {
            heuresComptabilisees += activite.getHeures();
        }
        return heuresComptabilisees;
    }

    @Override
    public void verificationDesHeuresActivitesPrincipales(){
        heuresDeCours = 0;
        heuresDeProjetRecherche = 0;
        heuresDeGroupeDiscussion = 0;

        for (int i = 0; i < formulaireEntrant.getNombreDactivites(); i++) {
            Activite activite = formulaireEntrant.getActivite(i);
            if (!estUneDateValide(activite)) {
                String messageErreur ="L'activité '" + activite.getDescription() + "' est en dehors de la période valide : " + ERREUR_DATE_HORS_CYCLE;
                formulaireSortant.ajouterErreur(messageErreur);
            }

            heuresCumulees += activite.getHeures(); // Comptabiliser toutes les heures d'activités
            heuresDeCours += comptabiliserHeuresTotalesDeCours(activite);
            heuresDeProjetRecherche += comptabiliserHeuresTotalesDeProjetRecherche(activite);
            heuresDeGroupeDiscussion += comptabiliserHeuresTotalesDeGroupeDiscussion(activite);
        }


        // Vérification des heures minimales
        if (heuresDeCours < HEURES_DE_COURS_REQUISE) {
            formulaireSortant.ajouterErreur(ERREUR_HEURES_DE_COURS_BASSE);
        }
        if (heuresDeProjetRecherche < HEURES_DE_PROJET_RECHERCHE_REQUISE) {
            formulaireSortant.ajouterErreur(ERREUR_HEURES_DE_PROJET_BASSE);
        }
        if (heuresDeGroupeDiscussion < HEURES_DE_GROUPE_DISCUSSION_REQUISE) {
            formulaireSortant.ajouterErreur(ERREUR_HEURES_DE_GROUPE_BASSE);
        }
        if (heuresCumulees < HEURES_MINIMUM_TOTAL) {
            formulaireSortant.ajouterErreur(ERREUR_HEURES_TOTAL_BASSE);
        }
    }

}