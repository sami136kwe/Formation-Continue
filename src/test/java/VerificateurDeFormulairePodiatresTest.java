import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VerificateurDeFormulairePodiatresTest extends VerificateurDeFormulairePodiatres {

    private VerificateurDeFormulairePodiatres verificateur;
    @BeforeEach
    void setUp() {
        this.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
        this.formulaireSortant = Mockito.mock(FormulaireSortant.class);
        this.cheminDuFichierEntrant = "src/main/Ressources/test.json";
        this.cheminDuFichierSortant = "src/main/Ressources/output.json";
    }
    @Test
    void testInitialisationDuVerificateur() throws IOException, ParseException {
        verificateur = new VerificateurDeFormulairePodiatres();

        String entree = "src/main/Ressources/test.json";
        verificateur.initialisationDuVerificateur(entree);
        assertEquals("2021", verificateur.ANNEE_MINUMUM_DU_CYCLE);
        assertEquals("2024", verificateur.ANNEE_MAXIMUM_DU_CYCLE);
        assertEquals(LocalDate.of(2021, 6, 1), verificateur.DATE_MINIMUM_ACCEPTE);
        assertEquals(LocalDate.of(2024, 6, 1), verificateur.DATE_MAXIMUM_ACCEPTE);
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
        when(formulaireEntrant.getCycle()).thenReturn("2021-2024");
        assertTrue(cycleEstValide());
    }

    @Test
    void testCycleEstInvalide() {
        when(formulaireEntrant.getCycle()).thenReturn("2020-2023");
        assertFalse(cycleEstValide());
    }

    @Test
    void testEstUneDateValide() {
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2021, 6, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2024, 6, 1);

        Activite activite = new Activite("Cours de Podiatrie", "cours", 5, "2021-06-15");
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
    void testEstUneDateInvalide() {
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2021, 6, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2024, 6, 1);

        Activite activite = new Activite("Cours de Podiatrie", "cours", 5, "2024-06-15");
        assertFalse(estUneDateValide(activite));
    }

    @Test
    void testCalculerHeuresCours() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Podiatrie", "cours", 5, "2021-06-15"));
        activites.add(new Activite("Cours de Biologie", "cours", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresCours(activites));
    }
    @Test
    void testCalculerHeuresProjetDeRecherche() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Projet de Recherche A", "projet de recherche", 3, "2021-06-15"));
        activites.add(new Activite("Projet de Recherche B", "projet de recherche", 5, "2021-06-16"));
        assertEquals(8, calculerHeuresProjetDeRecherche(activites));
    }
    @Test
    void testCalculerHeuresGroupeDeDiscussion() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Groupe de Discussion A", "groupe de discussion", 1, "2021-06-15"));
        activites.add(new Activite("Groupe de Discussion B", "groupe de discussion", 2, "2021-06-16"));
        assertEquals(3, calculerHeuresGroupeDeDiscussion(activites));
    }
    @Test
    void testCalculerHeuresProjetDeRechercheAvecErreur() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Projet de Recherche A", "projet de recherche", HEURES_MAX_PAR_JOUR + 1, "2021-06-15"));

        int heures = calculerHeuresProjetDeRecherche(activites);
        assertEquals(10, heures);

        verify(formulaireSortant).ajouterErreur(anyString());
    }
    @Test
    void testCalculerHeuresGroupeDeDiscussionAvecErreur() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Groupe de Discussion A", "groupe de discussion", HEURES_MAX_PAR_JOUR + 1, "2021-06-15"));

        int heures = calculerHeuresGroupeDeDiscussion(activites);
        assertEquals(10, heures);

        verify(formulaireSortant).ajouterErreur(anyString());
    }


    @Test
    void testCalculerHeuresAvecMinimum() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Podiatrie", "cours", 22, "2021-06-15"));
        activites.add(new Activite("Projet de Recherche", "projet de recherche", 3, "2021-06-16"));
        activites.add(new Activite("Groupe de Discussion", "groupe de discussion", 1, "2021-06-17"));
        int heuresCumulees = CalculerHeuresAvecMinimum(activites);
        assertEquals(14, heuresCumulees);
    }

    @Test
    void testCalculerHeuresAvecMinimumInsuffisantes() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Podiatrie", "cours", 20, "2021-06-15"));
        activites.add(new Activite("Projet de Recherche", "projet de recherche", 2, "2021-06-16"));
        activites.add(new Activite("Groupe de Discussion", "groupe de discussion", 0, "2021-06-17"));
        int heuresCumulees = CalculerHeuresAvecMinimum(activites);
        assertEquals(12, heuresCumulees);

        verify(formulaireSortant).ajouterErreur("L'activité Cours de Podiatrie dépasse la limite de 10 heures");
        verify(formulaireSortant).ajouterErreur("Il manque 1 heure(s) de projet de recherche pour compléter le cycle.");
//        verify(formulaireSortant).ajouterErreur("Il manque " + 3 + " heure(s) de groupe de discussion pour compléter le cycle.");

    }

    @Test
    void testValiderNumeroPermisPodiatres() throws IOException {
        when(formulaireEntrant.getNumeroDePermis()).thenReturn("12345");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager mockExitManager = new ExitManager(mockExitHandler);
        this.exitManager = mockExitManager;

        VerificateurDeFormulairePodiatres.validerNumeroDePermisPodiatres(this);

        verify(formulaireSortant, never()).ajouterErreur(anyString());
        verify(mockExitHandler, never()).exit(0);
    }

//    @Test
//    void testValiderNumeroPermisPodiatresInvalide() throws IOException {
//        when(formulaireEntrant.getNumeroDePermis()).thenReturn("ABCDE");
//
//        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
//        ExitManager mockExitManager = new ExitManager(mockExitHandler);
//        this.exitManager = mockExitManager;
//
//        VerificateurDeFormulairePodiatres.validerNumeroDePermisPodiatres(this);
//
//        verify(formulaireSortant).ajouterErreur("Numéro de permis podiatre :ABCDE est invalide. Le format attendu est : 5 chiffres.");
//        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
//        verify(mockExitHandler).exit(0);
//    }
}
