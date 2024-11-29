//import java.io.IOException;
//
//public class VerificateurDePermis {
//
//    public static final int NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS = 5;
//
//    public static boolean numeroDePermisEstValide(VerificateurDeFormulaire verificateur) throws IOException {
//        boolean estValide = false;
//        if ((validerNumeroPermis(verificateur) && estUneLettreDePermisValide(verificateur) &&
//                estUnNombreDePermisValide(verificateur))){
//            estValide = true;
//        }
//        return estValide;
//    }
//
//    public static boolean validerNumeroPermis(VerificateurDeFormulaire verificateur) throws IOException {
//        String numeroDePermis = verificateur.formulaireEntrant.getNumeroDePermis();
//        boolean estValide = ((numeroDePermis.length() == NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS));
//        if(!estValide){
//            verificateur.formulaireSortant.ajouterErreur("le numero de permis " + numeroDePermis + " est invalide. " +
//                    "Un numero valide doit compter exactement 5 characteres.");
//            verificateur.formulaireSortant.ecrireLesResultatAuFichier(verificateur.cheminDuFichierSortant);
//            System.exit(0);
//        }
//        return estValide;
//    }
//
//    public static boolean estUneLettreDePermisValide(VerificateurDeFormulaire verificateur) throws IOException {
//        char[] lettresPermises = { 'A', 'R', 'S', 'Z'};
//        String numeroDePermis = verificateur.formulaireEntrant.getNumeroDePermis();
//        boolean estValide = Utilitaire.comparerCharEtTableau(numeroDePermis.charAt(0), lettresPermises);
//        if(!estValide){
//            verificateur.formulaireSortant.ajouterErreur("le numero de permis " + numeroDePermis + " est invalide. " +
//                    "Un numero valide doit debuter par la lettre A, R, S ou Z");
//            verificateur.formulaireSortant.ecrireLesResultatAuFichier(verificateur.cheminDuFichierSortant);
//            System.exit(0);
//        }
//        return estValide;
//    }
//    //Vérifie si les caractères suivants sont des chiffres valides.
//    public static boolean estUnNombreDePermisValide(VerificateurDeFormulaire verificateur) throws IOException {
//        String numeroDePermis = verificateur.formulaireEntrant.getNumeroDePermis();
//        boolean estValide = Utilitaire.contientSeulementDesNombres(numeroDePermis.substring(1));
//        if(!estValide){
//            verificateur.formulaireSortant.ajouterErreur("le numero de permis " + numeroDePermis + " est invalide. " +
//                    "Un numero valide doit debuter par la lettre A, R, S ou Z, suivis de 4 chiffres entre 0 et 9");
//            verificateur.formulaireSortant.ecrireLesResultatAuFichier(verificateur.cheminDuFichierSortant);
//            System.exit(0);
//        }
//        return estValide;
//    }
//
//
//}
