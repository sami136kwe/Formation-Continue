import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.json.simple.JSONArray;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;


class FormulaireEntrantTest {

    private FormulaireEntrant formulaireEntrant;
    private Path tempJsonFile;

    @BeforeEach
    void setUp() throws IOException, ParseException {
        // Create a temporary JSON file with mock data
        tempJsonFile = Files.createTempFile("test_formulaire", ".json");

        // JSON structure with mock data
        JSONObject mockJsonData = new JSONObject();
        mockJsonData.put("numero_de_permis", "A2345");
        mockJsonData.put("cycle", "2022-2024");
        mockJsonData.put("heures_transferees_du_cycle_precedent", "10");
        mockJsonData.put("ordre", "SomeOrdre");

        // Array of mock activities
        JSONArray activites = new JSONArray();
        for (int i = 0; i < 2; i++) {
            JSONObject activity = new JSONObject();
            activity.put("description", "Description " + i);
            activity.put("categorie", "Categorie " + i);
            activity.put("heures", String.valueOf(5 + i));
            activity.put("date", "2024-01-0" + (i + 1));
            activites.add(activity);
        }
        mockJsonData.put("activites", activites);

        // Write the mock data to the temporary file
        try (FileWriter writer = new FileWriter(tempJsonFile.toFile())) {
            writer.write(mockJsonData.toJSONString());
        }

        // Initialize FormulaireEntrant using the temporary JSON file path
        formulaireEntrant = new FormulaireEntrant();
        formulaireEntrant.formulaireEntrantInit(tempJsonFile.toString());
    }

    @Test
    void testFormulaireEntrantInitialization() {
        assertEquals("A2345", formulaireEntrant.getNumeroDePermis());
        assertEquals("2022-2024", formulaireEntrant.getCycle());
        assertEquals(10, formulaireEntrant.getheuresTransferees());
        assertEquals(2, formulaireEntrant.getNombreDactivites());
        assertEquals("SomeOrdre", formulaireEntrant.getOrdre());
    }

    @Test
    void testGetActivite() {
        Activite activite = formulaireEntrant.getActivite(0);
        assertNotNull(activite);
        assertEquals("Description 0", activite.getDescription());
        assertEquals("Categorie 0", activite.getCategorie());
        assertEquals(5, activite.getHeures());
        assertEquals("2024-01-01", activite.getDate());
    }

    @Test
    void testGetAllActivite() {
        // Récupérer la liste d'activités à partir de FormulaireEntrant
        ArrayList<Activite> activitesList = formulaireEntrant.getAllActivite();

        // Convertir ArrayList en tableau
        Activite[] activites = new Activite[activitesList.size()];
        activites = activitesList.toArray(activites);

        assertNotNull(activites);
        assertEquals(2, activites.length);

        // Vérifier les détails de chaque activité
        for (int i = 0; i < activites.length; i++) {
            assertEquals("Description " + i, activites[i].getDescription());
            assertEquals("Categorie " + i, activites[i].getCategorie());
            assertEquals(5 + i, activites[i].getHeures());
            assertEquals("2024-01-0" + (i + 1), activites[i].getDate());
        }
    }
}
