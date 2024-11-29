public class FormationContinue {

    public static void main(String[] fichiers) throws Exception {
        ExitManager exitManager = new ExitManager();

        if (fichiers.length < 2) {
            System.out.println("Les arguments entrée sont invalides. Veuillez spécifier un fichier entrant et un fichier sortant.");
            exitManager.terminate(1); // Delegate exit handling to ExitManager
        }

        VerificateurDeFormulaire verificateur = Utilitaire.CreateurDeFormulaire(fichiers[0], fichiers[1]);
        verificateur.VerifierFormation();
    }
}
