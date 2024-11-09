import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VerificateurDeFormulaireGeologuesTest extends VerificateurDeFormulaireGeologues {

    @BeforeEach
    void setUp() {
        this.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
        this.formulaireSortant = Mockito.mock(FormulaireSortant.class);
        this.cheminDuFichierEntrant = "src/main/Ressources/input.json";
        this.cheminDuFichierSortant = "src/main/Ressources/output.json";
    }

    @Test
    void testCycleEstValide() {
        Mockito.when(formulaireEntrant.getCycle()).thenReturn("2021-2024");
        assertTrue(cycleEstValide());
    }

    @Test
    void testCycleEstInvalide() {
        Mockito.when(formulaireEntrant.getCycle()).thenReturn("2020-2023");
        assertFalse(cycleEstValide());
    }

    @Test
    void testEstUneDateValide() {
        // Initialisation des dates
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2021, 6, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2024, 6, 1);

        Activite activite = new Activite("Cours de Géologie", "cours", 5, "2021-06-15");
        assertTrue(estUneDateValide(activite));
    }

    @Test
    void testEstUneDateInvalide() {
        // Initialisation des dates
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2021, 6, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2024, 6, 1);

        Activite activite = new Activite("Cours de Géologie", "cours", 5, "2024-06-15");
        assertFalse(estUneDateValide(activite));
    }

    @Test
    void testCalculerHeuresCours() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Géologie", "cours", 5, "2021-06-15"));
        activites.add(new Activite("Cours de Chimie", "cours", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresCours(activites));
    }

    @Test
    void testCalculerHeuresProjetDeRecherche() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Projet de Recherche", "projet de recherche", 3, "2021-06-15"));
        assertEquals(3, calculerHeuresProjetDeRecherche(activites));
    }

    @Test
    void testCalculerHeuresGroupeDeDiscussion() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Groupe de Discussion", "groupe de discussion", 1, "2021-06-15"));
        assertEquals(1, calculerHeuresGroupeDeDiscussion(activites));
    }

    @Test
    void testHeuresCoursAtteint() {
        // Simuler une activité avec moins d'heures que le minimum requis
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Géologie", "cours", 21, "2021-06-15")); // Insuffisant
        verificationDesHeures(activites); // Appel de la méthode qui utilise heuresCoursAtteint

        // Vérifiez que l'erreur a été ajoutée
        verify(formulaireSortant).ajouterErreur(ERREUR_HEURES_DE_COURS_BASSE);
    }

    @Test
    void testHeuresProjetDeRechercheAtteint() {
        // Simuler une activité avec moins d'heures que le minimum requis
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Projet de Recherche", "projet de recherche", 2, "2021-06-15")); // Insuffisant
        verificationDesHeures(activites); // Appel de la méthode qui utilise heuresProjetDeRechercheAtteint

        // Vérifiez que l'erreur a été ajoutée
        verify(formulaireSortant).ajouterErreur(ERREUR_HEURES_DE_PROJET_BASSE);
    }

    @Test
    void testHeuresGroupeDeDiscussionAtteint() {
        // Simuler une activité avec moins d'heures que le minimum requis
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Groupe de Discussion", "groupe de discussion", 0, "2021-06-15")); // Insuffisant
        verificationDesHeures(activites); // Appel de la méthode qui utilise heuresGroupeDeDiscussionAtteint

        // Vérifiez que l'erreur a été ajoutée
        verify(formulaireSortant).ajouterErreur(ERREUR_HEURES_DE_GROUPE_BASSE);
    }

    @Test
    void testVerifierHeuresMinimumGeologues() {
        verifierHeuresMinimumGeologues(54);
        verify(formulaireSortant).ajouterErreur("Un minimum de 55 heures de formation est requis pour les géologues");
    }

    @Test
    void testVerifierHeuresMinimumGeologuesValide() {
        verifierHeuresMinimumGeologues(55);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testFinValidation() throws IOException {
        finValidation("src/main/Ressources/output.json");
        verify(formulaireSortant).ecrireLesResultatAuFichier("src/main/Ressources/output.json");
    }

    @Test
    void testInitialisationDuVerificateur() throws IOException, ParseException {
        initialisationDuVerificateur("src/main/Ressources/input.json");
        assertEquals("2021", ANNEE_MINUMUM_DU_CYCLE);
        assertEquals("2024", ANNEE_MAXIMUM_DU_CYCLE);
        assertEquals(LocalDate.of(2021, 6, 1), DATE_MINIMUM_ACCEPTE);
        assertEquals(LocalDate.of(2024, 6, 1), DATE_MAXIMUM_ACCEPTE);
    }

    @Test
    void testCalculerHeuresAvecMinimum() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Géologie", "cours", 22, "2021-06-15"));
        activites.add(new Activite("Projet de Recherche", "projet de recherche", 3, "2021-06-16"));
        activites.add(new Activite("Groupe de Discussion", "groupe de discussion", 1, "2021-06-17"));
        int heuresCumulees = CalculerHeuresAvecMinimum(activites);
        assertEquals(14, heuresCumulees);
    }

    @Test
    void testCalculerHeuresAvecMinimumInsuffisantes() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Géologie", "cours", 20, "2021-06-15")); // Insuffisant
        activites.add(new Activite("Projet de Recherche", "projet de recherche", 2, "2021-06-16")); // Insuffisant
        activites.add(new Activite("Groupe de Discussion", "groupe de discussion", 0, "2021-06-17")); // Insuffisant
        int heuresCumulees = CalculerHeuresAvecMinimum(activites);
        assertEquals(12, heuresCumulees); // Doit générer des erreurs
        verify(formulaireSortant).ajouterErreur(ERREUR_HEURES_DE_COURS_BASSE);
        verify(formulaireSortant).ajouterErreur(ERREUR_HEURES_DE_PROJET_BASSE);
        verify(formulaireSortant).ajouterErreur(ERREUR_HEURES_DE_GROUPE_BASSE);
    }
}