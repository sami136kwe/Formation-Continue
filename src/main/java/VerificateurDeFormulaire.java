
import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * La classe VerificateurDeFormulaire est la classe de base qui vérifie que les critères d'admissibilités sont
 * bien respectés et qui comptabilise les heures de formation continue qui ont été effectué pendant un cycle donné.
 */
public abstract class VerificateurDeFormulaire {

    private static final String[]  LISTE_DES_ACTIVITEES_ACCEPTEES  = {"cours", "atelier", "séminaire", "colloque",
            "conférence", "lecture dirigée", "présentation",
            "groupe de discussion", "projet de recherche",
            "rédaction professionnelle"};

    private static final String [] ORDRES_PROFFESSIONNELS = {"architectes", "géologues", "psychologues"};
    protected static final int HEURES_MAX_PAR_JOUR = 10;

    public String cheminDuFichierEntrant;
    public String cheminDuFichierSortant;

    public FormulaireEntrant formulaireEntrant;
    public FormulaireSortant formulaireSortant;
    protected String    ANNEE_MINUMUM_DU_CYCLE;
    protected String    ANNEE_MAXIMUM_DU_CYCLE;
    protected LocalDate DATE_MINIMUM_ACCEPTE;
    protected LocalDate DATE_MAXIMUM_ACCEPTE;
    protected int heuresCumulees = 0;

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
        VerificateurDePermis.numeroDePermisEstValide(this);
        validerLeCycle();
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

        return (LocalDate.parse(activite.getDate()).isAfter(DATE_MINIMUM_ACCEPTE) &&
                LocalDate.parse(activite.getDate()).isBefore(DATE_MAXIMUM_ACCEPTE));
    }

    protected void erreurDateBisextile(String date) throws IOException {
        formulaireSortant.ajouterErreur("L'année " + date.split("-")[0] + " n'est pas une" +
                " année bisextile, le 29 février n'est pas une date valide. Veuillez entrer seulement des dates" +
                " valides.");
        formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
        System.exit(0);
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

    public int calculerHeuresCours(ArrayList<Activite> listeDesActivites){
        int heuresCours = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("cours") ){
                heuresCours = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresCours + activite.getHeures();
            }
        }
        return heuresCours;
    }

    public int calculerHeuresAtelier(ArrayList<Activite> listeDesActivites){
        int heuresAtelier = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("atelier") ){
                heuresAtelier = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresAtelier + activite.getHeures();
            }
        }
        return heuresAtelier;
    }
    public int calculerHeuresSeminaire(ArrayList<Activite> listeDesActivites){
        int heuresSeminaire = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("séminaire") ){
                heuresSeminaire = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresSeminaire + activite.getHeures();
            }
        }
        return heuresSeminaire;
    }
    public int calculerHeuresColloque(ArrayList<Activite> listeDesActivites){
        int heuresColloque = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("colloque") ){
                heuresColloque = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresColloque + activite.getHeures();
            }
        }
        return heuresColloque;
    }
    public int calculerHeuresConference(ArrayList<Activite> listeDesActivites){
        int heuresConference = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("conférence") ){
                heuresConference = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresConference + activite.getHeures();
            }
        }
        return heuresConference;
    }
    public int calculerHeuresLectureDirige(ArrayList<Activite> listeDesActivites){
        int heuresLectureDirige = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("lecture dirigée") ){
                heuresLectureDirige = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresLectureDirige + activite.getHeures();
            }
        }
        return heuresLectureDirige;
    }
    public int calculerHeuresPresentation(ArrayList<Activite> listeDesActivites){
        int heuresPresentation = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("présentation") ){
                heuresPresentation = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresPresentation + activite.getHeures();
            }
        }
        return heuresPresentation;
    }
    public int calculerHeuresGroupeDeDiscussion(ArrayList<Activite> listeDesActivites){
        int heuresGroupeDeDiscussion = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("groupe de discussion") ){
                heuresGroupeDeDiscussion = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresGroupeDeDiscussion + activite.getHeures();
            }
        }
        return heuresGroupeDeDiscussion;
    }
    public int calculerHeuresProjetDeRecherche(ArrayList<Activite> listeDesActivites){
        int heuresProjetDeRecherche = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("projet de recherche") ){
                heuresProjetDeRecherche = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : heuresProjetDeRecherche + activite.getHeures();
            }
        }
        return heuresProjetDeRecherche;
    }
    public int calculerHeuresRedactionProfessionnelle(ArrayList<Activite> listeDesActivites){
        int RedactionProfessionnelle = 0;
        for( Activite activite : listeDesActivites){
            if ( activite.getCategorie().equalsIgnoreCase("rédaction professionnelle") ){
                RedactionProfessionnelle = activite.getHeures() > HEURES_MAX_PAR_JOUR ?
                        inserrerErreurHeureJournalieres(activite) : RedactionProfessionnelle + activite.getHeures();
            }
        }
        return RedactionProfessionnelle;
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

    protected ArrayList<Activite> creerListeDActivitesValides() throws IOException {

        ArrayList<Activite> listeActivite = validerToutesLesCategoriesDesActivites(formulaireEntrant.getAllActivite());
        validerToutesLesDatesDesActivites(listeActivite);
        validerToutesLesHeuresDesActivites(listeActivite);

        return listeActivite;
    }

    /**
     * @param activite
     */
    protected int inserrerErreurHeureJournalieres(Activite activite) {
        if (activite.getHeures() > HEURES_MAX_PAR_JOUR) {
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " dépasse la limite de 10 heures)");
        }
        return Math.min(HEURES_MAX_PAR_JOUR, activite.getHeures()); // Limiter à 10
    }


    /**
     * @param fichierDeSortie
     * @throws Exception
     */
    protected void finValidation(String fichierDeSortie) throws IOException {
        formulaireSortant.ecrireLesResultatAuFichier(fichierDeSortie);
    }
}