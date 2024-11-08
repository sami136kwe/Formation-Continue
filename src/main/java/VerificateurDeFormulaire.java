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

    /**
     * La méthode validerLeCycle est utilisé dans les classes enfants pour valider le cycle de formation
     * avec les critères individuelles de chaque ordre professionnel.
     *
     * @return vrai si le cycle est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    protected abstract boolean validerLeCycle() throws IOException;

    /**
     * La méthode cycleEstValide vérifie si le cycle inscrit au formulaire de formation continue est un cycle accepté.
     *
     * @return vrai si le cycle est valide, sinon retourne faux.
     */
    protected boolean cycleEstValide(){
        return (ANNEE_MINUMUM_DU_CYCLE.equals(formulaireEntrant.getCycle().split("-")[0]) &&
                ANNEE_MAXIMUM_DU_CYCLE.equals(formulaireEntrant.getCycle().split("-")[1]));
    }

    /**
     * La méthode estUneDateValide vérifie si une activité inscrite au formulaire s'est bien dérouler à l'intérieur
     * du cycle traité.
     *
     * @param activite l'activité à vérifier.
     * @return vrai si l'activité s'est dérouler a une date valide, sinon retourne faux.
     */
    protected boolean estUneDateValide(Activite activite) throws IOException, DateTimeException {

        estBisextileEtValide(activite.getDate());

        return (LocalDate.parse(activite.getDate()).isAfter(DATE_MINIMUM_ACCEPTE) &&
                LocalDate.parse(activite.getDate()).isBefore(DATE_MAXIMUM_ACCEPTE));
    }

    /**
     * La méthode erreurDateBisextile inscrit une erreur au dossier et termine le programme si une date inscrite
     * au formulaire tombe un 29 février lors d'une année non-bisextile.
     *
     * @param date la date de l'activité à vérifier.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    protected void erreurDateBisextile(String date) throws IOException {
        formulaireSortant.ajouterErreur("L'année " + date.split("-")[0] + " n'est pas une" +
                " année bisextile, le 29 février n'est pas une date valide. Veuillez entrer seulement des dates" +
                " valides.");
        formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
        System.exit(0);
    }

    /**
     * La méthode estBisextileEtValide vérifie si une date est une année bisextile et appel une fonction erreur si
     * la date fournie est non valide.
     *
     * @param date la date à vérifier.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    protected void estBisextileEtValide(String date) throws IOException {
        try{
            LocalDate.parse(date).isLeapYear();
        }
        catch(DateTimeException e){
            erreurDateBisextile(date);
        }
    }

    /**
     * La méthode verificationDesHeures est la méthode principale pour évaluer les heures de formation continue
     * et vérifier si les exigences sont atteintes. Chaque ordre utilise son propre @Override de cette méthode.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    public abstract void verificationDesHeures(ArrayList<Activite> listeDesActivites) throws IOException;

    /**
     * La méthode calculerHeuresCours vérifie les activités de cours inscrite au dossier et totalise la somme des
     * heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de cours pour le cycle.
     */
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

    /**
     * La méthode calculerHeuresAtelier vérifie les activités de atelier inscrite au dossier et totalise la somme des
     * heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de atelier pour le cycle.
     */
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

    /**
     * La méthode calculerHeuresSeminaire vérifie les activités de séminaire inscrite au dossier et totalise la somme des
     * heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de séminaire pour le cycle.
     */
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

    /**
     * La méthode calculerHeuresColloque vérifie les activités de colloque inscrite au dossier et totalise la somme des
     * heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de colloque pour le cycle.
     */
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

    /**
     * La méthode calculerHeuresConference vérifie les activités de conférence inscrite au dossier et totalise la somme des
     * heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de conférence pour le cycle.
     */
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

    /**
     * La méthode calculerHeuresLectureDirige vérifie les activités de lecture dirigée inscrite au dossier et totalise la somme
     * des heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de lecture dirigée pour le cycle.
     */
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

    /**
     * La méthode calculerHeuresPresentation vérifie les activités de présentation inscrite au dossier et totalise la somme des
     * heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de présentation pour le cycle.
     */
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

    /**
     * La méthode calculerHeuresGroupeDeDiscussion vérifie les activités de groupe de discussion inscrite au dossier et totalise la
     * somme des heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de groupe de discussion pour le cycle.
     */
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

    /**
     * La méthode calculerHeuresProjetDeRecherche vérifie les activités de projet de recherche inscrite au dossier et totalise la
     * somme des heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de projet de recherche pour le cycle.
     */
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

    /**
     * La méthode calculerHeuresRedactionProfessionnelle vérifie les activités de rédaction professionnelle inscrite au dossier et totalise
     * la somme des heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10
     * heures sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de rédaction professionnelle pour le cycle.
     */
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
     * La classe verifierDateActivite verifie si une activité inscrite au dossier se situe bien dans les dates valides
     * pour le cycle inscrit au dossier.
     *
     * @param activite l'activité dont on veut vérifier la date.
     * @return vrai si la date est valide, sinon retourne faux
     */
    public boolean verifierDateActivite(Activite activite) throws IOException {
        if(!estUneDateValide(activite)){
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " n'est pas incluse dans le " +
                    "cycle courrant.  Elle sera ignorée.");
        }
        return estUneDateValide(activite);
    }

    /**
     * La méthode validerToutesLesCategoriesDesActivites vérifie la liste d'activité pour des activités. Pour chaque
     * activité qui n'est pas d'un type reconnu, elle retire cette activité de la liste des activitées traitées et
     * ajoute un message d'erreur au dossier sortant.
     *
     * @param toutesLesActivite la liste de toutes activités se trouvant au dossier.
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
     * La méthode validerToutesLesDatesDesActivites vérifie la liste d'activité pour des activités. Pour chaque
     * activité qui n'est pas a une date valide, elle retire cette activité de la liste des activitées traitées et
     * ajoute un message d'erreur au dossier sortant.
     *
     * @param toutesLesActivite la liste de toutes activités se trouvant au dossier.
     */
    public ArrayList<Activite> validerToutesLesDatesDesActivites(ArrayList<Activite> toutesLesActivite) throws IOException {
        for(int i = 0; i < toutesLesActivite.size() ; i++){
            if(!verifierDateActivite(toutesLesActivite.get(i))){
                toutesLesActivite.remove(i);
            }
        }
        return toutesLesActivite;
    }

    /**
     * La méthode verifierHeureActivite vérifie si une activité a un nombre négatif d'heure. Dans une telle situation
     * un message d'erreur est inscrit au dossier.
     *
     * @param activite l'activité dont on désire vérifier les heures.
     * @return vrai si l'activité contient un nombre d'heures valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    public boolean verifierHeureActivite(Activite activite) throws IOException {
        if(activite.getHeures() < 1){
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " a un nombre négatif d'heures " +
                    "Elle sera ignorée.");
        }
        return estUneDateValide(activite);
    }

    /**
     * La méthode validerToutesLesHeuresDesActivites vérifie toutes les activités inscrites au dossier pour valider
     * des nombre d'heures positifs. Si une activité continent un nombre d'heure négatif, elle est retirer de la
     * liste des activités qui seront traitées et un message d'erreur est inscrit au dossier sortant.
     *
     * @param toutesLesActivite la liste des activités à vérifier
     * @return la liste des activités une fois les activitées fautive retiré.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    protected ArrayList<Activite> validerToutesLesHeuresDesActivites(ArrayList<Activite> toutesLesActivite) throws IOException {
        for(int i = 0; i < toutesLesActivite.size() ; i++){
            if(!verifierHeureActivite(toutesLesActivite.get(i))){
                toutesLesActivite.remove(i);
            }
        }
        return toutesLesActivite;
    }

    /**
     * La méthode validerUneCategorieActivite vérifie que une activité fait partie de la liste des activitées
     * acceptés. Si elle n'est pas valide, un message d'erreur est inscrit au dossier.
     *
     * @param activite l'activité à vérifier.
     * @return vrai si l'activité est valide, faux sinon.
     */
    public boolean validerUneCategorieActivite(Activite activite){
        if (!(Utilitaire.comparerStringEtTableau(activite.getCategorie(), LISTE_DES_ACTIVITEES_ACCEPTEES))) {
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " est dans une catégorie" +
                    " non reconnue. Elle sera ignoree.");
        }
        return Utilitaire.comparerStringEtTableau(activite.getCategorie(), LISTE_DES_ACTIVITEES_ACCEPTEES);
    }

    /**
     * LA méthode creerListeDActivitesValides vérifie toutes les activités inscrites au formulaire de formation
     * continue et crée une liste d'activité contenant seulement les activite de type, date et nombre d'heures valide.
     *
     * @return la liste d'activité valide une fois créé
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    protected ArrayList<Activite> creerListeDActivitesValides() throws IOException {

        ArrayList<Activite> listeActivite = validerToutesLesCategoriesDesActivites(formulaireEntrant.getAllActivite());
        validerToutesLesDatesDesActivites(listeActivite);
        validerToutesLesHeuresDesActivites(listeActivite);

        return listeActivite;
    }

    /**
     * La méthode inserrerErreurHeureJournalieres inscrit un message d'erreur au dossier et retourne le minimum entre
     * le nombre d'heure par jour permis et le nombre d'heure de l'activité.
     *
     * @param activite l'activité que l'on veut vérifier.
     */
    protected int inserrerErreurHeureJournalieres(Activite activite) {
        formulaireSortant.ajouterErreur("L'activité " + activite.description + " dépasse la limite de 10 heures)");
        return Math.min(HEURES_MAX_PAR_JOUR, activite.getHeures());
    }

    /**
     * La méthode finValidation lance la séquence finale de méthode qui inscrirons les evaluations se trouvant dans
     * le formulaire sortant pour qu'il soit envoyer dans un fichier .json sur le disque.
     *
     * @param fichierDeSortie le chemin du fichier .json qui sera créé pour les informations de sortie.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    protected void finValidation(String fichierDeSortie) throws IOException {
        formulaireSortant.ecrireLesResultatAuFichier(fichierDeSortie);
    }
}