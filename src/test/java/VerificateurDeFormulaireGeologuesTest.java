//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class VerificateurDeFormulaireGeologuesTest {
//
//    private VerificateurDeFormulaireGeologues verificateur;
//    private FormulaireEntrant formulaireEntrant;
//    private FormulaireSortant formulaireSortant;
//
//    @BeforeEach
//    public void setUp() {
//        verificateur = new VerificateurDeFormulaireGeologues();
//        formulaireEntrant = new FormulaireEntrant();
//        formulaireSortant = new FormulaireSortant();
//        verificateur.formulaireEntrant = formulaireEntrant;
//        verificateur.formulaireSortant = formulaireSortant;
//    }
//
//    @Test
//    public void testCycleInvalide() throws Exception {
//        formulaireEntrant.cycle = "2020-2023"; // Cycle invalide
//        verificateur.verificationDesHeuresActivitesPrincipales();
//        assertTrue(formulaireSortant.erreurs.contains("Le cycle 2020-2023 n'est pas valide. Seul le cycle '2021-2024' est supporté."));
//    }
//
//    @Test
//    public void testHeuresMinimales() throws Exception {
//        formulaireEntrant.cycle = "2021-2024";
//        Activite[] activites = new Activite[4];
//        activites[0] = new Activite("Cours 1", "cours", 20, "2022-01-01");
//        activites[1] = new Activite("Cours 2", "cours", 20, "2023-01-01");
//        activites[2] = new Activite("Projet de recherche 1", "projet de recherche", 3, "2022-01-01");
//        activites[3] = new Activite("Groupe de discussion 1", "groupe de discussion", 1, "2022-01-01");
//        formulaireEntrant.activites = activites;
//
//        verificateur.verificationDesHeuresActivitesPrincipales();
//        assertTrue(formulaireSortant.erreurs.isEmpty());
//    }
//
//    @Test
//    public void testHeuresMinimalesCours() throws Exception {
//        formulaireEntrant.cycle = "2021-2024";
//        Activite[] activites = new Activite[3];
//        activites[0] = new Activite("Cours 1", "cours", 15, "2022-01-01");
//        activites[1] = new Activite("Projet de recherche 1", "projet de recherche", 3, "2022-01-01");
//        activites[2] = new Activite("Groupe de discussion 1", "groupe de discussion", 1, "2022-01-01");
//        formulaireEntrant.activites = activites;
//
//        verificateur.verificationDesHeuresActivitesPrincipales();
//        assertTrue(formulaireSortant.erreurs.contains(VerificateurDeFormulaireGeologues.ERREUR_HEURES_DE_COURS_BASSE));
//    }
//
//    @Test
//    public void testHeuresMinimalesProjetRecherche() throws Exception {
//        formulaireEntrant.cycle = "2021-2024";
//        Activite[] activites = new Activite[3];
//        activites[0] = new Activite("Cours 1", "cours", 30, "2022-01-01");
//        activites[1] = new Activite("Cours 2", "cours", 20, "2023-01-01");
//        activites[2] = new Activite("Groupe de discussion 1", "groupe de discussion", 1, "2022-01-01");
//        formulaireEntrant.activites = activites;
//
//        verificateur.verificationDesHeuresActivitesPrincipales();
//        assertTrue(formulaireSortant.erreurs.contains(VerificateurDeFormulaireGeologues.ERREUR_HEURES_DE_PROJET_BASSE));
//    }
//
//    @Test
//    public void testHeuresMinimalesGroupeDiscussion() throws Exception {
//        formulaireEntrant.cycle = "2021-2024";
//        Activite[] activites = new Activite[2];
//        activites[0] = new Activite("Cours 1", "cours", 30, "2022-01-01");
//        activites[1] = new Activite("Projet de recherche", "projet de recherche", 30, "2023-01-01");
//        formulaireEntrant.activites = activites;
//
//        verificateur.verificationDesHeuresActivitesPrincipales();
//        assertTrue(formulaireSortant.erreurs.contains(VerificateurDeFormulaireGeologues.ERREUR_HEURES_DE_GROUPE_BASSE));
//    }
//
//    @Test
//    public void testHeuresMinimalesTotal() throws Exception {
//        formulaireEntrant.cycle = "2021-2024";
//        Activite[] activites = new Activite[3];
//        activites[0] = new Activite("Cours 1", "cours", 20, "2022-01-01");
//        activites[1] = new Activite("Cours 2", "cours", 20, "2023-01-01");
//        activites[2] = new Activite("Groupe de discussion 1", "groupe de discussion", 1, "2022-01-01");
//        formulaireEntrant.activites = activites;
//
//        verificateur.verificationDesHeuresActivitesPrincipales();
//        assertTrue(formulaireSortant.erreurs.contains(VerificateurDeFormulaireGeologues.ERREUR_HEURES_TOTAL_BASSE));
//    }
//
//    @Test
//    public void testActivitesHorsCycle() throws Exception {
//        formulaireEntrant.cycle = "2021-2024";
//        Activite[] activites = new Activite[2];
//        activites[0] = new Activite("Cours 1", "cours", 20, "2020-01-01");
//        activites[1] = new Activite("Cours 2", "cours", 20, "2023-01-01");
//        formulaireEntrant.activites = activites;
//
//        verificateur.verificationDesHeuresActivitesPrincipales();
//        assertTrue(formulaireSortant.erreurs.contains("Les activités doivent être effectuées entre le 1er juin 2021 et le 1er juin 2024."));
//    }
//
//    @Test
//    public void testActivitesValides() throws Exception {
//        formulaireEntrant.cycle = "2021-2024";
//        Activite[] activites = new Activite[4];
//        activites[0] = new Activite("Cours 1", "cours", 30, "2022-01-01");
//        activites[1] = new Activite("Cours 2", "cours", 30, "2023-01-01");
//        activites[2] = new Activite("Projet de recherche 1", "projet de recherche", 5, "2022-01-01");
//        activites[3] = new Activite("Groupe de discussion 1", "groupe de discussion", 1, "2022-01-01");
//        formulaireEntrant.activites = activites;
//
//        verificateur.verificationDesHeuresActivitesPrincipales();
//        assertTrue(formulaireSortant.erreurs.isEmpty());
//    }
//}