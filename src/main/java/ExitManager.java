/**
 * Cette classe gère les sorties du programme, notamment les terminaisons contrôlées.
 */
public class ExitManager {

    /**
     * Interface fonctionnelle pour définir un gestionnaire de sortie personnalisé.
     */
    @FunctionalInterface
    public interface ExitHandler {
        void exit(int status);
    }

    private ExitHandler exitHandler;
    /**
     * Constructeur par défaut utilisant le gestionnaire System.exit.
     */
    public ExitManager() {
        this.exitHandler = System::exit;
    }
    /**
     * Constructeur avec gestionnaire personnalisé.
     *
     * @param exitHandler une implémentation personnalisée de gestion de sortie
     */
    public ExitManager(ExitHandler exitHandler) {
        this.exitHandler = exitHandler;
    }

    /**
     * elle s'occupe de gerer les sorties dans le system
     *
     * @param status The exit status code.
     */
    public void terminate(int status) {
        exitHandler.exit(status);
    }
}
