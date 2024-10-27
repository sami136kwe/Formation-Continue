import java.time.LocalDate;

public class VerificateurDeFormulaire {
    // Déclarations de constantes et variables pour les validations
    private static final LocalDate DATE_MINIMUM_ACCEPTE            =  LocalDate.of(2023,04,01);
    private static final LocalDate DATE_MAXIMUM_ACCEPTE            =  LocalDate.of(2025,04,01);
    private static final String    ANNEE_MINUMUM_DU_CYCLE          =  "2023";
    private static final String    ANNEE_MAXIMUM_DU_CYCLE          =  "2025";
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
    private static final String    ERREUR_HEURES_PRINCIPALES_BASSE =  "Un minimum de 17 heures doivent être " +
            "déclarées pour les catégories suivantes : " +
            "cours, atelier, séminaire, colloque, " +
            "conférence, lecture dirigée. Le cycle est " +
            "incomplet.";
    private static final String [] ORDRES_PROFFESSIONNELLES = {"architectes", "géologues", "psychologues"};
    private static final int HEURES_MAX_PAR_JOUR = 10;



    public FormulaireEntrant formulaireEntrant;
    public FormulaireSortant formulaireSortant;

    public int heuresCumulees = 0;

    public VerificateurDeFormulaire(){}

    public boolean valideOrdreProfessionnel(String ordre){
        boolean estValide = Utilitaire.comparerStringEtTableau(ordre,ORDRES_PROFFESSIONNELLES);
        if (!estValide){
            formulaireSortant.ajouterErreur("L'ordre professionnel '" + ordre + "'n'est pas reconnu ");
        }
        return estValide;
    }

    public void verifierHeuresJournee(Activite activite){
        if (activite.getHeures() > HEURES_MAX_PAR_JOUR){
            formulaireSortant.ajouterErreur("l'activité " + activite.getDescription() + "dépasse la limite de 10 heures.");
            activite.heures = HEURES_MAX_PAR_JOUR;
        }
    }

    public void initialisationDuVerificateur(String entree)throws Exception{
        this.formulaireEntrant = new FormulaireEntrant();
        this.formulaireEntrant.formulaireEntrantInit(entree);

        this.formulaireSortant = new FormulaireSortant();
        this.formulaireSortant.formulaireSortantInit();
    }
    // Lancer toutes les vérifications principales sur le formulaire
    protected void VerifierFormation(String entree, String fichierDeSortie)throws Exception{
        initialisationDuVerificateur(entree);

        if (!valideOrdreProfessionnel(formulaireEntrant.getOrdre())){
            return;
        }
        for (Activite activite : formulaireEntrant.getAllActivite()){
            verifierHeuresJournee(activite);
        }
        VerificateurDePermis.numeroDePermisEstValide(formulaireEntrant.getNumeroDePermis(), formulaireSortant);
        validerLeCycle(formulaireEntrant.getCycle());
        validerToutesLesCategoriesDesActivites(formulaireEntrant.getAllActivite());
        verificationDesHeuresActivitesPrincipales();
        verificateurHeuresCategoriesSecondaires();
        verificationDesHeuresTotales();
        finValidation(fichierDeSortie);
    }
    // Vérifier si le cycle est dans les dates acceptées
    public boolean validerLeCycle(String cycleAVerifier) throws Exception {
        boolean estValide = (ANNEE_MINUMUM_DU_CYCLE.equals(cycleAVerifier.split("-")[0]) &&
                ANNEE_MAXIMUM_DU_CYCLE.equals(cycleAVerifier.split("-")[1]));
        if (!estValide) {
            formulaireSortant.ajouterErreur("Le cycle " + formulaireEntrant.getCycle() + " n'est pas valide");
        }
        return (estValide);
    }
    public void verificationDesHeuresActivitesPrincipales() {
        int heuresActivitesPrincipales = calculerLesHeuresReportes(formulaireEntrant.getheuresTransferees());
        for (int i = 0; i < formulaireEntrant.getNombreDactivites(); i++) {
            if (Utilitaire.comparerStringEtTableau(formulaireEntrant.getActivite(i).getCategorie(),
                    ACTIVITES_PRINCIPALES_ACCEPTEES) && verifierDateActivite(formulaireEntrant.getActivite(i))){
                heuresActivitesPrincipales += formulaireEntrant.getActivite(i).getHeures();
            }
        }
        if (heuresActivitesPrincipales < 17) {
            formulaireSortant.ajouterErreur(ERREUR_HEURES_PRINCIPALES_BASSE);
        }
        heuresCumulees += Math.min(heuresActivitesPrincipales, 17);
    }
    // Déterminer le type d'activité en fonction de la catégorie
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
    // Verifier les heures pour chaque catégorie secondaire
    public void verificateurHeuresCategoriesSecondaires (){
        int [] heuresDesCategoriesSecondaires = new int[5];

        for (Activite activite : formulaireEntrant.getAllActivite()){
            if(verifierDateActivite(activite)) {
                heuresDesCategoriesSecondaires[activiteEstDeType(activite.getCategorie())] += activite.getHeures();
            }
        }
        validerLesActivitesSecondaires(heuresDesCategoriesSecondaires);
    }
    public boolean verifierDateActivite(Activite activite){
        boolean estValide;
        if(LocalDate.parse(activite.getDate()).isBefore(DATE_MINIMUM_ACCEPTE) ||
                LocalDate.parse(activite.getDate()).isAfter(DATE_MAXIMUM_ACCEPTE)){
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " n'est pas incluse dans le " +
                    "cycle courrant.  Elle sera ignorée.");
            estValide = false;
        }
        else{
            estValide = true;
        }
        return estValide;
    }
    public void validerToutesLesCategoriesDesActivites(Activite[] toutesLesActivite){
        for(Activite activite : toutesLesActivite){
            validerUneCategorieActivite(activite);
        }
    }
    public boolean validerUneCategorieActivite(Activite activite){
        if (!(Utilitaire.comparerStringEtTableau(activite.getCategorie(), LISTE_DES_ACTIVITEES_ACCEPTEES))) {
            formulaireSortant.ajouterErreur("L'activité " + activite.description + " est dans une catégorie non reconnue. " +
                    "Elle sera ignoree.");
            formulaireSortant.setEstComplet(false);
        }
        return Utilitaire.comparerStringEtTableau(activite.getCategorie(), LISTE_DES_ACTIVITEES_ACCEPTEES);
    }
    protected int calculerLesHeuresReportes(int heuresTransferes) {
        int heuresReportees = Math.min(heuresTransferes, 7);
        heuresReportees = Math.max(heuresReportees, 0);
        if ((heuresTransferes < 0) || (heuresTransferes > 7)) {
            insererErreurHeuresReportees(heuresTransferes);
        }
        return heuresReportees;
    }
    public void insererErreurHeuresReportees(int heuresReportees) {
        if(heuresReportees < 0){
            formulaireSortant.ajouterErreur(ERREUR_HEURES_REPORTEES_NEGATIF);
        }
        else if(heuresReportees > 7){
            formulaireSortant.ajouterErreur(ERREUR_HEURES_REPORTEES_ELEVEES);
        }
    }
    private void verificationDesHeuresTotales(){
        if(heuresCumulees < 40){
            formulaireSortant.ajouterErreur("Il manque " + (40-heuresCumulees) + " heures de formation pour " +
                    "compléter le cycle.");
        }
        formulaireSortant.setEstComplet(heuresCumulees >= 40);

    }
    protected void finValidation(String fichierDeSortie) throws Exception{
        formulaireSortant.ecrireLesResultatAuFichier(fichierDeSortie);
    }

}