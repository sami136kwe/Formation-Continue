//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
//class VerificateurDeFormulairePsychologuesTest {
//
//    private VerificateurDeFormulairePsychologues verificateur;
//    private FormulaireSortant formulaireSortant;
//
//    @BeforeEach
//    void setUp() throws Exception {
//        verificateur = new VerificateurDeFormulairePsychologues();
//        FormulaireEntrant formulaireEntrant = new FormulaireEntrant();
//        formulaireSortant = new FormulaireSortant();
//
//        // Initialiser les objets pour le test
//        formulaireEntrant.formulaireEntrantInit("src/main/Ressources/input.json");
//        verificateur.formulaireEntrant = formulaireEntrant;
//        verificateur.formulaireSortant = formulaireSortant;
//        verificateur.initialisationDuVerificateur("src/main/Ressources/input.json");
//    }
//
//    @Test
//    void initialisationDuVerificateur() {
//        assertNotNull(verificateur);
//        assertEquals("2020", verificateur.ANNEE_MINUMUM_DU_CYCLE);
//        assertEquals("2025", verificateur.ANNEE_MAXIMUM_DU_CYCLE);
//    }
//
//    @Test
//    void comptabiliserHeuresTotalesDeActivite() throws Exception {
//        Activite activite = new Activite("Formation", "cours", 30, "2021-06-01");
//        int heures = verificateur.comptabiliserHeuresTotalesDeActivite(activite);
//        assertEquals(30, heures);
//    }
//
//    @Test
//    void comptabiliserHeuresTotalesDeCours() throws Exception {
//        Activite activite = new Activite( "Cours sur la déontologie", "cours", 30, "2021-06-01");
//        int heures = verificateur.comptabiliserHeuresTotalesDeCours(activite);
//        assertEquals(30, heures);
//    }
//
//    @Test
//    void comptabiliserHeuresTotalesDeConference() throws Exception {
//        Activite activite = new Activite("Conférence sur le bien-être", "conférence", 10, "2021-06-01");
//        int heures = verificateur.comptabiliserHeuresTotalesDeConference(activite);
//        assertEquals(10, heures);
//    }
//
//    @Test
//    void verificationDesHeures() throws Exception {
//        verificateur.verificationDesHeures();
//        assertTrue(formulaireSortant.erreurs.isEmpty(), "La liste d'erreurs est vide");
//        assertEquals(24, verificateur.heuresCumulees, "Le nombre total d'heures comptabilisées est incorrect.");
//
//    }
//}
