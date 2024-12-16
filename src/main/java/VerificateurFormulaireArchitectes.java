import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class VerificateurFormulaireArchitectes extends VerificateurDeFormulaire {

    private static final String ANNEE_MINUMUM_DU_CYCLE_2023_2025 = "2023";
    private static final String ANNEE_MAXIMUM_DU_CYCLE_2023_2025 = "2025";

    private static final String ANNEE_MINUMUM_DU_CYCLE_2020_2022 = "2020";
    private static final String ANNEE_MAXIMUM_DU_CYCLE_2020_2022 = "2022";

    private static final String ANNEE_MINUMUM_DU_CYCLE_2018_2020 = "2018";
    private static final String ANNEE_MAXIMUM_DU_CYCLE_2018_2020 = "2020";

    private static final LocalDate DEBUT_CYCLE_2023_2025 = LocalDate.of(2023, 4, 1);
    private static final LocalDate FIN_CYCLE_2023_2025 = LocalDate.of(2025, 4, 1);
    private static final LocalDate DEBUT_CYCLE_2020_2022 = LocalDate.of(2020, 4, 1);
    private static final LocalDate FIN_CYCLE_2020_2022 = LocalDate.of(2022, 4, 1);
    private static final LocalDate DEBUT_CYCLE_2018_2020 = LocalDate.of(2018, 4, 1);
    private static final LocalDate FIN_CYCLE_2018_2020 = LocalDate.of(2020, 7, 1);

    private static final int HEURES_MINIMUM_POUR_LE_CYCLE = 42;
    private static final int HEURES_MINIMUM_ARCHITECTES_POUR_LES_ACTIVITES = 40;
    private static final int HEURES_MAXIMUM_POUR_PRESENTATION = 23;
    private static final int HEURES_MAXIMUM_POUR_GROUPE_DE_DISCUSSION = 17;
    private static final int HEURES_MAXIMUM_POUR_PROJET_DE_RECHERCHE = 23;
    private static final int HEURES_MAXIMUM_REDACTION_PROFESSIONNELLE = 17;

    private static final int HEURES_MINIMUM_POUR_LES_ACTIVITES = 17;

    protected static final String    ERREUR_HEURES_REPORTEES_ELEVEES =  "Le nombre d'heures transférées ne peut pas " +
            "dépasser 7. Seulement 7 heures seront " +
            "comptabilisees pour le calcul";
    protected static final String    ERREUR_HEURES_REPORTEES_NEGATIF =  "Le nombre d'heures transférées ne peut pas " +
            "être négatif.";
    protected static final String  ERREUR_HEURES_MINIMUM_ACTIVITE =  "Un minimum de 17 heures doivent être " +
            "déclarées pour les catégories suivantes : " +
            "cours, atelier, séminaire, colloque, " +
            "conférence, lecture dirigée. Le cycle est " +
            "incomplet";

    ExitManager exitManager;
    public VerificateurFormulaireArchitectes() {
        this.exitManager = new ExitManager();
    }

    private boolean validerCycle2018_2020() throws IOException {
        if(formulaireEntrant.getCycle().split("-")[0].equals(ANNEE_MINUMUM_DU_CYCLE_2018_2020) &&
                formulaireEntrant.getCycle().split("-")[1].equals(ANNEE_MAXIMUM_DU_CYCLE_2018_2020)){
            assignerDatesDebutEtFinDuCycle2018_2020();
        }
        return cycleEstValide();
    }

    private void assignerDatesDebutEtFinDuCycle2018_2020(){
        ANNEE_MINUMUM_DU_CYCLE   = ANNEE_MINUMUM_DU_CYCLE_2018_2020;
        ANNEE_MAXIMUM_DU_CYCLE   = ANNEE_MAXIMUM_DU_CYCLE_2018_2020;
        DATE_MINIMUM_ACCEPTE     = DEBUT_CYCLE_2018_2020;
        DATE_MAXIMUM_ACCEPTE     = FIN_CYCLE_2018_2020;
    }

    private boolean validerCycle2020_2022(){
        if(formulaireEntrant.getCycle().split("-")[0].equals(ANNEE_MINUMUM_DU_CYCLE_2020_2022) &&
                formulaireEntrant.getCycle().split("-")[1].equals(ANNEE_MAXIMUM_DU_CYCLE_2020_2022)){
            assignerDatesDebutEtFinDuCycle2020_2022();
        }
        return cycleEstValide();
    }

    private void assignerDatesDebutEtFinDuCycle2020_2022(){
        ANNEE_MINUMUM_DU_CYCLE   = ANNEE_MINUMUM_DU_CYCLE_2020_2022;
        ANNEE_MAXIMUM_DU_CYCLE   = ANNEE_MAXIMUM_DU_CYCLE_2020_2022;
        DATE_MINIMUM_ACCEPTE     = DEBUT_CYCLE_2020_2022;
        DATE_MAXIMUM_ACCEPTE     = FIN_CYCLE_2020_2022;
    }

    private boolean validerCycle2023_2025(){
        if(formulaireEntrant.getCycle().split("-")[0].equals(ANNEE_MINUMUM_DU_CYCLE_2023_2025) &&
                formulaireEntrant.getCycle().split("-")[1].equals(ANNEE_MAXIMUM_DU_CYCLE_2023_2025)){
            assignerDatesDebutEtFinDuCycle2023_2025();
        }
        return (cycleEstValide());
    }

    private void assignerDatesDebutEtFinDuCycle2023_2025(){
        ANNEE_MINUMUM_DU_CYCLE   = ANNEE_MINUMUM_DU_CYCLE_2023_2025;
        ANNEE_MAXIMUM_DU_CYCLE   = ANNEE_MAXIMUM_DU_CYCLE_2023_2025;
        DATE_MINIMUM_ACCEPTE     = DEBUT_CYCLE_2023_2025;
        DATE_MAXIMUM_ACCEPTE     = FIN_CYCLE_2023_2025;
    }

    @Override
    public void initialisationDuVerificateur(String entree) throws IOException, ParseException {
        super.initialisationDuVerificateur(entree);
    }

    @Override
    protected boolean validerLeCycle() throws IOException {
        if (!(validerCycle2018_2020() || validerCycle2020_2022() || validerCycle2023_2025())){
            formulaireSortant.ajouterErreur("Le cycle " + formulaireEntrant.getCycle() + " n'est pas valide." +
                    "Seul les cycle 2018-2020, 2020-2022 et 2023-2025 sont valide en ce moment.");
            finValidation(cheminDuFichierSortant);
            exitManager.terminate(0);
        }
        return validerCycle2018_2020() || validerCycle2020_2022() || validerCycle2023_2025();
    }

    /**
     * @param heuresReportees
     */
    protected void insererErreurHeuresReportees(int heuresReportees) {
        if(heuresReportees < 0){
            formulaireSortant.ajouterErreur(ERREUR_HEURES_REPORTEES_NEGATIF);
        }
        else if(heuresReportees > 7){
            formulaireSortant.ajouterErreur(ERREUR_HEURES_REPORTEES_ELEVEES);
        }
    }

    protected void insererErreurHeuresMinimum(int heuresComplete) {
        formulaireSortant.ajouterErreur(ERREUR_HEURES_MINIMUM_ACTIVITE + " seulement " + heuresComplete + " ont été" +
                " inscrite.");
    }

    protected int calculerLesHeuresReportes(int heuresTransferes) {
        if (heuresTransferes < 0) {
            insererErreurHeuresReportees(heuresTransferes);
            return 0;
        }
        if (heuresTransferes > 7) {
            insererErreurHeuresReportees(heuresTransferes);
        }
        return Math.min(heuresTransferes, 7);
    }

    protected boolean heuresAvecMinimumAtteint(int nombreHeure){
        if(nombreHeure < HEURES_MINIMUM_POUR_LES_ACTIVITES){
            insererErreurHeuresMinimum(nombreHeure);
        }
        return nombreHeure > HEURES_MINIMUM_POUR_LES_ACTIVITES;
    }

    @Override
    public int calculerHeuresPresentation(ArrayList<Activite> listeDesActivites) {
        return Math.min(super.calculerHeuresPresentation(listeDesActivites), HEURES_MAXIMUM_POUR_PRESENTATION);
    }

    @Override
    public int calculerHeuresGroupeDeDiscussion(ArrayList<Activite> listeDesActivites) {
        return Math.min(super.calculerHeuresGroupeDeDiscussion(listeDesActivites),
                HEURES_MAXIMUM_POUR_GROUPE_DE_DISCUSSION);
    }

    @Override
    public int calculerHeuresProjetDeRecherche(ArrayList<Activite> listeDesActivites) {
        return Math.min(super.calculerHeuresProjetDeRecherche(listeDesActivites),
                HEURES_MAXIMUM_POUR_PROJET_DE_RECHERCHE);
    }

    @Override
    public int calculerHeuresRedactionProfessionnelle(ArrayList<Activite> listeDesActivites) {
        return Math.min(super.calculerHeuresRedactionProfessionnelle(listeDesActivites),
                HEURES_MAXIMUM_REDACTION_PROFESSIONNELLE);
    }

    protected int CalculerHeuresAvecMinimum(ArrayList<Activite> listeDesActivites) {
        int heuresMinimumCumulees = 0;
        heuresMinimumCumulees += calculerHeuresCours(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresAtelier(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresSeminaire(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresColloque(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresConference(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresLectureDirige(listeDesActivites);

        return heuresMinimumCumulees;
    }



    protected int CalculelesHeuresAvecMaximum(ArrayList<Activite> listeDesActivites){
        int heuresAvecMaximum = 0;
        heuresAvecMaximum += calculerHeuresPresentation(listeDesActivites);
        heuresAvecMaximum += calculerHeuresGroupeDeDiscussion(listeDesActivites);
        heuresAvecMaximum += calculerHeuresProjetDeRecherche(listeDesActivites);
        heuresAvecMaximum += calculerHeuresRedactionProfessionnelle(listeDesActivites);

        return heuresAvecMaximum;
    }
    protected void verifierHeuresManquantesPourActivites(ArrayList<Activite> listeDesActivites) {
        int heuresCours = calculerHeuresCours(listeDesActivites);
        int heuresAtelier = calculerHeuresAtelier(listeDesActivites);
        int heuresSeminaire = calculerHeuresSeminaire(listeDesActivites);
        int heuresColloque = calculerHeuresColloque(listeDesActivites);
        int heuresConference = calculerHeuresConference(listeDesActivites);
        int heuresLectureDirigee = calculerHeuresLectureDirige(listeDesActivites);

        int totalHeures = heuresCours + heuresAtelier + heuresSeminaire + heuresColloque + heuresConference + heuresLectureDirigee;

        verifierHeuresManquantes(totalHeures);
    }

    private void verifierHeuresManquantes(int totalHeures) {
        if (totalHeures < HEURES_MINIMUM_POUR_LES_ACTIVITES) {
            int heuresManquantes = HEURES_MINIMUM_POUR_LES_ACTIVITES - totalHeures;
            formulaireSortant.ajouterErreur("Il manque " + heuresManquantes + " heures au total pour atteindre le minimum requis de 17 heures pour la liste des 6 catégories(cours, atelier, séminaire, colloque, conférence, lecture dirigée)");
        }
    }

    @Override
    public void verificationDesHeures(ArrayList<Activite> listeDesActivites) throws IOException {
        int heuresAvecMinimum = CalculerHeuresAvecMinimum(listeDesActivites);
        int heuresAvecMaximum = CalculelesHeuresAvecMaximum(listeDesActivites);
        int heuresTransferees = calculerLesHeuresReportes(formulaireEntrant.getheuresTransferees());
        heuresCumulees = heuresAvecMinimum + heuresAvecMaximum + heuresTransferees;
        verifierHeuresManquantesPourActivites(listeDesActivites);
        verifierHeuresMinimumArchitectes(heuresCumulees);
    }

    public void verifierHeuresMinimumArchitectes(int heuresCumulees) throws IOException {
        if (Objects.equals(formulaireEntrant.getCycle(), "2018-2020") || Objects.equals(formulaireEntrant.getCycle(), "2020-2022")) {
            if (heuresCumulees < HEURES_MINIMUM_POUR_LE_CYCLE) {
                int heuresManquantes = HEURES_MINIMUM_POUR_LE_CYCLE - heuresCumulees;
                formulaireSortant.ajouterErreur("Il manque " + heuresManquantes + " heures au total pour atteindre les 42 heures requises pour le cycle " +
                        formulaireEntrant.getCycle() + ".");
            }
        } else if (Objects.equals(formulaireEntrant.getCycle(), "2023-2025")) {
            if (heuresCumulees < HEURES_MINIMUM_ARCHITECTES_POUR_LES_ACTIVITES) {
                int heuresManquantes = HEURES_MINIMUM_ARCHITECTES_POUR_LES_ACTIVITES - heuresCumulees;
                formulaireSortant.ajouterErreur("Il manque " + heuresManquantes + " heures au total pour atteindre les 40 heures requises pour le cycle " +
                        formulaireEntrant.getCycle() + ".");
            }
        }
    }


    public static void PermisValideArchitectes(VerificateurDeFormulaire verificateur) throws IOException {
        String numeroDePermis = verificateur.formulaireEntrant.getNumeroDePermis();
        if (numeroDePermis.length() != 5 ||
                !(numeroDePermis.charAt(0) == 'A' || numeroDePermis.charAt(0) == 'T') ||
                !Utilitaire.contientSeulementDesNombres(numeroDePermis.substring(1))) {
            verificateur.formulaireSortant.ajouterErreur("Le numéro de permis architectes " + numeroDePermis + " est invalide. " +
                    "Un numéro valide doit commencer par la lettre A ou T, suivie de 4 chiffres.");
            verificateur.formulaireSortant.ecrireLesResultatAuFichier(verificateur.cheminDuFichierSortant);
            GestionaireDeStatistiques.ajustementDesStatistiquesDeclarationInvalide(verificateur);
            verificateur.exitManager.terminate(0);
        }
    }
}
