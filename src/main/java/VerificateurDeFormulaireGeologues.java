import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
/**
 * Vérifie les formulaires pour les géologues selon les critères spécifiques.
 */
public class VerificateurDeFormulaireGeologues extends VerificateurDeFormulaire {
    private static final String ANNEE_MINIMUM_DU_CYCLE_2021_2024 = "2021";
    private static final String ANNEE_MAXIMUM_DU_CYCLE_2021_2024 = "2024";

    private static final int HEURES_DE_COURS_REQUISE = 22;
    private static final int HEURES_DE_PROJET_RECHERCHE_REQUISE = 3;
    private static final int HEURES_DE_GROUPE_DISCUSSION_REQUISE = 1;
    private static final int HEURES_MINIMUM_POUR_LE_CYCLE = 55;

    protected static final String ERREUR_HEURES_DE_COURS_BASSE = "Un minimum de 22 heures doivent être déclarées pour la catégorie : cours";
    protected static final String ERREUR_HEURES_DE_PROJET_BASSE = "Un minimum de 3 heures doivent être déclarées pour la catégorie : projet de recherche";
    protected static final String ERREUR_HEURES_DE_GROUPE_BASSE = "Un minimum d'une heure doit être déclarée pour la catégorie : groupe de discussion";
    protected static final String ERREUR_HEURES_TOTAL_BASSE = "Un minimum de 55 heures doivent être déclarées pour le cycle";
    protected static final String ERREUR_DATE_HORS_CYCLE = "Les activités doivent être effectuées entre le 1er juin 2021 et le 1er juin 2024.";

    ExitManager exitManager;
    public VerificateurDeFormulaireGeologues() {
        this.exitManager = new ExitManager();
    }

    @Override
    protected boolean validerLeCycle() throws IOException {
        if (!cycleEstValide()){
            formulaireSortant.ajouterErreur("Le cycle " + formulaireEntrant.getCycle() + " n'est pas valide. Seul le" +
                    " cycle '2021-2024' est supporté.");
            finValidation(cheminDuFichierSortant);
            exitManager.terminate(0);
        }
        return cycleEstValide();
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
    }
    protected boolean estUneDateValide(Activite activite) {
        return ((LocalDate.parse(activite.getDate()).isAfter(DATE_MINIMUM_ACCEPTE)|| LocalDate.parse(activite.getDate()).isEqual(DATE_MINIMUM_ACCEPTE)) &&
                (LocalDate.parse(activite.getDate()).isBefore(DATE_MAXIMUM_ACCEPTE)||LocalDate.parse(activite.getDate()).isEqual(DATE_MAXIMUM_ACCEPTE)));
    }


    protected int CalculerHeuresAvecMinimum(ArrayList<Activite> listeDesActivites) {
        int heuresMinimumCumulees = calculerHeuresCours(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresProjetDeRecherche(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresGroupeDeDiscussion(listeDesActivites);

        heuresMinimumCumulees += calculerHeuresRedactionProfessionnelle(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresSeminaire(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresAtelier(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresColloque(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresLectureDirige(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresConference(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresPresentation(listeDesActivites);

        return heuresMinimumCumulees;
    }

    public int calculerHeuresCours(ArrayList<Activite> listeDesActivites){
        int heuresCours = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("cours") ){
                heuresCours = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresCours + activite.getHeures();
            }
        }
        if(heuresCours < HEURES_DE_COURS_REQUISE){
            formulaireSortant.ajouterErreur("Il manque " + (HEURES_DE_COURS_REQUISE - heuresCours) +
                    " heure(s) de cours pour compléter le cycle.");
        }
        return heuresCours;
    }

    public int calculerHeuresProjetDeRecherche(ArrayList<Activite> listeDesActivites){
        int heuresProjetRecherche = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("projet de recherche") ){
                heuresProjetRecherche = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresProjetRecherche + activite.getHeures();
            }
        }
        if(heuresProjetRecherche < HEURES_DE_PROJET_RECHERCHE_REQUISE){
            formulaireSortant.ajouterErreur("Il manque " + (HEURES_DE_PROJET_RECHERCHE_REQUISE - heuresProjetRecherche) +
                    " heure(s) de projet de recherche pour compléter le cycle.");
        }
        return heuresProjetRecherche;

    }
    public int calculerHeuresGroupeDeDiscussion(ArrayList<Activite> listeDesActivites){
        int heuresGroupeDeDiscussion = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("groupe de discussion") ){
                heuresGroupeDeDiscussion = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresGroupeDeDiscussion + activite.getHeures();
            }
        }
        if(heuresGroupeDeDiscussion < HEURES_DE_GROUPE_DISCUSSION_REQUISE ){
            formulaireSortant.ajouterErreur("Il manque " + (HEURES_DE_GROUPE_DISCUSSION_REQUISE - heuresGroupeDeDiscussion) +
                    " heure(s) de groupe de discussion pour compléter le cycle.");
        }
        return heuresGroupeDeDiscussion;
    }

    @Override
    public void verificationDesHeures(ArrayList<Activite> listeDesActivites){
        heuresCumulees += CalculerHeuresAvecMinimum(listeDesActivites);
        verifierHeuresMinimumGeologues (heuresCumulees);
    }

    public void verifierHeuresMinimumGeologues (int heuresCumulees){
        if (heuresCumulees < HEURES_MINIMUM_POUR_LE_CYCLE) {
            formulaireSortant.ajouterErreur("Il manque " + (HEURES_MINIMUM_POUR_LE_CYCLE - heuresCumulees) +
                    " heures de formation continue pour compléter le cycle.");
        }
    }
    public static void validerNumeroPermisGeologues(VerificateurDeFormulaire verificateur) throws IOException {
        String numeroPermis = verificateur.formulaireEntrant.getNumeroDePermis();
        String nom = verificateur.formulaireEntrant.getNom();
        String prenom = verificateur.formulaireEntrant.getPrenom();

        if (numeroPermis.length() != 6 || !numeroPermis.matches("[A-Z]{2}\\d{4}")){
            verificateur.formulaireSortant.ajouterErreur("Numéro de permis géologues " + numeroPermis + " est invalide. " +
                    "Le format attendu est : la première lettre du nom suivi de la première lettre du prénom en majuscules, " +
                    "suivies de 4 chiffres.");
            verificateur.formulaireSortant.ecrireLesResultatAuFichier(verificateur.cheminDuFichierSortant);
            GestionaireDeStatistiques.ajustementDesStatistiquesDeclarationInvalide(verificateur);
            verificateur.exitManager.terminate(0);
        }
        else if (numeroPermis.charAt(0) != nom.charAt(0) || numeroPermis.charAt(1) != prenom.charAt(0)) {
            verificateur.formulaireSortant.ajouterErreur("Les lettres du numéro de permis géologues invalide," +
                    " ne correspondent pas aux initiales.");
            verificateur.formulaireSortant.ecrireLesResultatAuFichier(verificateur.cheminDuFichierSortant);
            GestionaireDeStatistiques.ajustementDesStatistiquesDeclarationInvalide(verificateur);
            verificateur.exitManager.terminate(0);
        }
    }
}
