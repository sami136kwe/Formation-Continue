import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class UtilitaireTest {

    private static Path tempFileArchitectes;
    private static Path tempFileGeologues;
    private static Path tempFilePsychologues;

    @BeforeAll
    static void setUp() throws IOException {
        // Create temporary JSON files with different "ordre" values
        tempFileArchitectes = createTempJsonFile("Architectes");
        tempFileGeologues = createTempJsonFile("Géologues");
        tempFilePsychologues = createTempJsonFile("Psychologues");
    }

    @Test
    void comparerStringEtTableau_STRING() {
        String[] tableauDeString = {"string1", "string2", "string3"};
        assertTrue(Utilitaire.comparerStringEtTableau("string2", tableauDeString));
    }

    @Test
    void comparerStringEtTableau_StringNonExitent() {
        String[] tableauDeString = {"string1", "string2", "string3"};
        assertFalse(Utilitaire.comparerStringEtTableau("string4", tableauDeString));
    }

    @Test
    void comparerStringEtTableau_TableauVide() {
        String[] tableauDeString = {};
        assertFalse(Utilitaire.comparerStringEtTableau("string1", tableauDeString));
    }



    @Test
    void comparerCharEtTableau_Char() {
        char[] lettre = {'a', 'b', 'c'};
        assertTrue(Utilitaire.comparerCharEtTableau('c', lettre));
    }

    @Test
    void comparerCharEtTableau_CharNonExistent() {
        char[] lettre = {'a', 'b', 'c'};
        assertFalse(Utilitaire.comparerCharEtTableau('d', lettre));
    }

    @Test
    void comparerCharEtTableau_TableauVide() {
        char[] lettre = {};
        assertFalse(Utilitaire.comparerCharEtTableau('a', lettre));
    }



    @Test
    void charEstUnNombre_Chiffre() {
        assertTrue(Utilitaire.charEstUnNombre('5'));
    }

    @Test
    void charEstUnNombre_PasChiffre() {
        assertFalse(Utilitaire.charEstUnNombre('%'));
    }



    @Test
    void contientSeulementDesNombres_ChaineChiffre() {
        assertTrue(Utilitaire.contientSeulementDesNombres("12345"));
    }

    @Test
    void contientSeulementDesNombres_ChaineChiffreChar() {
        assertFalse(Utilitaire.contientSeulementDesNombres("123abc"));
    }

    @Test
    void contientSeulementDesNombres_ChaineVide() {
        assertTrue(Utilitaire.contientSeulementDesNombres(""));

    }


    private static Path createTempJsonFile(String ordreValue) throws IOException {
        Path tempFile = Files.createTempFile("test_formulaire", ".json");
        JSONObject mockJsonData = new JSONObject();
        mockJsonData.put("ordre", ordreValue);

        try (FileWriter writer = new FileWriter(tempFile.toFile())) {
            writer.write(mockJsonData.toJSONString());
        }
        return tempFile;
    }

    @Test
    void testComparerStringEtTableau() {
        String[] acceptedStrings = {"Architectes", "Géologues", "Psychologues"};

        assertTrue(Utilitaire.comparerStringEtTableau("Architectes", acceptedStrings));
        assertFalse(Utilitaire.comparerStringEtTableau("Médecins", acceptedStrings));
    }

    @Test
    void testCreateurDeFormulaire() throws IOException, ParseException {
        VerificateurDeFormulaire formulaireArchitectes = Utilitaire.CreateurDeFormulaire(tempFileArchitectes.toString(), "output_architectes.json");
        assertTrue(formulaireArchitectes instanceof VerificateurFormulaireArchitectes);

        VerificateurDeFormulaire formulaireGeologues = Utilitaire.CreateurDeFormulaire(tempFileGeologues.toString(), "output_geologues.json");
        assertTrue(formulaireGeologues instanceof VerificateurDeFormulaireGeologues);

        VerificateurDeFormulaire formulairePsychologues = Utilitaire.CreateurDeFormulaire(tempFilePsychologues.toString(), "output_psychologues.json");
        assertTrue(formulairePsychologues instanceof VerificateurDeFormulairePsychologues);
    }

    @Test
    void testComparerCharEtTableau() {
        char[] allowedChars = {'A', 'B', 'C', 'D'};
        assertTrue(Utilitaire.comparerCharEtTableau('A', allowedChars));
        assertFalse(Utilitaire.comparerCharEtTableau('E', allowedChars));
    }

    @Test
    void testCharEstUnNombre() {
        assertTrue(Utilitaire.charEstUnNombre('3'));
        assertFalse(Utilitaire.charEstUnNombre('a'));
    }

    @Test
    void testContientSeulementDesNombres() {
        assertTrue(Utilitaire.contientSeulementDesNombres("123456"));
        assertFalse(Utilitaire.contientSeulementDesNombres("123A56"));
    }
}
