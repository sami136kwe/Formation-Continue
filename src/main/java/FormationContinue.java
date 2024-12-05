public class FormationContinue {

    private ExitManager exitManager;

    public FormationContinue(ExitManager exitManager) {
        this.exitManager = exitManager;
    }

    public void run(String[] fichiers) throws Exception {
        if (fichiers.length < 2) {
            System.out.println("Les arguments entrée sont invalides. Veuillez spécifier un fichier entrant et un fichier sortant.");
            exitManager.terminate(1);
            return;
        }

        VerificateurDeFormulaire verificateur = Utilitaire.CreateurDeFormulaire(fichiers[0], fichiers[1]);
        verificateur.VerifierFormation();
        GestionaireDeStatistiques.ajustementDesStatistiquesDeclarationValide(verificateur);
    }

    public static void main(String[] fichiers) throws Exception {
        ExitManager exitManager = new ExitManager();
        new FormationContinue(exitManager).run(fichiers);
    }
}