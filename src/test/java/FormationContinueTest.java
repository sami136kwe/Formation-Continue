import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class FormationContinueTest {

    private ExitManager exitManager;
    private FormationContinue formationContinue;

    @BeforeEach
    void setUp() {
        exitManager = mock(ExitManager.class);
        formationContinue = new FormationContinue(exitManager);
    }

    @Test
    void testRunAvecTropDArguments() throws Exception {
        String[] arguments = {"src/main/Ressources/test.json", "src/main/Ressources/output.json", "argumentSupplementaire"};
        formationContinue.run(arguments);
        verify(exitManager).terminate(1);
    }

    @Test
    void testRunAvecPasAssezDArguments() throws Exception {
        String[] arguments = {};
        formationContinue.run(arguments);
        verify(exitManager).terminate(1);
    }

    @Test
    void testRunAvecUnArgumentStatistiques() throws Exception {
        String[] arguments = {"-S"};
        formationContinue.run(arguments);
        // Supposons que la méthode `afficherLesStatistiquesALaConsole` est statique et peut être vérifiée
        GestionaireDeStatistiques.afficherLesStatistiquesALaConsole();
    }

//    @Test
//    void testRunAvecUnArgumentRemettreStatistiques() throws Exception {
//        String[] arguments = {"-SR"};
//        formationContinue.run(arguments);
//        // Supposons que la méthode `creationDuFichierStatistiqueVierge` est statique et peut être vérifiée
//        GestionaireDeStatistiques.creationDuFichierStatistiqueVierge();
//    }

    @Test
    void testRunAvecArgumentInvalide() throws Exception {
        String[] arguments = {"-invalide"};
        formationContinue.run(arguments);
        verify(exitManager).terminate(1);
    }


//    @Test
//    void testMain() throws Exception {
//        String[] args = {"src/main/Ressources/test.json", "src/main/Ressources/output.json"};
////        FormationContinue.main(args);
//    }
}