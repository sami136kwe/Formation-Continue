import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class LecteurDeFichierEntreeJSONTest {
    private final String testInputFile = "tester_input.json";
    private JSONObject jsonObject;

    @BeforeEach
    void setUp() throws Exception {
        jsonObject = new JSONObject();
        jsonObject.put("nom", "Exemple");
        jsonObject.put("age", 25);
        JSONArray activites = new JSONArray();
        JSONObject activite1 = new JSONObject();
        activite1.put("nom", "Tennis");
        activite1.put("duree", "2 heures");
        activites.add(activite1);
        jsonObject.put("activites", activites);
        try (FileWriter file = new FileWriter(testInputFile)) {
            file.write(jsonObject.toString());
        }
    }

    @AfterEach
    void tearDown() {
        File inputFile = new File(testInputFile);
        if (inputFile.exists()) inputFile.delete();
    }

    @Test
    void getAttributEntree() {
        assertEquals("Exemple", LecteurDeFichierEntreeJSON.getAttributEntree(jsonObject, "nom"));
        assertEquals("25", LecteurDeFichierEntreeJSON.getAttributEntree(jsonObject, "age"));
    }

    @Test
    void testGetAttributEntree() {
        String activite = LecteurDeFichierEntreeJSON.getAttributEntree(jsonObject, 0, "nom");
        assertEquals("Tennis", activite, "L'activité à l'index 0 doit être 'Tennis'.");
    }

    @Test
    void getNombreActivite() {
        assertEquals(1, LecteurDeFichierEntreeJSON.getNombreActivite(jsonObject));
    }

        @Test
        void getAttributEntree_ValidKey() {
            assertEquals("Exemple", LecteurDeFichierEntreeJSON.getAttributEntree(jsonObject, "nom"));
            assertEquals("25", LecteurDeFichierEntreeJSON.getAttributEntree(jsonObject, "age"));
        }


        @Test
        void testGetAttributEntree_ValidIndex() {
            String activite = LecteurDeFichierEntreeJSON.getAttributEntree(jsonObject, 0, "nom");
            assertEquals("Tennis", activite, "L'activité à l'index 0 doit être 'Tennis'.");
        }

        @Test
        void testGetAttributEntree_InvalidIndex() {
            assertThrows(IndexOutOfBoundsException.class, () -> {
                LecteurDeFichierEntreeJSON.getAttributEntree(jsonObject, 1, "nom");
            });
        }



        @Test
        void initialisationDuFichierEntree_ValidFile() throws IOException, ParseException {
            JSONObject result = LecteurDeFichierEntreeJSON.initialisationDuFichierEntree(testInputFile);
            assertNotNull(result);
            assertEquals("Exemple", result.get("nom"));
        }


        @Test
        void initialisationDuFichierEntree_ParseException() throws IOException {

            String malformedFile = "malformed_input.json";
            try (FileWriter file = new FileWriter(malformedFile)) {
                file.write("{nom: 'Exemple', age: 25");
            }
            assertThrows(ParseException.class, () -> {
                LecteurDeFichierEntreeJSON.initialisationDuFichierEntree(malformedFile);
            });
        }

    // to do
//         catch(FileNotFoundException e) {
//            System.out.println("Input file not found. Please enter a valid JSON file.");
//            System.exit(0);
//        }
//     catch(IOException e) {
//            System.out.println("Error reading file. Please enter a valid JSON file.");
//            throw e;
//        }
    }
