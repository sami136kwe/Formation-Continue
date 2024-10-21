public class VerificateurDePermis {

    public static final int NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS = 5;

    public static boolean numeroDePermisEstValide(String numeroDePermis, FormulaireSortant sortie) {
        return (validerNumeroPermis(numeroDePermis, sortie) && estUneLettreDePermisValide(numeroDePermis, sortie) &&
                estUnNombreDePermisValide(numeroDePermis, sortie));
    }
    public static boolean validerNumeroPermis(String numeroDePermis, FormulaireSortant sortie) {
        boolean estValide = ((numeroDePermis.length() == NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS));
        if(!estValide){
            sortie.ajouterErreur("le numero de permis " + numeroDePermis + " est invalide. Un numero valide doit" +
                    "compter exactement 5 characteres.");
        }
        return estValide;
    }
    //Vérifie si la première lettre du permis est parmi les lettres permises.
    public static boolean estUneLettreDePermisValide(String numeroDePermis, FormulaireSortant sortie) {
        char[] lettresPermises = { 'A', 'T', 'M', 'K'};
        boolean estValide = Utilitaire.comparerCharEtTableau(numeroDePermis.charAt(0), lettresPermises);
        if(!estValide){
            sortie.ajouterErreur("le numero de permis " + numeroDePermis + " est invalide. Un numero valide doit" +
                    "debuter par la lettre A, T, M ou K");
        }
        return estValide;
    }
    //Vérifie si les caractères suivants sont des chiffres valides.
    public static boolean estUnNombreDePermisValide(String numeroDuPermis, FormulaireSortant sortie) {
        boolean estValide = Utilitaire.contientSeulementDesNombres(numeroDuPermis.substring(1));
        if(!estValide){
            sortie.ajouterErreur("le numero de permis " + numeroDuPermis + " est invalide. Un numero valide doit" +
                    "debuter par la lettre A, T, M ou K, suivis de 5 chiffres entre 0 et 9");
        }
        return estValide;
    }
}
