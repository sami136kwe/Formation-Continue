import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FormationContinueTest {

    private String[] fichiers;

    @BeforeEach
    void setUp() {
        fichiers = new String[2];
    }
    @AfterEach
    void tearDown (){
        fichiers = null;

    }

    private boolean estValide(String[] fichiers) {
        return fichiers.length >= 2 &&
                fichiers[0] != null && !fichiers[0].isEmpty() &&
                fichiers[1] != null && !fichiers[1].isEmpty() &&
                fichiers[0].endsWith(".json") &&
                fichiers[1].endsWith(".json");
    }

    @Test
    void testMainAvecZeroArgument() {
        fichiers = new String[0];
        assertFalse(estValide(fichiers), "Il faut spécifier un fichier input.json et un fichier output.json");
    }

    @Test
    void testMainAvecOneArgument() {
        fichiers = new String[1];
        fichiers[0] = "inputFile";
        assertFalse(estValide(fichiers), "Il faut spécifier un fichier input.json et un fichier output.json");
    }

    @Test
    void testMainAvecUnArgumentNull() {
        fichiers = new String[1];
        fichiers[0] = null;
        assertFalse(estValide(fichiers), "Il faut spécifier un fichier input.json et un fichier output.json");
    }

    @Test
    void testMainAvecUnArgumentVide() {
        fichiers = new String[1];
        fichiers[0] = "";
        assertFalse(estValide(fichiers), "Il faut spécifier un fichier input.json et un fichier output.json");
    }

    @Test
    void testMainAvecDeuxArgumentsValides() {
        fichiers[0] = "input.json";
        fichiers[1] = "output.json";
        FormationContinue formationContinue = new FormationContinue();
        assertDoesNotThrow(() -> formationContinue.main(fichiers));

    }

    @Test
    void testMainAvecFichierEntreeInvalide() {
        fichiers[0] = "input.txt";
        fichiers[1] = "output.json";
        assertFalse(estValide(fichiers), "Le fichier d'entrée doit être un fichier .json");
    }

    @Test
    void testMainAvecFichierSortieInvalide() {
        fichiers[0] = "input.json";
        fichiers[1] = "output.js";
        assertFalse(estValide(fichiers), "Le fichier de sortie doit être un fichier .json");
    }

    @Test
    void testMainAvecFichierEntreeEtSortieInvalides() {
        fichiers[0] = "input_invalid.js";
        fichiers[1] = "output_invalid";
        assertFalse(estValide(fichiers), "Les fichiers d'entrée et de sortie doivent être des fichiers .json");
    }
}
