import java.io.IOException;

/**
 * La classe VerificateurDePermis vérifie que le numéro de permis inscrit au formulaire de formation continue est un
 * numéro de permis valide.
 */
public class VerificateurDePermis {

    public static final int NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS = 5;

    /**
     * La méthode numeroDePermisEstValide Valide le numéro de permis entier.
     *
     * @param verificateur une instance de vérificateur de formulaire contenant le dossier en cours d'analyse.
     * @return vrai si le numéro est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    public static boolean numeroDePermisEstValide(VerificateurDeFormulaire verificateur) throws IOException {
        boolean estValide = false;
        if ((validerNumeroPermis(verificateur) && estUneLettreDePermisValide(verificateur) &&
                estUnNombreDePermisValide(verificateur))){
            estValide = true;
        }
        return estValide;
    }

    /**
     * La méthode validerNumeroPermis vérifie si le permis contient bien exactement 5 charactères
     *
     * @param verificateur une instance de vérificateur de formulaire contenant le dossier en cours d'analyse.
     * @return vrai si le numéro est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    public static boolean validerNumeroPermis(VerificateurDeFormulaire verificateur) throws IOException {
        String numeroDePermis = verificateur.formulaireEntrant.getNumeroDePermis();
        boolean estValide = ((numeroDePermis.length() == NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS));
        if(!estValide){
            verificateur.formulaireSortant.ajouterErreur("le numero de permis " + numeroDePermis + " est invalide. " +
                                                         "Un numero valide doit compter exactement 5 characteres.");
            verificateur.formulaireSortant.ecrireLesResultatAuFichier(verificateur.cheminDuFichierSortant);
            System.exit(0);
        }
        return estValide;
    }

    /**
     * La méthode validerNumeroPermis vérifie si la premiere lettre du permis est bien un des charactères permis.
     *
     * @param verificateur une instance de vérificateur de formulaire contenant le dossier en cours d'analyse.
     * @return vrai si le numéro est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    public static boolean estUneLettreDePermisValide(VerificateurDeFormulaire verificateur) throws IOException {
        char[] lettresPermises = { 'A', 'R', 'S', 'Z'};
        String numeroDePermis = verificateur.formulaireEntrant.getNumeroDePermis();
        boolean estValide = Utilitaire.comparerCharEtTableau(numeroDePermis.charAt(0), lettresPermises);
        if(!estValide){
            verificateur.formulaireSortant.ajouterErreur("le numero de permis " + numeroDePermis + " est invalide. " +
                                                         "Un numero valide doit debuter par la lettre A, R, S ou Z");
            verificateur.formulaireSortant.ecrireLesResultatAuFichier(verificateur.cheminDuFichierSortant);
            System.exit(0);
        }
        return estValide;
    }


    /**
     * La méthode validerNumeroPermis vérifie si les 4 derniers charactères du permis sont bien des chiffre de 0 a 9.
     *
     * @param verificateur une instance de vérificateur de formulaire contenant le dossier en cours d'analyse.
     * @return vrai si le numéro est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    public static boolean estUnNombreDePermisValide(VerificateurDeFormulaire verificateur) throws IOException {
        String numeroDePermis = verificateur.formulaireEntrant.getNumeroDePermis();
        boolean estValide = Utilitaire.contientSeulementDesNombres(numeroDePermis.substring(1));
        if(!estValide){
            verificateur.formulaireSortant.ajouterErreur("le numero de permis " + numeroDePermis + " est invalide. " +
                    "Un numero valide doit debuter par la lettre A, R, S ou Z, suivis de 4 chiffres entre 0 et 9");
            verificateur.formulaireSortant.ecrireLesResultatAuFichier(verificateur.cheminDuFichierSortant);
            System.exit(0);
        }
        return estValide;
    }
}
