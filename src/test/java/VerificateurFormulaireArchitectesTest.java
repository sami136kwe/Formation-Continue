import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VerificateurFormulaireArchitectesTest extends VerificateurFormulaireArchitectes {

    @BeforeEach
    void setUp() {
        this.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
        this.formulaireSortant = Mockito.mock(FormulaireSortant.class);
        this.cheminDuFichierEntrant = "src/main/Ressources/test.json";
        this.cheminDuFichierSortant = "src/main/Ressources/output.json";
    }

    @Test
    void testValiderLeCycleValide() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2023-2025");
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;

        assertTrue(validerLeCycle());
        verify(formulaireSortant, never()).ajouterErreur(anyString());
        verify(mockExitHandler, never()).exit(0);
    }
    @Test
    void testValiderLeCycle_Valide2018_2020() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2018-2020");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;

        assertTrue(validerLeCycle());
        verify(formulaireSortant, never()).ajouterErreur(anyString());
        verify(mockExitHandler, never()).exit(0);
    }

    @Test
    void testValiderLeCycle_Valide2020_2022() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2020-2022");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;

        assertTrue(validerLeCycle());
        verify(formulaireSortant, never()).ajouterErreur(anyString());
        verify(mockExitHandler, never()).exit(0);
    }

    @Test
    void testValiderLeCycle_Valide2023_2025() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2023-2025");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;

        assertTrue(validerLeCycle());
        verify(formulaireSortant, never()).ajouterErreur(anyString());
        verify(mockExitHandler, never()).exit(0);
    }



    @Test
    void testValiderLeCycleInvalide() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2019-2021");
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;

        validerLeCycle();
        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
        verify(mockExitHandler).exit(0);
    }

    @Test
    void testCycleEstValide() {
        Mockito.when(formulaireEntrant.getCycle()).thenReturn("2020-2022");
        assertFalse(cycleEstValide());
    }

    @Test
    void testCycleEstInvalide() {
        Mockito.when(formulaireEntrant.getCycle()).thenReturn("2019-2021");
        assertFalse(cycleEstValide());
    }

    @Test
    void testEstUneDateValide() throws IOException {
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2023, 4, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2025, 4, 1);

        Activite activite = new Activite("Cours d'architecture", "cours", 5, "2023-06-15");
        assertTrue(estUneDateValide(activite));
    }

    @Test
    void testEstUneDateInvalide() throws IOException {
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2023, 4, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2025, 4, 1);

        Activite activite = new Activite("Cours d'architecture", "cours", 5, "2026-06-15");
        assertFalse(estUneDateValide(activite));
    }

    @Test
    void testCalculerHeuresCours() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours d'architecture", "cours", 5, "2023-06-15"));
        activites.add(new Activite("Cours de design", "cours", 8, "2023-06-16"));
        assertEquals(13, calculerHeuresCours(activites));
    }



    @Test
    void testVerifierHeuresMinimumArchitectes_40Heures_Cycle2023_2025() throws IOException {
        // Set the cycle to "2023-2025"
        when(formulaireEntrant.getCycle()).thenReturn("2023-2025");

        // Call the method with 40 hours
        verifierHeuresMinimumArchitectes(40);

        // Verify that no error is added since 40 is the minimum for this cycle
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testVerifierHeuresMinimumArchitectes_InsufficientHours_2018_2020() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2018-2020");
        int heuresCumulees = 30; // Less than required
        verifierHeuresMinimumArchitectes(heuresCumulees);
        verify(formulaireSortant).ajouterErreur("Il manque 12 heures au total pour atteindre les 40 heures requises pour le cycle 2018-2020.");
    }



    @Test
    void testVerifierHeuresMinimumArchitectes_InsufficientHours_2020_2022() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2020-2022");
        int heuresCumulees = 30; // Less than required
        verifierHeuresMinimumArchitectes(heuresCumulees);
        verify(formulaireSortant).ajouterErreur("Il manque 12 heures au total pour atteindre les 40 heures requises pour le cycle 2020-2022.");
    }



    @Test
    void testVerifierHeuresMinimumArchitectes_InsufficientHours_2023_2025() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2023-2025");
        int heuresCumulees = 30; // Less than required
        verifierHeuresMinimumArchitectes(heuresCumulees);
        verify(formulaireSortant).ajouterErreur("Il manque 10 heures au total pour atteindre les 40 heures requises pour le cycle 2023-2025.");
    }

    @Test
    void testVerifierHeuresMinimumArchitectes_SufficientHours_2023_2025() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2023-2025");
        int heuresCumulees = 40; // Exactly required
        verifierHeuresMinimumArchitectes(heuresCumulees);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }


    @Test
    void testVerifierHeuresMinimumArchitectes_42Heures_Cycle2018_2020() throws IOException {
        // Set the cycle to "2018-2020"
        when(formulaireEntrant.getCycle()).thenReturn("2018-2020");

        // Call the method with 42 hours
        verifierHeuresMinimumArchitectes(42);

        // Verify that no error is added since 42 meets the minimum requirement
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testVerifierHeuresMinimumArchitectes_42Heures_Cycle2023_2025() throws IOException {
        // Set the cycle to "2023-2025"
        when(formulaireEntrant.getCycle()).thenReturn("2023-2025");

        // Call the method with 42 hours
        verifierHeuresMinimumArchitectes(42);

        // Verify that no error is added since 42 exceeds the minimum requirement
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }
    @Test
    void testCalculerHeuresAvecMinimum() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours d'architecture", "cours", 22, "2023-06-15"));
        activites.add(new Activite("Projet de recherche", "projet de recherche", 5, "2023-06-16"));
        int heuresCumulees = CalculerHeuresAvecMinimum(activites);
        assertEquals(10, heuresCumulees);
    }

    @Test
    void testHeuresAvecMinimumAtteint_EnDessousDuMinimum() {
        int heures = 10;
        boolean result = heuresAvecMinimumAtteint(heures);
        assertFalse(result);
        verify(formulaireSortant).ajouterErreur(
                "Un minimum de 17 heures doivent être déclarées pour les catégories suivantes : cours, atelier, séminaire, colloque, conférence, lecture dirigée. Le cycle est incomplet seulement " + heures + " ont été inscrite."
        );
    }

    @Test
    void testHeuresAvecMinimumAtteint_AuMinimum() {
        int heures = 17;
        boolean result = heuresAvecMinimumAtteint(heures);
        assertFalse(result);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testHeuresAvecMinimumAtteint_SuperieurAuMinimum() {
        int heures = 20;
        boolean result = heuresAvecMinimumAtteint(heures);
        assertTrue(result);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testCalculerHeuresPresentation() {
        ArrayList<Activite> activites = new ArrayList<>();
        Activite activite = new Activite("Présentation", "presentation", 12, "2023-06-15");
        activites.add(activite);

        int heures = calculerHeuresPresentation(activites);
        assertEquals(0, heures);
    }

    @Test
    void testCalculerHeuresGroupeDeDiscussion() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Discussion", "groupe de discussion", 15, "2023-06-15"));

        int heures = calculerHeuresGroupeDeDiscussion(activites);
        assertEquals(10, heures);
    }

    @Test
    void testCalculerHeuresProjetDeRecherche() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Recherche", "projet de recherche", 30, "2023-06-15"));

        int heures = calculerHeuresProjetDeRecherche(activites);
        assertEquals(10, heures);
    }

    @Test
    void testCalculerHeuresRedactionProfessionnelle() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Rédaction", "redaction professionnelle", 18, "2023-06-15"));

        int heures = calculerHeuresRedactionProfessionnelle(activites);
        assertEquals(0, heures);
    }

    @Test
    void testCalculelesHeuresAvecMaximum() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Présentation", "presentation", 12, "2023-06-15"));
        activites.add(new Activite("Discussion", "groupe de discussion", 15, "2023-06-15"));
        activites.add(new Activite("Recherche", "projet de recherche", 30, "2023-06-15"));
        activites.add(new Activite("Rédaction", "redaction professionnelle", 18, "2023-06-15"));

        int heures = CalculelesHeuresAvecMaximum(activites);
        assertEquals(20, heures);

    }

//    @Test
//    void testVerificationDesHeures() throws IOException {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Cours", "cours", 10, "2023-06-15"));
//        activites.add(new Activite("Discussion", "groupe de discussion", 5, "2023-06-16"));
//        activites.add(new Activite("Recherche", "projet de recherche", 5, "2023-06-17"));
//
//        when(formulaireEntrant.getheuresTransferees()).thenReturn(5);
//
//        verificationDesHeures(activites);
//        assertEquals(25, heuresCumulees);
//        verify(formulaireSortant).ajouterErreur("Il manque " + 7 + " heures au total pour atteindre le minimum requis de 17 heures pour la liste des 6 catégories(cours, atelier, séminaire, colloque, conférence, lecture dirigée)");
//        verify(formulaireSortant).ajouterErreur("Il manque " + 17 + " heures de formation pour atteindre le minimum requis de 42 heures pour les architectes.");
//
//    }


    @Test
    void testVerificationDesHeures_SansErreur() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours", "cours", 20, "2023-06-14"));
        activites.add(new Activite("Discussion", "groupe de discussion", 10, "2023-06-15"));
        activites.add(new Activite("Recherche", "projet de recherche", 15, "2023-06-17"));
        activites.add(new Activite("Recherche", "projet de recherche", 15, "2023-06-16"));
        activites.add(new Activite("Recherche", "projet de recherche", 3, "2023-06-19"));
        when(formulaireEntrant.getheuresTransferees()).thenReturn(5);
        verificationDesHeures(activites);
        assertTrue(heuresCumulees >= 42);

    }

    @Test
    void testValiderNumeroPermisArchitectesValide() throws IOException {
        when(formulaireEntrant.getNumeroDePermis()).thenReturn("A1234");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;

        VerificateurFormulaireArchitectes.PermisValideArchitectes(this);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
        verify(mockExitHandler, never()).exit(0);
    }
    @Test
    void testInsererErreurHeuresReportees_Negatif() {
        int heuresReportees = -1;
        insererErreurHeuresReportees(heuresReportees);
        verify(formulaireSortant).ajouterErreur(ERREUR_HEURES_REPORTEES_NEGATIF);
    }

    @Test
    void testInsererErreurHeuresReportees_Elevees() {
        int heuresReportees = 10;
        insererErreurHeuresReportees(heuresReportees);
        verify(formulaireSortant).ajouterErreur(ERREUR_HEURES_REPORTEES_ELEVEES);
    }

    @Test
    void testInsererErreurHeuresReportees_Zero() {
        int heuresReportees = 0;
        insererErreurHeuresReportees(heuresReportees);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testInsererErreurHeuresReportees_Entre1Et7() {
        for (int heuresReportees = 1; heuresReportees <= 7; heuresReportees++) {
            insererErreurHeuresReportees(heuresReportees);
            verify(formulaireSortant, never()).ajouterErreur(anyString());
        }
    }

//    @Test
//    void testValiderNumeroPermisArchitectesInvalide() throws IOException {
//        when(formulaireEntrant.getNumeroDePermis()).thenReturn("B1234");
//
//        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
//        ExitManager mockExitManager = new ExitManager(mockExitHandler);
//        this.exitManager = mockExitManager;
//
//        VerificateurFormulaireArchitectes.PermisValideArchitectes(this);
//        verify(formulaireSortant).ajouterErreur("Le numéro de permis architectes B1234 est invalide. Un numéro valide doit commencer par la lettre A ou T, suivie de 4 chiffres.");
//        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
//        verify(mockExitHandler).exit(0);
//    }



}

