public class ExitManager {


    @FunctionalInterface
    public interface ExitHandler {
        void exit(int status);
    }

    private ExitHandler exitHandler;

    public ExitManager() {
        this.exitHandler = System::exit;
    }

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
