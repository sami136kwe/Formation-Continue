import org.json.simple.parser.ParseException;
import java.io.IOException;

/**
 * Une classe passe partout de méthode utiles pour utilisation générales
 */
public class Utilitaire {

    /**
     * @param string le string qu'on désire vérifier
     * @param tableauDeString le tableau de string dans lequel on va chercher le string à vérifier
     * @return true si le string est trouvé dans la liste, sinon false est retourné
     */
    public static boolean comparerStringEtTableau(String string, String[] tableauDeString) {
        boolean estValide = false;

        for (int i = 0; i < tableauDeString.length; i++) {
            if (tableauDeString[i].equalsIgnoreCase(string)) {
                estValide = true;
            }
        }
        return estValide;
    }

    /**
     * @param fichierEntrant chemin du fichier JSON sur le disque dans lequel on lira les informations
     * @param fichierSortant chemin du fichier JSON sortant dans lequel on écrira les informations
     * @return
     * @throws IOException si un des fichiers ou chemin entré est inexistant ou inaccessible
     * @throws ParseException si le fichier entré ne respecte pas le format JSON ou est illisible pour quelconque
     *                        raison
     */
    public static VerificateurDeFormulaire CreateurDeFormulaire(String fichierEntrant, String fichierSortant) throws IOException, ParseException {

        VerificateurDeFormulaire verificateurCree = null;

        if ( estUnDossierarchitectes(fichierEntrant) ) {

            verificateurCree = new VerificateurFormulaireArchitectes();
        }

        else if ( estUnDossiergeologues() ) {

//            verificateurCree = new VerificateurDeFormulaireGeologues();
        }

        else if ( estUnDossierpsychologues(fichierEntrant) ) {

            verificateurCree = new VerificateurDeFormulairePsychologues();
        }

        verificateurCree.cheminDuFichierEntrant = fichierEntrant;
        verificateurCree.cheminDuFichierSortant = fichierSortant;

        return verificateurCree;
    }

    /**
     * @param fichierEntrant chemin du fichier JSON sur le disque dans lequel on lira les informations
     * @return true si l'ordre inscrit au fomulaire est ''Architectes'' sans considéré les majuscules, sinon
     *         retourne faux
     * @throws IOException si le fichier est inaccessible ou inexistant au chemin inscrit
     * @throws ParseException si le fichier ne respecte pas le bon format
     */
    protected static boolean estUnDossierarchitectes(String fichierEntrant) throws IOException, ParseException {
        FormulaireEntrant formulaireEntrant = new FormulaireEntrant();
        formulaireEntrant.formulaireEntrantInit(fichierEntrant);
        return formulaireEntrant.getOrdre().equalsIgnoreCase("Architectes".trim());
    }


    protected static boolean estUnDossiergeologues(){

        return false;
    }

    /**
     * @param fichierEntrant chemin du fichier JSON sur le disque dans lequel on lira les informations
     * @return true si l'ordre inscrit au fomulaire est ''Psychologues'' sans considéré les majuscules, sinon
     *         retourne faux
     * @throws IOException si le fichier est inaccessible ou inexistant au chemin inscrit
     * @throws ParseException si le fichier ne respecte pas le bon format
     */
    protected static boolean estUnDossierpsychologues(String fichierEntrant) throws IOException, ParseException {
        FormulaireEntrant formulaireEntrant = new FormulaireEntrant();
        formulaireEntrant.formulaireEntrantInit(fichierEntrant);
        return formulaireEntrant.getOrdre().equalsIgnoreCase("Psychologues");
    }

    /**
     * La méthode comparerCharEtTableau a pour but de comparer un caractère  pour valider si il se trouve dans un
     * tableau de charactères valides.
     * @param character le charactère qu'on désire comparer
     * @param tableauDeChar le tableau dans lequel on recherche le charactère
     * @return vrai si le charactère est dans le tableau et faux si il ne l'est pas
     */
    public static boolean comparerCharEtTableau(char character, char[] tableauDeChar) {
        boolean estValide = false;
        for (char c : tableauDeChar) {
            if (character == c) {
                estValide = true;
            }
        }
        return estValide;
    }


    /**
     * Vérifie si un caractère est un chiffre entre '0' et '9'.
     * @param charPourVerification le charactère qu'on désire vérifier
     * @return vrai si le charactère est un chiffre entre 0 et 9, sinon retourne faux
     */
    public static boolean charEstUnNombre(char charPourVerification){
        return ((charPourVerification >= (char)48) && (charPourVerification <= (char)57));
    }


    /**
     * Vérifie si une chaîne de caractères contient uniquement des chiffres entre '0' et '9'.
     * @param stringEnEntree la chaine de charactères qu'on désire vérifier
     * @return vrai si la chaine ne conditne que des chiffres entre 0 et 9, sinon retourne faux
     */
    public static boolean contientSeulementDesNombres(String stringEnEntree) {
        boolean estValide = true;
        for (int i = 0; i < stringEnEntree.length(); i++) {
            estValide = estValide && charEstUnNombre(stringEnEntree.charAt(i));;
        }
        return estValide;
    }

}
