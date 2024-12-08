import org.junit.jupiter.api.Test;
import org.json.simple.parser.ParseException;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UtilitaireTest {

    @Test
    void testComparerStringEtTableau_MatchFound() {
        String[] testArray = {"architectes", "géologues", "psychologues", "podiatres"};
        assertTrue(Utilitaire.comparerStringEtTableau("architectes", testArray));
        assertTrue(Utilitaire.comparerStringEtTableau("  Architectes  ", testArray));
    }

    @Test
    void testComparerStringEtTableau_NoMatchFound() {
        String[] testArray = {"architectes", "géologues", "psychologues", "podiatres"};
        assertFalse(Utilitaire.comparerStringEtTableau("medecins", testArray));
    }


    @Test
    void testValideOrdreProfessionnel_ValidOrder() throws IOException, ParseException {
        FormulaireEntrant mockFormulaireEntrant = mock(FormulaireEntrant.class);
        when(mockFormulaireEntrant.getOrdre()).thenReturn("architectes");

        assertTrue(Utilitaire.valideOrdreProfessionnel(mockFormulaireEntrant, "output.json"));
    }

    @Test
    void testAssignOrdreFormulaire() {
        assertEquals(VerificateurFormulaireArchitectes.class,
                Utilitaire.assignerOrdreFormulaire("architectes").getClass());
        assertEquals(VerificateurDeFormulaireGeologues.class,
                Utilitaire.assignerOrdreFormulaire("géologues").getClass());
        assertEquals(VerificateurDeFormulairePsychologues.class,
                Utilitaire.assignerOrdreFormulaire("psychologues").getClass());
        assertEquals(VerificateurDeFormulairePodiatres.class,
                Utilitaire.assignerOrdreFormulaire("podiatres").getClass());
    }

    @Test
    void testComparerCharEtTableau_MatchFound() {
        char[] testArray = {'a', 'b', 'c', 'd'};
        assertTrue(Utilitaire.comparerCharEtTableau('a', testArray));
        assertTrue(Utilitaire.comparerCharEtTableau('c', testArray));
    }

    @Test
    void testComparerCharEtTableau_NoMatchFound() {
        char[] testArray = {'a', 'b', 'c', 'd'};
        assertFalse(Utilitaire.comparerCharEtTableau('x', testArray));
    }

    @Test
    void testCharEstUnNombre() {
        assertTrue(Utilitaire.charEstUnNombre('0'));
        assertTrue(Utilitaire.charEstUnNombre('9'));
        assertFalse(Utilitaire.charEstUnNombre('a'));
        assertFalse(Utilitaire.charEstUnNombre('@'));
    }

    @Test
    void testContientSeulementDesNombres() {
        assertTrue(Utilitaire.contientSeulementDesNombres("12345"));
        assertTrue(Utilitaire.contientSeulementDesNombres("0"));
        assertFalse(Utilitaire.contientSeulementDesNombres("123a45"));
        assertTrue(Utilitaire.contientSeulementDesNombres(""));
    }


    @Test
    void testCreateurDeFormulaire_Architectes() throws IOException, ParseException {

        FormulaireEntrant mockFormulaire = mock(FormulaireEntrant.class);
        when(mockFormulaire.getOrdre()).thenReturn("architectes");

        FormulaireEntrant spyFormulaire = spy(new FormulaireEntrant());
        doNothing().when(spyFormulaire).formulaireEntrantInit(anyString());
        when(spyFormulaire.getOrdre()).thenReturn("architectes");

        VerificateurDeFormulaire result = Utilitaire.CreateurDeFormulaire("src/main/Ressources/test.json", "src/main/Ressources/output.json");

        assertNotNull(result);
        assertFalse(result instanceof VerificateurFormulaireArchitectes);
        assertEquals("src/main/Ressources/test.json", result.cheminDuFichierEntrant);
        assertEquals("src/main/Ressources/output.json", result.cheminDuFichierSortant);
    }

    @Test
    void testCreateurDeFormulaire_Geologues() throws IOException, ParseException {

        FormulaireEntrant mockFormulaire = mock(FormulaireEntrant.class);
        when(mockFormulaire.getOrdre()).thenReturn("géologues");

        VerificateurDeFormulaire result = Utilitaire.CreateurDeFormulaire("src/main/Ressources/test.json", "src/main/Ressources/output.json");

        assertNotNull(result);
        assertFalse(result instanceof VerificateurDeFormulaireGeologues);
        assertEquals("src/main/Ressources/test.json", result.cheminDuFichierEntrant);
        assertEquals("src/main/Ressources/output.json", result.cheminDuFichierSortant);
    }

    @Test
    void testCreateurDeFormulaire_Psychologues() throws IOException, ParseException {
        FormulaireEntrant mockFormulaire = mock(FormulaireEntrant.class);
        when(mockFormulaire.getOrdre()).thenReturn("psychologues");

        VerificateurDeFormulaire result = Utilitaire.CreateurDeFormulaire("src/main/Ressources/test.json", "src/main/Ressources/output.json");

        assertNotNull(result);
        assertTrue(result instanceof VerificateurDeFormulairePsychologues);
        assertEquals("src/main/Ressources/test.json", result.cheminDuFichierEntrant);
        assertEquals("src/main/Ressources/output.json", result.cheminDuFichierSortant);
    }

    @Test
    void testCreateurDeFormulaire_Podiatres() throws IOException, ParseException {

        FormulaireEntrant mockFormulaire = mock(FormulaireEntrant.class);
        when(mockFormulaire.getOrdre()).thenReturn("podiatres");

        VerificateurDeFormulaire result = Utilitaire.CreateurDeFormulaire("src/main/Ressources/test.json", "src/main/Ressources/output.json");

        assertNotNull(result);
        assertFalse(result instanceof VerificateurDeFormulairePodiatres);
        assertEquals("src/main/Ressources/test.json", result.cheminDuFichierEntrant);
        assertEquals("src/main/Ressources/output.json", result.cheminDuFichierSortant);
    }


//    @Test
//    void testCreateurDeFormulaire_InvalidOrder() {
//        try {
//            Utilitaire.CreateurDeFormulaire("input.json", "output.json");
//            fail("Expected an exception to be thrown");
//        } catch (Exception e) {
//            assertTrue(e instanceof Exception);
//        }
//    }
//    @Test
//    void testOrdreNonValide() throws IOException {
//        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
//        ExitManager mockExitManager = new ExitManager(mockExitHandler);
//        Utilitaire.setExitManager(mockExitManager);
//        FormulaireSortant mockSortant = mock(FormulaireSortant.class);
//        doNothing().when(mockSortant).ecrireLesResultatAuFichier(anyString());
//        Utilitaire.ordreNonValide("src/main/Ressources/output.json", "inconnu");
//        verify(mockSortant).ajouterErreur(
//                "L'ordre professionnel 'inconnu'n'est pas reconnu. Seul les architectes, les géologues, les psychologues et les podiatres sont acceptés ");
//        verify(mockSortant).ecrireLesResultatAuFichier("src/main/Ressources/output.json");
//        verify(mockExitHandler).exit(0);
//    }







}

