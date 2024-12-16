/**
 * Classe principale gérant l'exécution du programme de formation continue.
 */
public class FormationContinue {

    private ExitManager exitManager;
    /**
     * Constructeur pour initialiser avec un gestionnaire de sortie.
     *
     * @param exitManager le gestionnaire de sortie utilisé pour les terminaisons contrôlées
     */
    public FormationContinue(ExitManager exitManager) {
        this.exitManager = exitManager;
    }
    /**
     * Méthode principale d'exécution du programme.
     *
     * @param arguments les arguments fournis par l'utilisateur
     * @throws Exception en cas d'erreur lors du traitement des arguments ou des fichiers
     */
    public void run(String[] arguments) throws Exception {

        if (arguments.length > 2 || arguments.length < 1) {
            System.out.println("Les arguments entrée sont invalides. Veuillez spécifier un fichier entrant " +
                    "et un fichier sortant pour traiter une demande. Sinon entrez -S pour afficher les" +
                    " statistiques ou -SR pour remettre celles-ci à 0");
            exitManager.terminate(1);
            return;
        }

        else if( arguments.length == 1 ){
            switch (arguments[0]) {
                case "-S":
                    GestionaireDeStatistiques.afficherLesStatistiquesALaConsole();
                    break;
                case "-SR":
                    GestionaireDeStatistiques.creationDuFichierStatistiqueVierge();
                    break;
                default:
                    System.out.println("Les arguments entrée sont invalides. Veuillez spécifier un fichier entrant " +
                            "et un fichier sortant pour traiter une demande. Sinon entrez -S pour afficher les" +
                            " statistiques ou -SR pour remettre celles-ci à 0");
                    exitManager.terminate(1);
                    break;
            }
        }
        else {
            VerificateurDeFormulaire verificateur = Utilitaire.CreateurDeFormulaire(arguments[0], arguments[1]);
            verificateur.VerifierFormation();
            GestionaireDeStatistiques.ajustementDesStatistiquesDeclarationValide(verificateur);
        }
    }

    public static void main(String[] fichiers) throws Exception {
        ExitManager exitManager = new ExitManager();
        new FormationContinue(exitManager).run(fichiers);
    }
}