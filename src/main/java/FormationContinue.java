public class FormationContinue {

    public static void main(String[] fichiers) throws Exception {
        if (fichiers.length < 2) {
            System.out.println("Les arguments entree sont invalides. Veuillez specifier un fichier entrant et un" +
                               "fichier sortant.");
            System.exit(1);
        }
        VerificateurDeFormulaire verificateur = new VerificateurDeFormulaire();

        verificateur.VerifierFormation(fichiers[0], fichiers[1]);

    }
}