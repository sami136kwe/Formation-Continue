import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



import static org.junit.jupiter.api.Assertions.*;

class VerificateurFormulaireArchitectesTest {

    private VerificateurFormulaireArchitectes verificateur;
    private FormulaireSortant formulaireSortant;

    @BeforeEach
    void setUp() {
        verificateur = new VerificateurFormulaireArchitectes();
        FormulaireEntrant formulaireEntrant = new FormulaireEntrant();
        formulaireSortant = new FormulaireSortant();

        // Initialisation du verificateur avec un formulaire d'entrée et un formulaire de sortie simulés
        verificateur.formulaireEntrant = formulaireEntrant;
        verificateur.formulaireSortant = formulaireSortant;
    }

    @Test
    void testInitialisationDuVerificateur_CycleInvalide() {

    }


    @Test
    void testVerificationDesHeuresActivitesPrincipales() {
    }


    @Test
    void testVerifierHeuresMinimumArchitectes_HeuresInsuffisantes() {
        verificateur.verifierHeuresMinimumArchitectes(30);
        assertTrue(formulaireSortant.erreurs.contains("Un minimum de 42 heures de formation est requis pour les architectes"));
    }

    @Test
    void testVerifierHeuresMinimumArchitectes_HeuresSuffisantes() {
        verificateur.verifierHeuresMinimumArchitectes(50);
        assertFalse(formulaireSortant.erreurs.contains("Un minimum de 42 heures de formation est requis pour les architectes"));
    }
}
