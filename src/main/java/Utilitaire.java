import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.DateTimeException;

/**
 * La classe Utilitaire est une classe composé de méthode statique pouvant être utile dans diverses situations.
 */
public class Utilitaire {
    private static ExitManager exitManager = new ExitManager(); // Initialisez ExitManager par défaut

    // Méthode pour injecter un ExitManager
    public static void setExitManager(ExitManager customExitManager) {
        exitManager = customExitManager;
    }

    private static final String [] ORDRES_PROFFESSIONNELS = {"architectes", "géologues", "psychologues", "podiatres"};

    /**
     * La méthode comparerStringEtTableau vérifie si un string donné est présent dans un tableaux de strings recherchés.
     *
     * @param string le string que l'on désire vérifier.
     * @param tableauDeString un tableau de tout les strings qui sont acceptés.
     * @return vrai si le string est dans la liste, sinon retourne faux.
     */
    public static boolean comparerStringEtTableau(String string, String[] tableauDeString) {
        boolean estValide = false;

        for (int i = 0; i < tableauDeString.length; i++) {
            if (tableauDeString[i].trim().equalsIgnoreCase(string.trim())) {
                estValide = true;
            }
        }
        return estValide;
    }

    /**
     * La méthode CreateurDeFormulaire utilise l'information contenue dans un fichier .json fichierEntrant pour
     * vérifier l'ordre professionnel inscrit au formulaire de formation continue. Si le formulaire appartient
     * à un des ordres acceptés la méthode retourne un vérificateur de formulaire du bon type pour l'ordre en question.
     *
     * @param fichierEntrant un string contenant le chemin du fichier .json du formulaire qui a été fourni au programme.
     * @param fichierSortant le chemin du fichier .json qui sera créé pour les informations de sortie.
     * @return
     * @throws IOException si le fichier .json n'existe pas ou est innaccessible.
     * @throws ParseException si le fichier .json ne respecte pas le bon format.
     */
    public static VerificateurDeFormulaire CreateurDeFormulaire(String fichierEntrant, String fichierSortant)
            throws IOException, ParseException {
        FormulaireEntrant formulaireEntrant = new FormulaireEntrant();
        formulaireEntrant.formulaireEntrantInit(fichierEntrant);

        valideOrdreProfessionnel(formulaireEntrant, fichierSortant);
        VerificateurDeFormulaire verificateurCree = assignerOrdreFormulaire(formulaireEntrant.getOrdre());

        verificateurCree.cheminDuFichierEntrant = fichierEntrant;
        verificateurCree.cheminDuFichierSortant = fichierSortant;

        return verificateurCree;
    }


    public static boolean valideOrdreProfessionnel(FormulaireEntrant formulaireEntrant, String fichierSortant) throws IOException, ParseException {
        if(!Utilitaire.comparerStringEtTableau(formulaireEntrant.getOrdre(), ORDRES_PROFFESSIONNELS)){
            ordreNonValide(fichierSortant, formulaireEntrant.getOrdre());
        }
        return Utilitaire.comparerStringEtTableau(formulaireEntrant.getOrdre(), ORDRES_PROFFESSIONNELS);
    }

    protected static void ordreNonValide(String fichierSortant, String ordre) throws IOException {
        FormulaireSortant formulaireSortant = new FormulaireSortant();
        formulaireSortant.formulaireSortantInit();
        formulaireSortant.ajouterErreur("L'ordre professionnel '" + ordre + "'n'est pas reconnu. Seul les architectes" +
                ", les géologues, les psychologues et les podiatres sont acceptés ");
        formulaireSortant.ecrireLesResultatAuFichier(fichierSortant);
//        ExitManager exitManager = new ExitManager();
        exitManager.terminate(0);
    }

    public static VerificateurDeFormulaire assignerOrdreFormulaire(String ordreATraiter){
        VerificateurDeFormulaire verificateurDeFormulaire = null;
        switch (ordreATraiter) {
            case "architectes":
                verificateurDeFormulaire = new VerificateurFormulaireArchitectes();
                break;
            case "géologues":
                verificateurDeFormulaire = new VerificateurDeFormulaireGeologues();
                break;
            case "psychologues":
                verificateurDeFormulaire = new VerificateurDeFormulairePsychologues();
                break;
            case "podiatres":
                verificateurDeFormulaire = new VerificateurDeFormulairePodiatres();
                break;
        }
        return verificateurDeFormulaire;
    }


    /**
     * La méthode comparerCharEtTableau vérifie si un charactère donné se retrouve dans un tableau de charactères
     * recherchés.
     *
     * @param charPourVerification le charactère que l'on désire vérifier.
     * @param tableauDeChar le tableau de charactère dans lequel on désire vérifier si le charactère est présent.
     * @return vrai si le charactère est dans le tableau, sinon retourne faux.
     */
    public static boolean comparerCharEtTableau(char charPourVerification, char[] tableauDeChar) {
        boolean estValide = false;
        for (char c : tableauDeChar) {
            if (charPourVerification == c) {
                estValide = true;
            }
        }
        return estValide;
    }

    /**
     * La méthode charEstUnNombre vérifie si un charactère donné est bien un chiffres contenu entre 0 à 9.
     *
     * @param charPourVerification le charactère que l'on désire vérifier.
     * @return vrai si le charactère est un chiffre contenu entre 0 et 9, sinon retourne faux.
     */
    public static boolean charEstUnNombre(char charPourVerification){
        return ((charPourVerification >= (char)48) && (charPourVerification <= (char)57));
    }

    /**
     * La méthode contientSeulementDesNombres vérifie si un String ne contient que des chiffres contenu entre 0 à 9.
     *
     * @param stringEnEntree le String que l'on désire vérifier.
     * @return @return vrai si le String ne contient que des chiffre contenu entre 0 et 9, sinon retourne faux.
     */
    public static boolean contientSeulementDesNombres(String stringEnEntree) {
        boolean estValide = true;
        for (int i = 0; i < stringEnEntree.length(); i++) {
            estValide = estValide && charEstUnNombre(stringEnEntree.charAt(i));;
        }
        return estValide;
    }
}
