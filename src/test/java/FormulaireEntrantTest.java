import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class FormulaireEntrantTest {

    private FormulaireEntrant formulaireEntrant;
    private Path tempJsonFile;

    @BeforeEach
    void setUp() throws IOException, ParseException {
        tempJsonFile = Files.createTempFile("test_formulaire", ".json");
        JSONObject mockJsonData = new JSONObject();

        mockJsonData.put("numero_de_permis", "A1239");
        mockJsonData.put("cycle", "2018-2020");
        mockJsonData.put("heures_transferees_du_cycle_precedent", "2");
        mockJsonData.put("ordre", "architectes");
        mockJsonData.put("nom", "Lyafy");
        mockJsonData.put("prenom", "Mehdi");
        mockJsonData.put("sexe", "4");


        JSONArray activites = new JSONArray();
        for (int i = 0; i < 5; i++) {
            JSONObject activity = new JSONObject();
            activity.put("description", "Activity " + (i + 1));
            activity.put("categorie", "Category " + (i + 1));
            activity.put("heures", String.valueOf(5 + i));
            activity.put("date", "2024-02-" + String.format("%02d", i + 1));
            activites.add(activity);
        }
        mockJsonData.put("activites", activites);

        try (FileWriter writer = new FileWriter(tempJsonFile.toFile())) {
            writer.write(mockJsonData.toJSONString());
        }

        formulaireEntrant = new FormulaireEntrant();
        formulaireEntrant.formulaireEntrantInit(tempJsonFile.toString());
    }

    @Test
    void testFormulaireEntrantInitialization() {
        assertEquals("A1239", formulaireEntrant.getNumeroDePermis());
        assertEquals("2018-2020", formulaireEntrant.getCycle());
        assertEquals(2, formulaireEntrant.getheuresTransferees());
        assertEquals(5, formulaireEntrant.getNombreDactivites());
        assertEquals("architectes", formulaireEntrant.getOrdre());
        assertEquals("Lyafy", formulaireEntrant.getNom());
        assertEquals("Mehdi", formulaireEntrant.getPrenom());
        assertEquals(4, formulaireEntrant.getSexe());
    }

    @Test
    void testGetActivite() {
        Activite activite = formulaireEntrant.getActivite(0);
        assertNotNull(activite);
        assertEquals("Activity 1", activite.getDescription());
        assertEquals("Category 1", activite.getCategorie());
        assertEquals(5, activite.getHeures());
        assertEquals("2024-02-01", activite.getDate());
    }

    @Test
    void testGetAllActivite() {
        ArrayList<Activite> activitesList = formulaireEntrant.getAllActivite();
        assertNotNull(activitesList);
        assertEquals(5, activitesList.size());
        for (int i = 0; i < activitesList.size(); i++) {
            assertEquals("Activity " + (i + 1), activitesList.get(i).getDescription());
            assertEquals("Category " + (i + 1), activitesList.get(i).getCategorie());
            assertEquals(5 + i, activitesList.get(i).getHeures());
            assertEquals("2024-02-" + String.format("%02d", i + 1), activitesList.get(i).getDate());
        }
    }


    @Test
    void testFormulaireEntrantInitThrowsParseException() throws IOException {
        Path invalidJsonFile = Files.createTempFile("invalid_formulaire", ".json");
        try (FileWriter writer = new FileWriter(invalidJsonFile.toFile())) {
            writer.write("{ invalid json }");
        }

        FormulaireEntrant formulaireEntrant = new FormulaireEntrant();
        assertThrows(ParseException.class, () -> {
            formulaireEntrant.formulaireEntrantInit(invalidJsonFile.toString());
        });
    }

    @Test
    void testInitializeActivites() throws IOException, ParseException {
        JSONObject mockJsonData = new JSONObject();
        mockJsonData.put("numero_de_permis", "A1239");
        mockJsonData.put("cycle", "2018-2020");
        mockJsonData.put("heures_transferees_du_cycle_precedent", "2");
        mockJsonData.put("ordre", "architectes");
        mockJsonData.put("nom", "Lyafy");
        mockJsonData.put("prenom", "Mehdi");
        mockJsonData.put("sexe", "4");
        JSONArray activites = new JSONArray();
        for (int i = 0; i < 5; i++) {
            JSONObject activity = new JSONObject();
            activity.put("description", "Activity " + (i + 1));
            activity.put("categorie", "Category " + (i + 1));
            activity.put("heures", String.valueOf(5 + i));
            activity.put("date", "2024-02-" + String.format("%02d", i + 1));
            activites.add(activity);
        }
        mockJsonData.put("activites", activites);

        Path tempJsonFile = Files.createTempFile("test_activites", ".json");
        try (FileWriter writer = new FileWriter(tempJsonFile.toFile())) {
            writer.write(mockJsonData.toJSONString());
        }
        FormulaireEntrant formulaireEntrant = new FormulaireEntrant();
        formulaireEntrant.formulaireEntrantInit(tempJsonFile.toString());
        ArrayList<Activite> activitesList = formulaireEntrant.getAllActivite();
        assertEquals(5, activitesList.size());
        for (int i = 0; i < activitesList.size(); i++) {
            assertEquals("Activity " + (i + 1), activitesList.get(i).getDescription());
            assertEquals("Category " + (i + 1), activitesList.get(i).getCategorie());
            assertEquals(5 + i, activitesList.get(i).getHeures());
            assertEquals("2024-02-" + String.format("%02d", i + 1), activitesList.get(i).getDate());
        }
    }
    @Test
    void testFormulaireEntrantInitThrowsExceptionForNonArchitectsWithHeuresTransferees() throws IOException, ParseException {
        // Créer un objet JSON simulé avec un ordre différent de "architectes"
        JSONObject mockJsonData = new JSONObject();
        mockJsonData.put("numero_de_permis", "B4567");
        mockJsonData.put("cycle", "2020-2022");
        mockJsonData.put("heures_transferees_du_cycle_precedent", "3"); // Champ présent
        mockJsonData.put("ordre", "podiatres");
        mockJsonData.put("nom", "Dupont");
        mockJsonData.put("prenom", "Jean");
        mockJsonData.put("sexe", "1");
        Path tempJsonFile = Files.createTempFile("test_activites", ".json");
        try (FileWriter writer = new FileWriter(tempJsonFile.toFile())) {
            writer.write(mockJsonData.toJSONString());
        }
    }
    @Test
    void testHeuresTransfereesAbsent() throws IOException, ParseException {
        JSONObject mockJsonData = new JSONObject();
        mockJsonData.put("numero_de_permis", "A1239");
        mockJsonData.put("cycle", "2018-2020");
        mockJsonData.put("ordre", "architectes");
        mockJsonData.put("nom", "Lyafy");
        mockJsonData.put("prenom", "Mehdi");
        mockJsonData.put("sexe", "4");
        mockJsonData.put("activites", new JSONArray()); // Activités vides

        Path tempJsonFile = Files.createTempFile("test_no_heures_transferees", ".json");
        try (FileWriter writer = new FileWriter(tempJsonFile.toFile())) {
            writer.write(mockJsonData.toJSONString());
        }

        formulaireEntrant.formulaireEntrantInit(tempJsonFile.toString());
        assertEquals(0, formulaireEntrant.getheuresTransferees());
    }



    @Test
    void testFormulaireEntrantInitThrowsIllegalArgumentExceptionPourPsychologues() throws IOException {
        testFormulaireEntrantInitThrowsIllegalArgumentExceptionPourOrdre("psychologues");
    }

    @Test
    void testFormulaireEntrantInitThrowsIllegalArgumentExceptionPourGeologues() throws IOException {
        testFormulaireEntrantInitThrowsIllegalArgumentExceptionPourOrdre("géologues");
    }

    @Test
    void testFormulaireEntrantInitThrowsIllegalArgumentExceptionPourPodiatres() throws IOException {
        testFormulaireEntrantInitThrowsIllegalArgumentExceptionPourOrdre("podiatres");
    }

    private void testFormulaireEntrantInitThrowsIllegalArgumentExceptionPourOrdre(String ordre) throws IOException {
        JSONObject mockJsonData = new JSONObject();
        mockJsonData.put("numero_de_permis", "A1239");
        mockJsonData.put("cycle", "2018-2020");
        mockJsonData.put("heures_transferees_du_cycle_precedent", "2");
        mockJsonData.put("ordre", ordre); // Utiliser l'ordre passé en paramètre
        mockJsonData.put("nom", "Lyafy");
        mockJsonData.put("prenom", "Mehdi");
        mockJsonData.put("sexe", "4");

        JSONArray activites = new JSONArray();
        for (int i = 0; i < 5; i++) {
            JSONObject activity = new JSONObject();
            activity.put("description", "Activity " + (i + 1));
            activity.put("categorie", "Category " + (i + 1));
            activity.put("heures", String.valueOf(5 + i));
            activity.put("date", "2024-02-" + String.format("%02d", i + 1));
            activites.add(activity);
        }
        mockJsonData.put("activites", activites);

        Path tempJsonFile = Files.createTempFile("test_invalid_ordre_" + ordre, ".json");
        try (FileWriter writer = new FileWriter(tempJsonFile.toFile())) {
            writer.write(mockJsonData.toJSONString());
        }

        FormulaireEntrant formulaireEntrant = new FormulaireEntrant();
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            formulaireEntrant.formulaireEntrantInit(tempJsonFile.toString());
        });

        String expectedMessage = "Le champ 'heures_transferees_du_cycle_precedent' n'est valide que pour les architectes.";
        assertEquals(expectedMessage, exception.getMessage());
    }
}
