//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
//class FormationContinueTest {
//
//    private String[] fichiers;
//
//    @BeforeEach
//    void setUp() {
//        fichiers = new String[2];
//    }
//
//    private boolean estValide(String[] fichiers) {
//        return fichiers.length >= 2 &&
//                fichiers[0] != null && !fichiers[0].isEmpty() &&
//                fichiers[1] != null && !fichiers[1].isEmpty() &&
//                fichiers[0].endsWith(".json") &&
//                fichiers[1].endsWith(".json");
//    }
//
//    @Test
//    void testMainAvecZeroArgument() {
//        fichiers = new String[0];
//        assertFalse(estValide(fichiers), "Il faut spécifier un fichier input.json et un fichier output.json");
//    }
//
//    @Test
//    void testMainAvecOneArgument() {
//        fichiers = new String[1];
//        fichiers[0] = "inputFile";
//        assertFalse(estValide(fichiers), "Il faut spécifier un fichier input.json et un fichier output.json");
//    }
//
//    @Test
//    void testMainAvecUnArgumentNull() {
//        fichiers = new String[1];
//        fichiers[0] = null;
//        assertFalse(estValide(fichiers), "Il faut spécifier un fichier input.json et un fichier output.json");
//    }
//
//    @Test
//    void testMainAvecUnArgumentVide() {
//        fichiers = new String[1];
//        fichiers[0] = "";
//        assertFalse(estValide(fichiers), "Il faut spécifier un fichier input.json et un fichier output.json");
//    }
//
//    @Test
//    void testMainAvecDeuxArgumentsValides() {
//        fichiers[0] = "src/main/Ressources/test.json";
//        fichiers[1] = "src/main/Ressources/output.json";
//        FormationContinue formationContinue = new FormationContinue();
//        assertDoesNotThrow(() -> formationContinue.main(fichiers));
//    }
//
//    @Test
//    void testMainAvecFichierEntreeInvalide() {
//        fichiers[0] = "input.txt";
//        fichiers[1] = "output.json";
//        assertFalse(estValide(fichiers), "Le fichier d'entrée doit être un fichier .json");
//    }
//
//    @Test
//    void testMainAvecFichierSortieInvalide() {
//        fichiers[0] = "test.json";
//        fichiers[1] = "output.js";
//        assertFalse(estValide(fichiers), "Le fichier de sortie doit être un fichier .json");
//    }
//
//    @Test
//    void testMainAvecFichierEntreeEtSortieInvalides() {
//        fichiers[0] = "input_invalid.js";
//        fichiers[1] = "output_invalid";
//        assertFalse(estValide(fichiers), "Les fichiers d'entrée et de sortie doivent être des fichiers .json");
//    }
//
//    @Test
//    void testMainAvecPlusDeDeuxArguments() {
//        fichiers = new String[3];
//        fichiers[0] = "test.json";
//        fichiers[1] = "output.json";
//        fichiers[2] = "extra.json";
//        assertTrue(estValide(new String[]{fichiers[0], fichiers[1]}),
//                "Seuls les deux premiers fichiers devraient être validés comme valides.");
//    }
//
//    @Test
//    void testMainAvecNomsDeFichiersAvecEspaces() {
//        fichiers[0] = "input file.json";
//        fichiers[1] = "output file.json";
//        assertTrue(estValide(fichiers),
//                "Les fichiers avec des espaces dans leur nom devraient être considérés comme valides.");
//    }
//    @Test
//    void testMainAvecElementsSupplementairesDansLeTableau() {
//        fichiers = new String[]{"test.json", "output.json", "", null};
//        assertTrue(estValide(new String[]{fichiers[0], fichiers[1]}),
//                "Les éléments supplémentaires après les deux premiers fichiers devraient être ignorés.");
//    }
//
//    @Test
//    void testMainAvecCheminsRelatifsNonStandard() {
//        fichiers[0] = "../test.json";
//        fichiers[1] = "./output.json";
//        assertTrue(estValide(fichiers),
//                "Les chemins relatifs non standards devraient être considérés comme valides si les extensions sont correctes.");
//    }
//
//    @Test
//    void testMainAvecCaracteresUnicode() {
//        fichiers[0] = "entrée.json";
//        fichiers[1] = "sortie.json";
//        assertTrue(estValide(fichiers),
//                "Les fichiers avec des caractères Unicode dans le nom doivent être valides.");
//    }
//
//}
