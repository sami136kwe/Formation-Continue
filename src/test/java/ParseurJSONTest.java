import org.json.JSONObject;
import org.json.simple.JSONArray;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ParseurJSONTest {

    private ParseurJSON parseurJSON;
    private final String testInputFile = "tester_input.json";
    private final String testOutputFile = "tester_output.json";


    @BeforeEach
    void setUp() throws Exception {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("nom", "Exemple");
        jsonObject.put("age", 25);
        // Ajouter une liste d'activités
        JSONArray activites = new JSONArray();
        JSONObject activite1 = new JSONObject();
        activite1.put("nom", "Tennis");
        activite1.put("duree", "2 heures");
        activites.add(activite1);
        jsonObject.put("activites", activites);

        // Sauvegarder le fichier JSON pour les tests
        try (FileWriter file = new FileWriter(testInputFile)) {
            file.write(jsonObject.toString());
        }
        // Initialiser l'objet ParseurJSON
        parseurJSON = new ParseurJSON();

    }

    @AfterEach
    void tearDown() {
        // Supprimer les fichiers de test après chaque test
        File inputFile = new File(testInputFile);
        File outputFile = new File(testOutputFile);
        if (inputFile.exists()) inputFile.delete();
        if (outputFile.exists()) outputFile.delete();
    }

    @Test
    void initializeJSON() {
        assertDoesNotThrow(() -> {
            parseurJSON.initializeJSON(testInputFile, testOutputFile);
        });
    }

    @Test
    void getFichierEntree() throws Exception {
        parseurJSON.initializeJSON(testInputFile, testOutputFile);
        assertNotNull(parseurJSON.getFichierEntree());
    }

    @Test
    void getAttributEntree() throws Exception{
        parseurJSON.initializeJSON(testInputFile, testOutputFile);
        assertEquals("Exemple", parseurJSON.getAttributEntree("nom"));
        assertEquals("25", parseurJSON.getAttributEntree("age"));
    }

    @Test
    void testGetAttributEntree() throws Exception{
        parseurJSON.initializeJSON(testInputFile, testOutputFile);
        String activite = parseurJSON.getAttributEntree("activites", 0, "nom");
        assertEquals("Tennis", activite, "L'activité à l'index 0 doit être 'Tennis'.");
    }

    @Test
    void getNombreActivite() throws Exception{
        parseurJSON.initializeJSON(testInputFile, testOutputFile);
        assertEquals(1, parseurJSON.getNombreActivite());
    }

    @Test
    void sauvegarderFicherResultat() throws Exception{
        parseurJSON.initializeJSON(testInputFile, testOutputFile);
        parseurJSON.dossierEstComplet(true);
        parseurJSON.sauvegarderFicherResultat();

        // Vérifie que le fichier de sortie existe après l'appel à sauvegarderFicherResultat
        File outputFile = new File(testOutputFile);
        assertTrue(outputFile.exists());
    }

    @Test
    void insererErreur() throws Exception {
        parseurJSON.initializeJSON(testInputFile, testOutputFile);
        parseurJSON.insererErreur("Erreur de test");
        org.json.simple.JSONArray erreurs = (org.json.simple.JSONArray) parseurJSON.jsonOutput.get("erreurs");
        assertTrue(erreurs.contains("Erreur de test"));
    }

    @Test
    void dossierEstComplet() throws Exception{
        parseurJSON.initializeJSON(testInputFile, testOutputFile);
        parseurJSON.dossierEstComplet(true);
        assertTrue((Boolean) parseurJSON.jsonOutput.get("complet"));
    }
    @Test
    void afficherResultats() throws Exception{
        parseurJSON.initializeJSON(testInputFile, testOutputFile);
        parseurJSON.dossierEstComplet(true);
        parseurJSON.insererErreur("Erreur de Tests");
        parseurJSON.afficherResultats();
        assertTrue((Boolean) parseurJSON.jsonOutput.get("complet"));
    }
}