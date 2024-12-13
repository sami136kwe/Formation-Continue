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
        this.cheminDuFichierEntrant = "src/main/Ressources/test.json";
        this.cheminDuFichierSortant = "src/main/Ressources/output.json";

    }

    @Test
    void testValiderLeCycleValide() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2021-2024");
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;
        assertTrue(validerLeCycle());
        verify(formulaireSortant, never()).ajouterErreur(anyString());
        verify(mockExitHandler, never()).exit(0);
    }



    @Test
    void testValiderLeCycleInvalide() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2020-2023");
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;
        validerLeCycle();
        verify(formulaireSortant).ajouterErreur("Le cycle 2020-2023 n'est pas valide. Seul le cycle '2021-2024' est supporté.");
        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
        verify(mockExitHandler).exit(0);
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
    void testEstUneDateValide() throws IOException {
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2021, 6, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2024, 6, 1);

        Activite activite = new Activite("Cours de Géologie", "cours", 5, "2021-06-15");
        assertTrue(estUneDateValide(activite));
    }
    @Test
    void testEstUneDateValideEgalsMinimum() {
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2021, 6, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2024, 6, 1);

        Activite activite = new Activite("Cours de Podiatrie", "cours", 5, "2021-06-01");
        assertTrue(estUneDateValide(activite));
    }
    @Test
    void testEstUneDateValideEgalsMaximum() {
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2021, 6, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2024, 6, 1);

        Activite activite = new Activite("Cours de Podiatrie", "cours", 5, "2024-06-01");
        assertTrue(estUneDateValide(activite));
    }

    @Test
    void testEstUneDateInvalide() throws IOException {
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
        activites.add(new Activite("Projet de Recherche", "projet de recherche", 14, "2021-06-15"));
        assertEquals(10, calculerHeuresProjetDeRecherche(activites));
    }

    @Test
    void testCalculerHeuresGroupeDeDiscussion() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Groupe de Discussion", "groupe de discussion", 15, "2021-06-15"));
        assertEquals(10, calculerHeuresGroupeDeDiscussion(activites));
    }

    @Test
    void testHeuresCoursAtteint() {

        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Géologie", "cours", 2, "2021-06-15"));
        verificationDesHeures(activites);
        verify(formulaireSortant).ajouterErreur("Il manque 20 heure(s) de cours pour compléter le cycle.");
    }

    @Test
    void testHeuresProjetDeRechercheAtteint() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Projet de Recherche", "projet de recherche", 2, "2021-06-15"));
        verificationDesHeures(activites);verify(formulaireSortant).ajouterErreur("Il manque 1 heure(s) de projet de recherche pour compléter le cycle.");
    }

    @Test
    void testHeuresGroupeDeDiscussionAtteint() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Groupe de Discussion", "groupe de discussion", 0, "2021-06-15"));
        verificationDesHeures(activites);
        verify(formulaireSortant).ajouterErreur("Il manque 1 heure(s) de groupe de discussion pour compléter le cycle.");
    }

    @Test
    void testVerifierHeuresMinimumGeologues() {
        verifierHeuresMinimumGeologues(54);
        verify(formulaireSortant).ajouterErreur("Il manque 1 heures de formation continue pour compléter le cycle.");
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
        initialisationDuVerificateur("src/main/Ressources/test.json");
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
        activites.add(new Activite("Cours de Géologie", "cours", 20, "2021-06-15"));
        activites.add(new Activite("Projet de Recherche", "projet de recherche", 2, "2021-06-16"));
        activites.add(new Activite("Groupe de Discussion", "groupe de discussion", 0, "2021-06-17"));

        int heuresCumulees = CalculerHeuresAvecMinimum(activites);
        assertEquals(12, heuresCumulees);

        // Vérifiez les erreurs ajoutées
        verify(formulaireSortant).ajouterErreur("L'activité Cours de Géologie dépasse la limite de 10 heures");
        verify(formulaireSortant).ajouterErreur("Il manque 1 heure(s) de projet de recherche pour compléter le cycle.");
        verify(formulaireSortant).ajouterErreur("Il manque " + 1 + " heure(s) de groupe de discussion pour compléter le cycle.");
    }

    @Test
    void testValiderNumeroPermisGeologuesValide() throws IOException {
        when(formulaireEntrant.getNumeroDePermis()).thenReturn("DJ1234");
        when(formulaireEntrant.getNom()).thenReturn("Dupont");
        when(formulaireEntrant.getPrenom()).thenReturn("Jean");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;

        VerificateurDeFormulaireGeologues.validerNumeroPermisGeologues(this);

        verify(formulaireSortant, never()).ajouterErreur(anyString());
        verify(mockExitHandler, never()).exit(0);
    }


//    @Test
//    void testValiderNumeroPermisGeologuesInitialesInvalide() throws IOException {
//        // Configurer les données d'entrée pour un permis avec des initiales incorrectes
//        when(formulaireEntrant.getNumeroDePermis()).thenReturn("AB1234");
//        when(formulaireEntrant.getNom()).thenReturn("Dupont");
//        when(formulaireEntrant.getPrenom()).thenReturn("Jean");
//
//        // Mock ExitManager
//        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
//        ExitManager mockExitManager = new ExitManager(mockExitHandler);
//        this.exitManager = mockExitManager;
//
//        // Appeler la méthode et vérifier qu'une exception est levée
//        VerificateurDeFormulaireGeologues.validerNumeroPermisGeologues(this);
//
//        // Vérifier qu'une erreur est ajoutée et que terminate est appelé
//        verify(formulaireSortant).ajouterErreur("Les lettres du numéro de permis géologues ne correspondent pas aux initiales.");
//        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
//        verify(mockExitHandler).exit(0);
//    }






}