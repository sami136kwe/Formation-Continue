
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;


/**
 * La classe VerificateurDeFormulaire est la classe de base qui vérifie que les critères d'admissibilités sont
 * bien respectés et qui comptabilise les heures de formation continue qui ont été effectué pendant un cycle donné.
 */
public abstract class VerificateurDeFormulaire {

    private static final String[]  ACTIVITES_PRINCIPALES_ACCEPTEES = {"cours", "atelier", "séminaire", "colloque",
            "conférence", "lecture dirigée"};
    private static final String[]  LISTE_DES_ACTIVITEES_ACCEPTEES  = {"cours", "atelier", "séminaire", "colloque",
            "conférence", "lecture dirigée", "présentation",
            "groupe de discussion", "projet de recherche",
            "rédaction professionnelle"};
    private static final int       HEURES_MAXIMUM_PRESENTATION     =  23;
    private static final int       HEURES_MAXIMUM_GRP_DISCUSSION   =  17;
    private static final int       HEURES_MAXIMUM_PROJET_RECHERCHE =  23;
    private static final int       HEURES_MAXIMUM_REDACTION        =  17;
    private static final String    ERREUR_HEURES_REPORTEES_ELEVEES =  "Le nombre d'heures transférées ne peut pas " +
            "dépasser 7. Seulement 7 heures seront " +
            "comptabilisees pour le calcul";
    private static final String    ERREUR_HEURES_REPORTEES_NEGATIF =  "Le nombre d'heures transférées ne peut pas " +
            "être négatif.";
    protected static final String    ERREUR_HEURES_PRINCIPALES_BASSE =  "Un minimum de 17 heures doivent être " +
            "déclarées pour les catégories suivantes : " +
            "cours, atelier, séminaire, colloque, " +
            "conférence, lecture dirigée. Le cycle est " +
            "incomplet.";
    private static final String [] ORDRES_PROFFESSIONNELS = {"architectes", "géologues", "psychologues"};
    protected static final int HEURES_MAX_PAR_JOUR = 10;

    public String cheminDuFichierEntrant;
    public String cheminDuFichierSortant;

    public FormulaireEntrant formulaireEntrant;
    public FormulaireSortant formulaireSortant;
    protected String    ANNEE_MINUMUM_DU_CYCLE = "";
    protected String    ANNEE_MAXIMUM_DU_CYCLE = "";
    protected LocalDate DATE_MINIMUM_ACCEPTE;
    protected LocalDate DATE_MAXIMUM_ACCEPTE;
    protected int heuresMinimumPourLeCycle;
    protected int heuresCumulees = 0;

//    /**
//     * La méthode valideOrdreProfessionnel vérifie que l'ordre inscrit au formulaire est bien un des ordres
//     * professionnels acceptés pour la formation continue.
//     *
//     * @param ordre un String contenant le nom de l'ordre inscrit au formulaire.
//     * @return true si l'ordre est accepté, sinon retourne faux.
//     */
//    public boolean valideOrdreProfessionnel(String ordre){
//        boolean estValide = Utilitaire.comparerStringEtTableau(ordre, ORDRES_PROFFESSIONNELS);
//        if (!estValide){
//            formulaireSortant.ajouterErreur("L'ordre professionnel '" + ordre + "'n'est pas reconnu ");
//        }
//        return estValide;
//    }


    /**
     La méthode initialisationDuVerificateur crée une instance de formulaire entrant et une instance de formulaire
     * sortant et les sauvegarde dans des variable de classe. Elle appelle ensuite l'initialisation de ces
     * deux formulaires.
     *
     * @param entree un string contenant le chemin du fichier .json du formulaire qui a été fourni au programme.
     * @throws IOException si le fichier .json n'existe pas ou est innaccessible.
     * @throws ParseException si le fichier .json ne respecte pas le bon format.
     */
    protected void initialisationDuVerificateur(String entree) throws IOException, ParseException {
        this.formulaireEntrant = new FormulaireEntrant();
        this.formulaireEntrant.formulaireEntrantInit(entree);

        this.formulaireSortant = new FormulaireSortant();
        this.formulaireSortant.formulaireSortantInit();
    }


    /**
     /**
     * La méthode estPrincipaleEtValide vérifie si l'activité donné fait partie des activitées principales
     * puis si c'est le cas elle vérifie ensuite si l'activité s'est produite dans les dates acceptés.
     *
     * @param activite l'activité que l'on désire vérifier.
     * @return vrai si toutes les conditions sont remplies, sinon retourne faux.
     */
    protected boolean estPrincipaleEtValide(Activite activite) throws IOException {
        return (estUneActivitePrincipale ( activite ) && verifierDateActivite( activite ) );
    }


    /**
     * La méthode VerifierFormation est la méthode qui est en charge d'appeller toutes les méthodes de vérifications
     * qui seront utiliser pour faire l'analyse du dossier de formation continue.
     *
     * @throws IOException
     * @throws ParseException
     */
    protected void VerifierFormation() throws IOException, ParseException {
        initialisationDuVerificateur(cheminDuFichierEntrant);
        VerificateurDePermis.numeroDePermisEstValide(this);
        validerLeCycle();
        validerToutesLesCategoriesDesActivites(formulaireEntrant.getAllActivite());
        verificationDesHeuresActivitesPrincipales();
        verificateurHeuresCategoriesSecondaires();
        verificationDesHeuresTotales();
        finValidation(cheminDuFichierSortant);
    }

    /**
     * @return
     * @throws Exception
     */
    protected boolean validerLeCycle() throws IOException {
        if (!cycleEstValide()) {
            for( String erreur : formulaireSortant.erreurs)
                if(!(erreur.equalsIgnoreCase("Le cycle " + formulaireEntrant.getCycle() +
                                                       " n'est pas valide"))){
                    formulaireSortant.ajouterErreur("Le cycle " + formulaireEntrant.getCycle() + " n'est pas valide");
                }
        }
        return (cycleEstValide());
    }

    /**
     * @return
     */
    protected boolean cycleEstValide(){
        return (ANNEE_MINUMUM_DU_CYCLE.equals(formulaireEntrant.getCycle().split("-")[0]) &&
                ANNEE_MAXIMUM_DU_CYCLE.equals(formulaireEntrant.getCycle().split("-")[1]));
    }

    /**
     * @param activite
     * @return
     */
    protected boolean estUneActivitePrincipale(Activite activite){
        return (Utilitaire.comparerStringEtTableau(activite.getCategorie(), ACTIVITES_PRINCIPALES_ACCEPTEES));
    }

    /**
     * @param activite
     * @return
     */
    protected boolean estUneDateValide(Activite activite) throws IOException, DateTimeException {
        try{
            LocalDate.parse(activite.getDate()).isLeapYear();
        }
        catch(DateTimeException e){
            formulaireSortant.ajouterErreur("L'année " + activite.getDate().split("-")[0] + " n'est pas une" +
                    " année bisextile, le 29 février n'est pas une date valide. Veuillez entrer seulement des dates" +
                    " valides.");
            formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
            System.exit(0);
        }

        return (LocalDate.parse(activite.getDate()).isAfter(DATE_MINIMUM_ACCEPTE) &&
                LocalDate.parse(activite.getDate()).isBefore(DATE_MAXIMUM_ACCEPTE));
    }

    /**
     * @throws Exception
     */
    public abstract void verificationDesHeuresActivitesPrincipales() throws IOException;


    /**
     * @param categorieActivite
     * @return
     */
    public int activiteEstDeType(String categorieActivite){
        int typeActivite;
        switch (categorieActivite.toLowerCase()){
            case "présentation":{
                typeActivite = 0;
                break;
            }
            case "groupe de discussion":{
                typeActivite = 1;
                break;
            }
            case "projet de recherche":{
                typeActivite = 2;
                break;
            }
            case "rédaction professionnelle":{
                typeActivite = 3;
                break;
            }
            default:{
                typeActivite = 4;
                break;
            }
        }
        return typeActivite;
    }

    /**
     * @param heuresDesCategoriesSecondaires
     */
    public void validerLesActivitesSecondaires(int[] heuresDesCategoriesSecondaires){
        for (int i = 0; i < heuresDesCategoriesSecondaires.length ; i++) {
            switch(i){
                case 0:{
                    heuresCumulees += Math.min(heuresDesCategoriesSecondaires[i],HEURES_MAXIMUM_PRESENTATION);
                    break;
                }
                case 1:{
                    heuresCumulees += Math.min(heuresDesCategoriesSecondaires[i],HEURES_MAXIMUM_GRP_DISCUSSION);
                    break;
                }
                case 2:{
                    heuresCumulees += Math.min(heuresDesCategoriesSecondaires[i],HEURES_MAXIMUM_PROJET_RECHERCHE);
                    break;
                }
                case 3:{
                    heuresCumulees += Math.min(heuresDesCategoriesSecondaires[i],HEURES_MAXIMUM_REDACTION);
                    break;
                }
            }
        }
    }

    /**
     *
     */
    public void verificateurHeuresCategoriesSecondaires () throws IOException {
        int [] heuresDesCategoriesSecondaires = new int[5];

        for (Activite activite : formulaireEntrant.getAllActivite()){
            if( !estUneActivitePrincipale(activite) && verifierDateActivite(activite) ) {
                heuresDesCategoriesSecondaires[activiteEstDeType(activite.getCategorie())] += activite.getHeures();
            }
        }
        validerLesActivitesSecondaires(heuresDesCategoriesSecondaires);
    }

    /**
     * @param activite
     * @return
     */
    public boolean verifierDateActivite(Activite activite) throws IOException {
        if(!estUneDateValide(activite)){
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " n'est pas incluse dans le " +
                    "cycle courrant.  Elle sera ignorée.");
        }
        return estUneDateValide(activite);
    }

    /**
     * @param toutesLesActivite
     */
    public void validerToutesLesCategoriesDesActivites(Activite[] toutesLesActivite){
        for(Activite activite : toutesLesActivite){
            validerUneCategorieActivite(activite);
        }
    }

    /**
     * @param activite
     * @return
     */
    public boolean validerUneCategorieActivite(Activite activite){
        if (!(Utilitaire.comparerStringEtTableau(activite.getCategorie(), LISTE_DES_ACTIVITEES_ACCEPTEES))) {
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " est dans une catégorie" +
                    " non reconnue. Elle sera ignoree.");
        }
        return Utilitaire.comparerStringEtTableau(activite.getCategorie(), LISTE_DES_ACTIVITEES_ACCEPTEES);
    }

//    protected int calculerLesHeuresReportes(int heuresTransferes) {
//        int heuresReportees = Math.min(heuresTransferes, 7);
//        heuresReportees = Math.max(heuresReportees, 0);
//        if ((heuresTransferes < 0) || (heuresTransferes > 7)) {
//            insererErreurHeuresReportees(heuresTransferes);
//        }
//        return heuresReportees;
//    }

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

    /**
     * @param activite
     */
    void inserrerErreurHeureJournalieres(Activite activite) {
        if (activite.getHeures() < HEURES_MAX_PAR_JOUR) {
            formulaireSortant.ajouterErreur("L'activité " + activite.description +
                    " dépasse la limite de 10 heures)");
        }
    }

    /**
     *
     */
    private void verificationDesHeuresTotales(){
        if(heuresCumulees < heuresMinimumPourLeCycle){
            formulaireSortant.ajouterErreur("Il manque " + (heuresMinimumPourLeCycle-heuresCumulees) +
                    " heures de formation pour compléter le cycle.");
        }
        formulaireSortant.setEstComplet(heuresCumulees >= heuresMinimumPourLeCycle);
    }

    /**
     * @param fichierDeSortie
     * @throws Exception
     */
    protected void finValidation(String fichierDeSortie) throws IOException {
        formulaireSortant.ecrireLesResultatAuFichier(fichierDeSortie);
    }
}