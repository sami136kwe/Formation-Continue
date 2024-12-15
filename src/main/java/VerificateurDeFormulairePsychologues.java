import org.json.simple.parser.ParseException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
/**
 * Vérifie les formulaires pour les psychologues selon les critères spécifiques.
 */
public class VerificateurDeFormulairePsychologues extends VerificateurDeFormulaire {
    private static final int HEURES_DE_COURS_REQUISE = 25;
    private static final int HEURES_MINIMUM_POUR_LE_CYCLE = 90;
    private static final int HEURES_DE_COCONFERENCE_MAXIMUM = 15;
    protected static final String    ERREUR_HEURES_DE_COURS_BASSE =  "Un minimum de 25 heures doivent être " +
            "déclarées pour la catégorie : cours";

    ExitManager exitManager;
    public VerificateurDeFormulairePsychologues() {
        this.exitManager = new ExitManager();
    }

    @Override
    public void initialisationDuVerificateur(String entree) throws IOException, ParseException {
        super.initialisationDuVerificateur(entree);
        ANNEE_MINUMUM_DU_CYCLE   = "2020";
        ANNEE_MAXIMUM_DU_CYCLE   = "2025";
        DATE_MINIMUM_ACCEPTE     = LocalDate.of(2020,01,01);
        DATE_MAXIMUM_ACCEPTE     = LocalDate.of(2025,01,01);

    }

    protected boolean validerLeCycle() throws IOException {
        String cycle = formulaireEntrant.getCycle();
        if (!cycleEstValide()) {
            formulaireSortant.ajouterErreur("Le cycle " + cycle + " n'est pas valide. Seul le cycle " +
                    "2020-2025 est accepté.");
            formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
            exitManager.terminate(0);
        }
        return true;
    }
    protected boolean cycleEstValide() {
        return (ANNEE_MINUMUM_DU_CYCLE.equals(formulaireEntrant.getCycle().split("-")[0]) &&
                ANNEE_MAXIMUM_DU_CYCLE.equals(formulaireEntrant.getCycle().split("-")[1]));
    }

    @Override
    public int calculerHeuresCours(ArrayList<Activite> listeDesActivites){
        if(super.calculerHeuresCours(listeDesActivites) < HEURES_DE_COURS_REQUISE){
            formulaireSortant.ajouterErreur("Il manque " +
                    (HEURES_DE_COURS_REQUISE - super.calculerHeuresCours(listeDesActivites)) +
                    " heures de cours pour compléter le cycle.");
        }
        return super.calculerHeuresCours(listeDesActivites);
    }

    @Override
    public int calculerHeuresConference(ArrayList<Activite> listeDesActivites){
        return Math.min(super.calculerHeuresConference(listeDesActivites), HEURES_DE_COCONFERENCE_MAXIMUM);
    }

    protected int CalculerHeuresAucuneLimites(ArrayList<Activite> listeDesActivites) {
        int heuresMinimumCumulees = calculerHeuresAtelier(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresSeminaire(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresColloque(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresLectureDirige(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresPresentation(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresGroupeDeDiscussion(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresProjetDeRecherche(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresRedactionProfessionnelle(listeDesActivites);
        return heuresMinimumCumulees;
    }

    @Override
    public void verificationDesHeures(ArrayList<Activite> listeDesActivites) throws IOException {
        heuresCumulees += calculerHeuresCours(listeDesActivites);
        heuresCumulees += calculerHeuresConference(listeDesActivites);
        heuresCumulees += CalculerHeuresAucuneLimites(listeDesActivites);
        verifierHeuresMinimumPsychologues (heuresCumulees);
    }

    public void verifierHeuresMinimumPsychologues (int heuresCumulees){
        if (heuresCumulees < HEURES_MINIMUM_POUR_LE_CYCLE) {
            formulaireSortant.ajouterErreur("Il manque " + (HEURES_MINIMUM_POUR_LE_CYCLE - heuresCumulees) +
                    " heures de formation continue pour compléter le cycle.");
        }
    }
    public static void validerPermisPsychologues(VerificateurDeFormulaire verif) throws IOException {
        String numeroPermis = verif.formulaireEntrant.getNumeroDePermis();
        boolean estValide = numeroPermis.matches("\\d{5}-\\d{2}");
        if (!estValide){
            verif.formulaireSortant.ajouterErreur("Le numéro de permis psychologues " + numeroPermis + " est invalide. " +
                    "Le format attendu est : 5 chiffres, un tiret, et 2 chiffres");
            verif.formulaireSortant.ecrireLesResultatAuFichier(verif.cheminDuFichierSortant);
            GestionaireDeStatistiques.ajustementDesStatistiquesDeclarationInvalide(verif);
            verif.exitManager.terminate(0);
        }
    }
}
