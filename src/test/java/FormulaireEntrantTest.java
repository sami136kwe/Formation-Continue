//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import org.json.simple.JSONObject;
//
//import java.io.IOException;
//import java.text.ParseException;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//class FormulaireEntrantTest {
//
//    private FormulaireEntrant formulaireEntrant;
//    private JSONObject mockJsonObject;
//
//    @BeforeEach
//    void setUp() {
//        formulaireEntrant = new FormulaireEntrant();
//        mockJsonObject = mock(JSONObject.class);
//    }
//
//    @Test
//    void testFormulaireEntrantInit() throws IOException, ParseException {
//        // Mock the static methods of LecteurDeFichierEntreeJSON
//        mockStatic(LecteurDeFichierEntreeJSON.class);
//
//        when(LecteurDeFichierEntreeJSON.initialisationDuFichierEntree(anyString())).thenReturn(mockJsonObject);
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, "numero_de_permis")).thenReturn("123456");
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, "cycle")).thenReturn("2021-2023");
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, "heures_transferees_du_cycle_precedent")).thenReturn("10");
//        when(LecteurDeFichierEntreeJSON.getNombreActivite(mockJsonObject)).thenReturn(2);
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, "ordre")).thenReturn("ordre1");
//
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, 0, "description")).thenReturn("Description 1");
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, 0, "categorie")).thenReturn("Categorie 1");
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, 0, "heures")).thenReturn("5");
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, 0, "date")).thenReturn("2021-01-01");
//
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, 1, "description")).thenReturn("Description 2");
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, 1, "categorie")).thenReturn("Categorie 2");
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, 1, "heures")).thenReturn("3");
//        when(LecteurDeFichierEntreeJSON.getAttributEntree(mockJsonObject, 1, "date")).thenReturn("2021-02-01");
//
//        // Initialize the object
//        formulaireEntrant.formulaireEntrantInit("dummyPath");
//
//        // Assertions
//        assertEquals("123456", formulaireEntrant.getNumeroDePermis());
//        assertEquals("2021-2023", formulaireEntrant.getCycle());
//        assertEquals(10, formulaireEntrant.getheuresTransferees());
//        assertEquals(2, formulaireEntrant.getNombreDactivites());
//        assertEquals("ordre1", formulaireEntrant.getOrdre());
//
//        Activite[] activites = formulaireEntrant.getAllActivite();
//        assertNotNull(activites);
//        assertEquals(2, activites.length);
//
//        assertEquals("Description 1", activites[0].description);
//        assertEquals("Categorie 1", activites[0].categorie);
//        assertEquals(5, activites[0].heures);
//        assertEquals("2021-01-01", activites[0].date);
//
//        assertEquals("Description 2", activites[1].description);
//        assertEquals("Categorie 2", activites[1].categorie);
//        assertEquals(3, activites[1].heures);
//        assertEquals("2021-02-01", activites[1].date);
//    }
//}
