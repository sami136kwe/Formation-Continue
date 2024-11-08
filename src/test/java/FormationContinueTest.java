import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FormationContinueTest {

    private String[] fichiers;

    @BeforeEach
    void setUp() {
        fichiers = new String[2];
    }

    private boolean estValide(String[] fichiers) {
        return fichiers.length >= 2 &&
                fichiers[0] != null && !fichiers[0].isEmpty() &&
                fichiers[1] != null && !fichiers[1].isEmpty() &&
                fichiers[0].endsWith("src/main/Ressources/.json") &&
                fichiers[1].endsWith("src/main/Ressources/.json");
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
    void testMainAvecUnArgumentVide() {
        fichiers = new String[1];
        fichiers[0] = "";
        assertFalse(estValide(fichiers), "Il faut spécifier un fichier input.json et un fichier output.json");
    }
    @Test
    void testMainAvecEspacesDansLeNomDeFichier() {
        fichiers[0] = "src/main/Ressources/input file.json";
        fichiers[1] = "src/main/Ressources/output file.json";
        assertFalse(estValide(fichiers), "Les fichiers ne doivent pas contenir d'espaces dans leurs noms");
    }
    @Test
    void testMainAvecCaracteresSpeciauxDansLeNomDeFichier() {
        fichiers[0] = "src/main/Ressources/input@file!.json";
        fichiers[1] = "src/main/Ressources/output#file$.json";
        assertFalse(estValide(fichiers), "Les fichiers ne doivent pas contenir de caractères spéciaux dans leurs noms");
    }

    @Test
    void testMainAvecDeuxArgumentsValides() {
        fichiers[0] = "src/main/Ressources/input.json";
        fichiers[1] = "src/main/Ressources/output.json";
        FormationContinue formationContinue = new FormationContinue();
        assertDoesNotThrow(() -> formationContinue.main(fichiers));

    }

    @Test
    void testMainAvecFichierEntreeInvalide() {
        fichiers[0] = "src/main/Ressources/input.txt";
        fichiers[1] = "src/main/Ressources/output.json";
        assertFalse(estValide(fichiers), "Le fichier d'entrée doit être un fichier .json");
    }

    @Test
    void testMainAvecFichierSortieInvalide() {
        fichiers[0] = "src/main/Ressources/input.json";
        fichiers[1] = "src/main/Ressources/output.js";
        assertFalse(estValide(fichiers), "Le fichier de sortie doit être un fichier .json");
    }

    @Test
    void testMainAvecFichierEntreeEtSortieInvalides() {
        fichiers[0] = "src/main/Ressources/input_invalid.js";
        fichiers[1] = "src/main/Ressources/output_invalid";
        assertFalse(estValide(fichiers), "Les fichiers d'entrée et de sortie doivent être des fichiers .json");
    }
    @Test
    void testMainSansCheminRelatif() {
        fichiers[0] = "input.json";
        fichiers[1] = "output.json";
        assertFalse(estValide(fichiers), "Les fichiers doivent contenir des chemins relatifs validés");
    }

}
