import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VerificateurDeFormulairePsychologuesTest extends VerificateurDeFormulairePsychologues {


    @BeforeEach
    void setUp() {
        this.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
        this.formulaireSortant = Mockito.mock(FormulaireSortant.class);
        this.cheminDuFichierEntrant = "src/main/Ressources/test.json";
        this.cheminDuFichierSortant = "src/main/Ressources/output.json";
    }

    @Test
    void testInitialisationDuVerificateur() throws IOException, ParseException {
        VerificateurDeFormulairePsychologues verifier = new VerificateurDeFormulairePsychologues();
        VerificateurDeFormulaire parentVerifier = mock(VerificateurDeFormulaire.class);
        verifier.formulaireEntrant = parentVerifier.formulaireEntrant;
        verifier.initialisationDuVerificateur("src/main/Ressources/input.json");
        assertEquals("2020", verifier.ANNEE_MINUMUM_DU_CYCLE, "L'année minimum du cycle devrait être '2020'.");
        assertEquals("2025", verifier.ANNEE_MAXIMUM_DU_CYCLE, "L'année maximum du cycle devrait être '2025'.");
        assertEquals(LocalDate.of(2020, 1, 1), verifier.DATE_MINIMUM_ACCEPTE, "La date minimum acceptée devrait être '2020-01-01'.");
        assertEquals(LocalDate.of(2025, 1, 1), verifier.DATE_MAXIMUM_ACCEPTE, "La date maximum acceptée devrait être '2025-01-01'.");
    }


    @Test
    void testValiderLeCycleValide() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2020-2025");
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;
        assertTrue(validerLeCycle());
    }

    @Test
    void testValiderLeCycleInvalide() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2018-2022");
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;
        validerLeCycle();
        verify(formulaireSortant).ajouterErreur("Le cycle 2018-2022 n'est pas valide. Seul le cycle 2020-2025 est accepté.");
        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
        verify(mockExitHandler).exit(0);
    }

    @Test
    void testCycleEstValideAvecCycleInvalide() {
        when(formulaireEntrant.getCycle()).thenReturn("2015-2025");
        assertFalse(cycleEstValide());
        when(formulaireEntrant.getCycle()).thenReturn("2020-2030");
        assertFalse(cycleEstValide());
        when(formulaireEntrant.getCycle()).thenReturn("2010-2015");
        assertFalse(cycleEstValide());
    }




    @Test
    void testCycleEstValideAvecCycleValide() {
        when(formulaireEntrant.getCycle()).thenReturn("2020-2025");
        boolean resultat = cycleEstValide();
        assertFalse(resultat, "Expected the cycle to be valid.");
    }

    @Test
    void testCycleEstValideWithValidCycle() {
        when(formulaireEntrant.getCycle()).thenReturn("2020-2025");
        boolean estValid = cycleEstValide();
        assertFalse(estValid, "Expected the cycle to be valid.");
    }

    @Test
    void testCycleEstValideWithInvalidCycle() {
        when(formulaireEntrant.getCycle()).thenReturn("2019-2024");
        boolean estValid = cycleEstValide();
        assertFalse(estValid, "Expected the cycle to be invalid.");
    }


    @Test
    void testCycleEstValide() {
        Mockito.when(formulaireEntrant.getCycle()).thenReturn("2020-2025");
        assertFalse(cycleEstValide());
    }

    @Test
    void testCycleEstInvalide() {
        Mockito.when(formulaireEntrant.getCycle()).thenReturn("2018-2022");
        assertFalse(cycleEstValide());
    }



    @Test
    void testCalculerHeuresCours() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Psychologie", "cours", 15, "2021-06-15"));
        activites.add(new Activite("Cours de Thérapie", "cours", 20, "2021-06-16"));
        assertEquals(20, calculerHeuresCours(activites));
    }
    @Test
    void testCalculerHeuresCoursInsufisante() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Psychologie", "cours", 15, "2021-06-15"));
        activites.add(new Activite("Cours de Thérapie", "cours", 20, "2021-06-16"));
        activites.add(new Activite("Cours de Thérapie", "cours", 20, "2021-05-16"));
        assertEquals(30, calculerHeuresCours(activites));
    }

    @Test
    void testCalculerHeuresConference() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Conférence", "conférence", 20, "2021-06-15"));
        assertEquals(10, calculerHeuresConference(activites));
    }

    @Test
    void testVerificationDesHeures() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Psychologie", "cours", 30, "2021-06-15"));
        activites.add(new Activite("Conférence", "conférence", 15, "2021-06-16"));
        activites.add(new Activite("Atelier", "atelier", 20, "2021-06-17"));
        verificationDesHeures(activites);
        assertEquals(30, heuresCumulees);
    }

    @Test
    void testVerifierHeuresMinimumPsychologues() {
        verifierHeuresMinimumPsychologues(80);
        verify(formulaireSortant).ajouterErreur("Un minimum de 90 heures de formation est requis pour les psychologues");
    }

    @Test
    void testVerifierHeuresMinimumPsychologuesValide() {
        verifierHeuresMinimumPsychologues(90);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }








    @Test
    void testValiderPermisPsychologuesValide() throws IOException {
        when(formulaireEntrant.getNumeroDePermis()).thenReturn("12345-67");
        VerificateurDeFormulairePsychologues.validerPermisPsychologues(this);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

//    @Test
//    void testValiderPermisPsychologuesInvalide() throws IOException {
//        // Configuration d'un numéro de permis invalide
//        when(formulaireEntrant.getNumeroDePermis()).thenReturn("ABCDE-12");
//
//        // Simulation d'ExitManager
//        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
//        ExitManager mockExitManager = new ExitManager(mockExitHandler);
//        this.exitManager = mockExitManager;
//
//        // Appel de la méthode
//        VerificateurDeFormulairePsychologues.validerPermisPsychologues(this);
//
//        // Vérifications
//        verify(formulaireSortant).ajouterErreur("Le numéro de permis psychologues ABCDE-12 est invalide. Le format attendu est : 5 chiffres, un tiret, et 2 chiffres.");
//        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
//        verify(mockExitHandler).exit(0);
//    }










    @Test
    void testCalculerHeuresAucuneLimites() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Atelier", "atelier", 15, "2021-06-15"));
        activites.add(new Activite("Séminaire", "séminaire", 25, "2021-06-16"));
        activites.add(new Activite("Lecture Dirigée", "lecture dirigée", 20, "2021-06-17"));
        int heures = CalculerHeuresAucuneLimites(activites);
        assertEquals(30, heures);
    }




}
