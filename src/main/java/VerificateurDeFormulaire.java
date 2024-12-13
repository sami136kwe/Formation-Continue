
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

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


    private static final String [] ORDRES_PROFFESSIONNELS = {"architectes", "géologues", "psychologues", "podiatres"};
    protected static final int HEURES_MAX_PAR_JOUR = 10;

    public String cheminDuFichierEntrant;
    public String cheminDuFichierSortant;

    public FormulaireEntrant formulaireEntrant;
    public FormulaireSortant formulaireSortant;
    protected String    ANNEE_MINUMUM_DU_CYCLE = "";
    protected String    ANNEE_MAXIMUM_DU_CYCLE = "";
    protected LocalDate DATE_MINIMUM_ACCEPTE;
    protected LocalDate DATE_MAXIMUM_ACCEPTE;
    protected int heuresCumulees = 0;

    protected ExitManager exitManager;
    public VerificateurDeFormulaire() {
        this.exitManager = new ExitManager();
    }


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
     * La méthode VerifierFormation est la méthode qui est en charge d'appeller toutes les méthodes de vérifications
     * qui seront utiliser pour faire l'analyse du dossier de formation continue.
     *
     * @throws IOException
     * @throws ParseException
     */
    protected void VerifierFormation() throws IOException, ParseException {
        initialisationDuVerificateur(cheminDuFichierEntrant);
        validerNumeroPermis();
        validerNom();
        validerPrenom();
        verifierSexe();
        validerLeCycle();

        ArrayList<Activite> activitesValides = creerListeDActivitesValides();
        verifierHeuresParJour(activitesValides); // Vérification des heures par jour

        verificationDesHeures(creerListeDActivitesValides());
        finValidation(cheminDuFichierSortant);
    }

    protected abstract boolean validerLeCycle() throws IOException;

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
    protected boolean estUneDateValide(Activite activite) throws IOException, DateTimeException {

        estBisextileEtValide(activite.getDate());

        return ((LocalDate.parse(activite.getDate()).isAfter(DATE_MINIMUM_ACCEPTE)|| LocalDate.parse(activite.getDate()).isEqual(DATE_MINIMUM_ACCEPTE)) &&
                (LocalDate.parse(activite.getDate()).isBefore(DATE_MAXIMUM_ACCEPTE)||LocalDate.parse(activite.getDate()).isEqual(DATE_MAXIMUM_ACCEPTE)));
    }

    protected void erreurDateBisextile(String date) throws IOException {
        formulaireSortant.ajouterErreur("L'année " + date.split("-")[0] + " n'est pas une" +
                " année bisextile, le 29 février n'est pas une date valide. Veuillez entrer seulement des dates" +
                " valides.");
        formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
        exitManager.terminate(0);
    }

    protected void estBisextileEtValide(String date) throws IOException {
        try{
            LocalDate.parse(date).isLeapYear();
        }
        catch(DateTimeException e){
            erreurDateBisextile(date);
        }
    }

    public abstract void verificationDesHeures(ArrayList<Activite> listeDesActivites) throws IOException;


    public int calculerHeuresCours(ArrayList<Activite> listeDesActivites) {
        int heuresCours = 0;
        for (Activite activite : listeDesActivites) {
            if (activite.getCategorie().equalsIgnoreCase("cours")) {
                if (activite.getHeures() > HEURES_MAX_PAR_JOUR) {
                    heuresCours += Math.min(HEURES_MAX_PAR_JOUR, activite.getHeures());
                    inserrerErreurHeureJournalieres(activite); // Ajouter erreur ici seulement
                } else {
                    heuresCours += activite.getHeures();
                }
            }
        }
        return heuresCours;
    }


    public int calculerHeuresAtelier(ArrayList<Activite> listeDesActivites){
        int heuresAtelier = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("atelier") ){
                heuresAtelier += Math.min(activite.getHeures(), HEURES_MAX_PAR_JOUR) ;
            }
        }
        return heuresAtelier;
    }
    public int calculerHeuresSeminaire(ArrayList<Activite> listeDesActivites){
        int heuresSeminaire = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("séminaire") ){
                heuresSeminaire += Math.min(activite.getHeures(), HEURES_MAX_PAR_JOUR) ;
            }
        }
        return heuresSeminaire;
    }
    public int calculerHeuresColloque(ArrayList<Activite> listeDesActivites){
        int heuresColloque = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("colloque") ){
                heuresColloque += Math.min(activite.getHeures(), HEURES_MAX_PAR_JOUR) ;
            }
        }
        return heuresColloque;
    }
    public int calculerHeuresConference(ArrayList<Activite> listeDesActivites){
        int heuresConference = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("conférence") ){
                heuresConference += Math.min(activite.getHeures(), HEURES_MAX_PAR_JOUR) ;
            }
        }
        return heuresConference;
    }
    public int calculerHeuresLectureDirige(ArrayList<Activite> listeDesActivites){
        int heuresLectureDirige = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("lecture dirigée") ){
                heuresLectureDirige += Math.min(activite.getHeures(), HEURES_MAX_PAR_JOUR) ;
            }
        }
        return heuresLectureDirige;
    }
    public int calculerHeuresPresentation(ArrayList<Activite> listeDesActivites){
        int heuresPresentation = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("présentation") ){
                heuresPresentation += Math.min(activite.getHeures(), HEURES_MAX_PAR_JOUR)  ;
            }
        }
        return heuresPresentation;
    }
    public int calculerHeuresGroupeDeDiscussion(ArrayList<Activite> listeDesActivites){
        int heuresGroupeDeDiscussion = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("groupe de discussion") ){
                heuresGroupeDeDiscussion += Math.min(activite.getHeures(), HEURES_MAX_PAR_JOUR) ;
            }
        }
        return heuresGroupeDeDiscussion;
    }
    public int calculerHeuresProjetDeRecherche(ArrayList<Activite> listeDesActivites){
        int heuresProjetDeRecherche = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("projet de recherche") ){
                heuresProjetDeRecherche += Math.min(activite.getHeures(), HEURES_MAX_PAR_JOUR) ;
            }
        }
        return heuresProjetDeRecherche;
    }
    public int calculerHeuresRedactionProfessionnelle(ArrayList<Activite> listeDesActivites){
        int RedactionProfessionnelle = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("rédaction professionnelle") ){
                RedactionProfessionnelle += Math.min(activite.getHeures(), HEURES_MAX_PAR_JOUR) ;
            }
        }
        return RedactionProfessionnelle;
    }

    protected int CalculerHeureAComptabiliser(Activite activite) {
        int heuresComptabiliser = 0;
        if (activite.getHeures() > HEURES_MAX_PAR_JOUR) {
            heuresComptabiliser += inserrerErreurHeureJournalieres(activite);
        } else {
            heuresComptabiliser += activite.getHeures();
        }
        return heuresComptabiliser;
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
    public ArrayList<Activite> validerToutesLesCategoriesDesActivites(ArrayList<Activite> toutesLesActivite){
        for(int i = 0; i < toutesLesActivite.size() ; i++){
            if(!validerUneCategorieActivite(toutesLesActivite.get(i))){
                toutesLesActivite.remove(i);
            }
        }
        return toutesLesActivite;
    }
    /**
     * @param toutesLesActivite
     */
    public ArrayList<Activite> validerToutesLesDatesDesActivites(ArrayList<Activite> toutesLesActivite) throws IOException {
        for(int i = 0; i < toutesLesActivite.size() ; i++){
            if(!verifierDateActivite(toutesLesActivite.get(i))){
                toutesLesActivite.remove(i);
            }
        }
        return toutesLesActivite;
    }

    public boolean verifierHeureActivite(Activite activite) throws IOException {
        if(activite.getHeures() < 1){
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " a un nombre négatif d'heures " +
                    "Elle sera ignorée.");
        }
        return estUneDateValide(activite);
    }

    protected ArrayList<Activite> validerToutesLesHeuresDesActivites(ArrayList<Activite> toutesLesActivite) throws IOException {
        for(int i = 0; i < toutesLesActivite.size() ; i++){
            if(!verifierHeureActivite(toutesLesActivite.get(i))){
                toutesLesActivite.remove(i);
            }
        }
        return toutesLesActivite;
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
    protected boolean validerDescriptionActivite(Activite activite) {
        if (activite.getDescription().length() < 21) {
            String erreur = "La description de l'activité '" + activite.getDescription() +
                    "' contient moins de 21 caractères. Elle sera ignorée.";
            if (!formulaireSortant.contientErreur(erreur)) { // Éviter la duplication
                formulaireSortant.ajouterErreur(erreur);
            }
            return false;
        }
        return true;
    }


    protected ArrayList<Activite> validerToutesLesDescriptionsDesActivites(ArrayList<Activite> toutesLesActivite) {
        ArrayList<Activite> activitesValides = new ArrayList<>();
        for (Activite activite : toutesLesActivite) {
            if (validerDescriptionActivite(activite)) {
                activitesValides.add(activite);
            }
        }
        return activitesValides;
    }
    protected ArrayList<Activite> creerListeDActivitesValides() throws IOException {
        ArrayList<Activite> listeActivite = formulaireEntrant.getAllActivite();

        listeActivite = validerToutesLesCategoriesDesActivites(listeActivite);
        listeActivite = validerToutesLesDatesDesActivites(listeActivite);
        listeActivite = validerToutesLesHeuresDesActivites(listeActivite);
        listeActivite = validerToutesLesDescriptionsDesActivites(listeActivite);

        return listeActivite;
    }


    public void verifierSexe() throws IOException {
        int sexe = formulaireEntrant.getSexe();
        if (sexe < 0 || sexe > 2) {
            formulaireSortant.ajouterErreur("Le champ sexe dans le fichier d'entrée est invalide." +
                    " Uniquement les valeurs 0, 1, ou 2 sont acceptées selon la norme ISO 5218.");
            formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
            GestionaireDeStatistiques.ajustementDesStatistiquesDeclarationInvalide(this);
            exitManager.terminate(0);
        }

    }
    public void validerNom() throws IOException {
        String nom = formulaireEntrant.getNom();
        if (nom == null || nom.isEmpty() || !nom.matches("[a-zA-ZÀ-ÿ\\s'-]+")) {
            formulaireSortant.ajouterErreur("Le champ 'nom' est invalide. Il doit contenir uniquement des lettres.");
            formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
            exitManager.terminate(0); // Arrête le programme si le nom est invalide
        }
    }
    public void validerPrenom() throws IOException{
        String prenom = formulaireEntrant.getPrenom();
        if (prenom == null || prenom.isEmpty() || !prenom.matches("[a-zA-ZÀ-ÿ\\s'-]+")) {
            formulaireSortant.ajouterErreur("Le champ 'prénom' est invalide. Il doit contenir uniquement des lettres.");
            formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
            exitManager.terminate(0); // Arrête le programme si le prénom est invalide
        }
    }
    /**
     * @param activite
     */
    protected int inserrerErreurHeureJournalieres(Activite activite) {
        if (!formulaireSortant.contientErreur("L'activité " + activite.description + " dépasse la limite de 10 heures")) {
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " dépasse la limite de 10 heures");
        }
        return HEURES_MAX_PAR_JOUR;
    }

    public void validerNumeroPermis() throws IOException {
        String ordre = formulaireEntrant.getOrdre().toLowerCase();
        switch (ordre) {
            case "architectes":
                VerificateurFormulaireArchitectes.PermisValideArchitectes(this);
                break;
            case "psychologues":
                VerificateurDeFormulairePsychologues.validerPermisPsychologues(this);
                break;
            case "géologues":
                VerificateurDeFormulaireGeologues.validerNumeroPermisGeologues(this);
                break;
            case "podiatres":
                VerificateurDeFormulairePodiatres.validerNumeroDePermisPodiatres(this);
                break;
            default:
                formulaireSortant.ajouterErreur("Ordre professionnel non reconnu : " + ordre);
        }

    }
    protected void verifierHeuresParJour(ArrayList<Activite> activites) throws IOException {
        Map<String, Integer> heuresParJour = new HashMap<>();

        for (Activite activite : activites) {
            String date = activite.getDate();
            int heures = activite.getHeures();

            heuresParJour.put(date, heuresParJour.getOrDefault(date, 0) + heures);

            if (heuresParJour.get(date) > HEURES_MAX_PAR_JOUR) {
                mettreAJourHeuresActivite(activite, heuresParJour.get(date));
            }
        }
    }

    private void mettreAJourHeuresActivite(Activite activite, int heuresTotales) {
        int heuresDepassees = heuresTotales - HEURES_MAX_PAR_JOUR;
        activite.setHeures(activite.getHeures() - heuresDepassees);
        formulaireSortant.ajouterErreur("La somme des heures pour le " + activite.getDate() + " dépasse 10 heures pour " + activite.getDescription() + " . Seulement 10 heures seront comptabilisées.");
    }
    /**
     * @param fichierDeSortie
     * @throws Exception
     */
    protected void finValidation(String fichierDeSortie) throws IOException {
        formulaireSortant.ecrireLesResultatAuFichier(fichierDeSortie);
    }

}
