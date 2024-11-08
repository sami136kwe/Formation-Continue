import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * La classe VerificateurDeFormulaireGeologues est utiliser pour valider les crtitères de formation continue
 * qui sont spécifiques a l'ordre des architectes.
 */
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
    private static final int HEURES_MAXIMUM_POUR_PRESENTATION = 23;
    private static final int HEURES_MAXIMUM_POUR_GROUPE_DE_DISCUSSION = 17;
    private static final int HEURES_MAXIMUM_POUR_PROJET_DE_RECHERCHE = 23;
    private static final int HEURES_MAXIMUM_REDACTION_PROFESSIONNELLE = 17;


    private static final int HEURES_MINIMUM_POUR_LES_ACTIVITES = 17;

    private static final String    ERREUR_HEURES_REPORTEES_ELEVEES =  "Le nombre d'heures transférées ne peut pas " +
            "dépasser 7. Seulement 7 heures seront " +
            "comptabilisees pour le calcul";
    private static final String    ERREUR_HEURES_REPORTEES_NEGATIF =  "Le nombre d'heures transférées ne peut pas " +
            "être négatif.";
    protected static final String  ERREUR_HEURES_MINIMUM_ACTIVITE =  "Un minimum de 17 heures doivent être " +
            "déclarées pour les catégories suivantes : " +
            "cours, atelier, séminaire, colloque, " +
            "conférence, lecture dirigée. Le cycle est " +
            "incomplet";


    /**
     * La méthode validerCycle2018_2020 valide que le cycle inscrit au dossier évalué est bien le cycle 2018-2020.
     *
     * @return vrai si le cycle est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    private boolean validerCycle2018_2020() throws IOException {
        if(formulaireEntrant.getCycle().split("-")[0].equals(ANNEE_MINUMUM_DU_CYCLE_2018_2020) &&
                formulaireEntrant.getCycle().split("-")[1].equals(ANNEE_MAXIMUM_DU_CYCLE_2018_2020)){
            assignerDatesDebutEtFinDuCycle2018_2020();
        }
        return cycleEstValide();
    }

    /**
     * La méthode assignerDatesDebutEtFinDuCycle2018_2020 assigne des valeurs de variable pour indiquer que le
     * formulaire traite le cycle 2018-2020
     */
    private void assignerDatesDebutEtFinDuCycle2018_2020(){
        ANNEE_MINUMUM_DU_CYCLE   = ANNEE_MINUMUM_DU_CYCLE_2018_2020;
        ANNEE_MAXIMUM_DU_CYCLE   = ANNEE_MAXIMUM_DU_CYCLE_2018_2020;
        DATE_MINIMUM_ACCEPTE     = DEBUT_CYCLE_2018_2020;
        DATE_MAXIMUM_ACCEPTE     = FIN_CYCLE_2018_2020;
    }

    /**
     * La méthode validerCycle2020_2022 valide que le cycle inscrit au dossier évalué est bien le cycle 2018-2020.
     *
     * @return vrai si le cycle est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    private boolean validerCycle2020_2022(){
        if(formulaireEntrant.getCycle().split("-")[0].equals(ANNEE_MINUMUM_DU_CYCLE_2020_2022) &&
                formulaireEntrant.getCycle().split("-")[1].equals(ANNEE_MAXIMUM_DU_CYCLE_2020_2022)){
            assignerDatesDebutEtFinDuCycle2020_2022();
        }
        return cycleEstValide();
    }

    /**
     * La méthode assignerDatesDebutEtFinDuCycle2018_2020 assigne des valeurs de variable pour indiquer que le
     * formulaire traite le cycle 2020-2022
     */
    private void assignerDatesDebutEtFinDuCycle2020_2022(){
        ANNEE_MINUMUM_DU_CYCLE   = ANNEE_MINUMUM_DU_CYCLE_2020_2022;
        ANNEE_MAXIMUM_DU_CYCLE   = ANNEE_MAXIMUM_DU_CYCLE_2020_2022;
        DATE_MINIMUM_ACCEPTE     = DEBUT_CYCLE_2020_2022;
        DATE_MAXIMUM_ACCEPTE     = FIN_CYCLE_2020_2022;
    }

    /**
     * La méthode validerCycle2023_2025 valide que le cycle inscrit au dossier évalué est bien le cycle 2018-2020.
     *
     * @return vrai si le cycle est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    private boolean validerCycle2023_2025(){
        if(formulaireEntrant.getCycle().split("-")[0].equals(ANNEE_MINUMUM_DU_CYCLE_2023_2025) &&
                formulaireEntrant.getCycle().split("-")[1].equals(ANNEE_MAXIMUM_DU_CYCLE_2023_2025)){
            assignerDatesDebutEtFinDuCycle2023_2025();
        }
        return (cycleEstValide());
    }

    /**
     * La méthode assignerDatesDebutEtFinDuCycle2018_2020 assigne des valeurs de variable pour indiquer que le
     * formulaire traite le cycle 2023-2025
     */
    private void assignerDatesDebutEtFinDuCycle2023_2025(){
        ANNEE_MINUMUM_DU_CYCLE   = ANNEE_MINUMUM_DU_CYCLE_2023_2025;
        ANNEE_MAXIMUM_DU_CYCLE   = ANNEE_MAXIMUM_DU_CYCLE_2023_2025;
        DATE_MINIMUM_ACCEPTE     = DEBUT_CYCLE_2023_2025;
        DATE_MAXIMUM_ACCEPTE     = FIN_CYCLE_2023_2025;
    }

    /**
     * La méthode validerLeCycle @Override la méthode de la classe parent pour pouvoir valider les 3 cycles valide
     * pour les architectes. Si le cycle n'est aucun des cycles valide, un message d'erreur est produit et un fichier
     * de sortie contenant ce message est sauvegarder puis l'application termine.
     *
     * @return vrai si le cycle au dossier est un des 3 cycle valide pour les architectes.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    @Override
    protected boolean validerLeCycle() throws IOException {
        if (!(validerCycle2018_2020() || validerCycle2020_2022() || validerCycle2023_2025())){
            formulaireSortant.ajouterErreur("Le cycle " + formulaireEntrant.getCycle() + " n'est pas valide." +
                                 "Seul les cycle 2018-2020, 2020-2022 et 2023-2025 sont valide en ce moment.");
            finValidation(cheminDuFichierSortant);
            System.exit(0);
        }
        return validerCycle2018_2020() || validerCycle2020_2022() || validerCycle2023_2025();
    }


    /**
     * La méthode insererErreurHeuresReportees insere un message d'erreur au dossier si plus de 7 heure ou
     * un nombre d'heure négatif sont inscrit au dossier.
     *
     * @param heuresReportees un entier contenant le nombre total d'heures reporté du cycle précédent.
     */
    protected void insererErreurHeuresReportees(int heuresReportees) {
        if(heuresReportees < 0){
            formulaireSortant.ajouterErreur(ERREUR_HEURES_REPORTEES_NEGATIF);
        }
        else if(heuresReportees > 7){
            formulaireSortant.ajouterErreur(ERREUR_HEURES_REPORTEES_ELEVEES);
        }
    }

    /**
     * La méthode insererErreurHeuresMinimum inscrit un message d'erreur au dossier concernant le minimum d'heure à
     * atteindre dans certaint catégories de formation continue durant le cycle.
     *
     * @param heuresComplete  le nombre total d'heure complété dans les activités en questions.
     */
    protected void insererErreurHeuresMinimum(int heuresComplete) {
        formulaireSortant.ajouterErreur(ERREUR_HEURES_MINIMUM_ACTIVITE + " seulement " + heuresComplete + " ont été" +
                                                                         " inscrite.");
    }

    /**
     * La méthode calculerLesHeuresReportes vérifie le nombre d'heure reporté inscrite au dossier et d'assure que
     * le total utilisé pour les calculs ne soit pas négatif ou supérieur a 7.
     *
     * @param heuresTransferes le nombre d'heure reporté du cycle précedent inscrites au dossier.
     * @return le nombre d'heure qui seront vraiment utilisé pour les calculs, soit entre 0 et 7.
     */
    protected int calculerLesHeuresReportes(int heuresTransferes) {
        int heuresReportees = Math.min(heuresTransferes, 7);
        heuresReportees = Math.max(heuresReportees, 0);
        if ((heuresTransferes < 0) || (heuresTransferes > 7)) {
            insererErreurHeuresReportees(heuresTransferes);
            heuresReportees = 0;
        }
        return heuresReportees;
    }

    /**
     * La méthode CalculerHeuresAvecMinimum totalise les heures de toutes les activités faisant partie de la liste
     * des activité pour lesquel un minimum d'heure est exigé.
     *
     * @param listeDesActivites la liste des activités valide a vérifier.
     * @return un entier représentant la totalité des heures inscrites au dossier dans ces catégories.
     */
    protected int CalculerHeuresAvecMinimum(ArrayList<Activite> listeDesActivites) {
        int heuresMinimumCumulees = calculerLesHeuresReportes(formulaireEntrant.getheuresTransferees());
        heuresMinimumCumulees += calculerHeuresCours(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresAtelier(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresSeminaire(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresColloque(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresConference(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresLectureDirige(listeDesActivites);
        return heuresMinimumCumulees;
    }

    /**
     * La méthode heuresAvecMinimumAtteint valide si le minimum d'heure requise pendant le cycle a été atteinte pour
     * les catégories exigés.
     *
     * @param nombreHeure le nombre d'heure total calculé pour les catégories nécéssitant un minimum.
     * @return vrai si le minimum est atteint, sinon retourne faux.
     */
    private boolean heuresAvecMinimumAtteint(int nombreHeure){
        if(nombreHeure < HEURES_MINIMUM_POUR_LES_ACTIVITES){
            insererErreurHeuresMinimum(nombreHeure);
        }
        return nombreHeure > HEURES_MINIMUM_POUR_LES_ACTIVITES;
    }

    /**
     * La méthode calculerHeuresPresentation totalise le nombre d'heure de présentation atteinte durant le cycle
     * en tenant compte du maximum déclarable.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité.
     * @return le nombre d'heure au dossier, ou le maximum permis si le total dépasse celui ci.
     */
    @Override
    public int calculerHeuresPresentation(ArrayList<Activite> listeDesActivites) {
        return Math.min(super.calculerHeuresPresentation(listeDesActivites), HEURES_MAXIMUM_POUR_PRESENTATION);
    }

    /**
     * La méthode calculerHeuresGroupeDeDiscussion totalise le nombre d'heure de groupe de discussion atteinte durant
     * le cycle en tenant compte du maximum déclarable.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité.
     * @return le nombre d'heure au dossier, ou le maximum permis si le total dépasse celui ci.
     */
    @Override
    public int calculerHeuresGroupeDeDiscussion(ArrayList<Activite> listeDesActivites) {
        return Math.min(super.calculerHeuresGroupeDeDiscussion(listeDesActivites),
                        HEURES_MAXIMUM_POUR_GROUPE_DE_DISCUSSION);
    }

    /**
     * La méthode calculerHeuresProjetDeRecherche totalise le nombre d'heure de projets de recherche atteinte durant
     * le cycle en tenant compte du maximum déclarable.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité.
     * @return le nombre d'heure au dossier, ou le maximum permis si le total dépasse celui ci.
     */
    @Override
    public int calculerHeuresProjetDeRecherche(ArrayList<Activite> listeDesActivites) {
        return Math.min(super.calculerHeuresProjetDeRecherche(listeDesActivites),
                        HEURES_MAXIMUM_POUR_PROJET_DE_RECHERCHE);
    }

    /**
     * La méthode calculerHeuresRedactionProfessionnelle totalise le nombre d'heure de rédaction professionnelle
     * atteinte durant le cycle en tenant compte du maximum déclarable.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité.
     * @return le nombre d'heure au dossier, ou le maximum permis si le total dépasse celui ci.
     */
    @Override
    public int calculerHeuresRedactionProfessionnelle(ArrayList<Activite> listeDesActivites) {
        return Math.min(super.calculerHeuresRedactionProfessionnelle(listeDesActivites),
                        HEURES_MAXIMUM_REDACTION_PROFESSIONNELLE);
    }

    /**
     * La méthode CalculelesHeuresAvecMaximum totalise les heures pour toutes les catégories d'activité ayant un
     * seuil maximum déclarable par cycle.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité.
     * @return la somme totale des heures de ces catégories en tenant compte des maximums déclarables par cycle.
     */
    private int CalculelesHeuresAvecMaximum(ArrayList<Activite> listeDesActivites){
        int heuresAvecMaximum = 0;
        heuresAvecMaximum += calculerHeuresPresentation(listeDesActivites);
        heuresAvecMaximum += calculerHeuresGroupeDeDiscussion(listeDesActivites);
        heuresAvecMaximum += calculerHeuresProjetDeRecherche(listeDesActivites);
        heuresAvecMaximum += calculerHeuresRedactionProfessionnelle(listeDesActivites);

        return heuresAvecMaximum;
    }

    /**
     * La méthode verificationDesHeures totalise les heures de toutes les catégories en tenant compte de leurs
     * restrictions individuelles.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    @Override
    public void verificationDesHeures(ArrayList<Activite> listeDesActivites) throws IOException {
        heuresCumulees += CalculerHeuresAvecMinimum(listeDesActivites);
        heuresAvecMinimumAtteint(CalculerHeuresAvecMinimum(listeDesActivites));
        heuresCumulees += CalculelesHeuresAvecMaximum(listeDesActivites);
        verifierHeuresMinimumArchitectes (heuresCumulees);
    }

    /**
     * La méthode verifierHeuresMinimumArchitectes vérifie si le minimum d'heure durant un cycle a été atteinte.
     *
     * @param heuresCumulees un entier représentant toutes les heures cumulé durant le cycle.
     */
    public void verifierHeuresMinimumArchitectes (int heuresCumulees){
        if (heuresCumulees < HEURES_MINIMUM_POUR_LE_CYCLE) {
            formulaireSortant.ajouterErreur("Un minimum de 42 heures de formation " +
                    "est requis pour les architectes");
        }
   }
}
