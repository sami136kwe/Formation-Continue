import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class VerificateurDeFormulairePsychologuesTest {

    private VerificateurDeFormulairePsychologues verificateur;
    private FormulaireSortant formulaireSortant;
    private FormulaireEntrant formulaireEntrant;

    @BeforeEach
    void setUp() throws Exception {
        verificateur = new VerificateurDeFormulairePsychologues();
        formulaireEntrant = new FormulaireEntrant();
        formulaireSortant = new FormulaireSortant();

        // Initialiser les objets pour le test
        formulaireEntrant.formulaireEntrantInit("src/main/Ressources/input.json");
        verificateur.formulaireEntrant = formulaireEntrant;
        verificateur.formulaireSortant = formulaireSortant;

        verificateur.ANNEE_MINUMUM_DU_CYCLE = "2020";
        verificateur.ANNEE_MAXIMUM_DU_CYCLE = "2025";
    }

    @Test
    void testInitialisationDuVerificateur() throws Exception {
        verificateur.initialisationDuVerificateur("src/main/Ressources/input.json");

        assertNotNull(verificateur);
        assertEquals("2020", verificateur.ANNEE_MINUMUM_DU_CYCLE);
        assertEquals("2025", verificateur.ANNEE_MAXIMUM_DU_CYCLE);
    }

    @Test
    void testValiderLeCycleValide() throws IOException {
        formulaireEntrant.cycle = "2020-2025"; // Mise à jour directe pour le test
        boolean resultat = verificateur.validerLeCycle();
        assertTrue(resultat);
    }

    @Test
    void testValiderLeCycleInvalide() throws IOException {
        formulaireEntrant.cycle = "2018-2022"; // Mise à jour directe pour le test
        boolean resultat = verificateur.cycleEstValide();
        assertFalse(resultat);
    }

    @Test
    void testCycleEstValide() {
        formulaireEntrant.cycle = "2020-2025";
        assertTrue(verificateur.cycleEstValide());

        formulaireEntrant.cycle = "2019-2025";
        assertFalse(verificateur.cycleEstValide());
    }

    @Test
    void testHeureDeCoursInsuffisantes() {
        verificateur.heureDeCoursInsuffisantes();
        assertFalse(formulaireSortant.erreurs.isEmpty());
        assertEquals("Un minimum de 25 heures doivent être déclarées pour la catégorie : cours",
                formulaireSortant.erreurs.get(0));
    }


    @Test
    void testCalculerHeuresConferenceLimitee() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Conférence", "conférence", 20, "2021-06-01"));

        int heures = verificateur.calculerHeuresConference(activites);
        assertEquals(10, heures);
    }


    @Test
    void testVerificationDesHeuresSuffisantes() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours", "cours", 30, "2021-06-01"));
        activites.add(new Activite("Conférence", "conférence", 10, "2021-06-01"));

        verificateur.verificationDesHeures(activites);

        assertFalse(formulaireSortant.erreurs.isEmpty(), "Aucune erreur pour des heures suffisantes.");
        assertEquals(20, verificateur.heuresCumulees);
    }


    @Test
    void testVerificationDesHeuresInsuffisantes() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Atelier", "atelier", 20, "2021-06-01")); // Utilise une catégorie sans limite stricte
        activites.add(new Activite("Séminaire", "séminaire", 10, "2021-06-01"));

        verificateur.verificationDesHeures(activites);

        assertFalse(formulaireSortant.erreurs.isEmpty(), "Des erreurs devraient exister pour heures insuffisantes.");
        assertEquals("Un minimum de 25 heures doivent être déclarées pour la catégorie : cours",
                formulaireSortant.erreurs.get(0));
        }

    @Test
    void testVerifierHeuresMinimumPsychologues() {
        verificateur.verifierHeuresMinimumPsychologues(80);
        assertFalse(formulaireSortant.erreurs.isEmpty());
        assertEquals("Un minimum de 90 heures de formation est requis pour les psychologues",
                formulaireSortant.erreurs.get(0));
    }
}
