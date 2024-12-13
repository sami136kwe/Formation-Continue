import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.Mockito;

class VerificateurDeFormulaireTest extends VerificateurDeFormulaire {

    @Override
    protected boolean validerLeCycle() {
        return true;
    }

    @Override
    public void verificationDesHeures(ArrayList<Activite> listeDesActivites) {

    }

    @BeforeEach
    void setUp() {
        this.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
        this.formulaireSortant = Mockito.mock(FormulaireSortant.class);
        this.cheminDuFichierEntrant = "src/main/Ressources/test.json";
        this.cheminDuFichierSortant = "src/main/Ressources/output.json";
        this.ANNEE_MINUMUM_DU_CYCLE = "2020";
        this.ANNEE_MAXIMUM_DU_CYCLE = "2023";
        this.DATE_MINIMUM_ACCEPTE = LocalDate.of(2020, 1, 1);
        this.DATE_MAXIMUM_ACCEPTE = LocalDate.of(2023, 12, 31);
    }


    @Test
    void testCycleEstValide() {
        Mockito.when(formulaireEntrant.getCycle()).thenReturn("2020-2023");
        assertTrue(cycleEstValide());
    }




    @Test
    void testVerifierSexeValide() throws IOException {
        when(formulaireEntrant.getSexe()).thenReturn(1);
        verifierSexe();
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

//    @Test
//    void testVerifierSexeInvalide() throws IOException {
//        when(formulaireEntrant.getSexe()).thenReturn(3);
//
//        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
//        ExitManager exitManager = new ExitManager(mockExitHandler);
//        this.exitManager = exitManager;
//
//        verifierSexe();
//
//        verify(formulaireSortant).ajouterErreur("Le champ sexe dans le fichier d'entrée est invalide. Uniquement les valeurs 0, 1, ou 2 sont acceptées selon la norme ISO 5218.");
//        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
//        verify(mockExitHandler).exit(0);
//    }

    @Test
    void testValiderNomValide() throws IOException {
        when(formulaireEntrant.getNom()).thenReturn("Dupont");
        validerNom();
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testValiderNomInvalide() throws IOException {
        when(formulaireEntrant.getNom()).thenReturn("");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager exitManager = new ExitManager(mockExitHandler);
        this.exitManager = exitManager;

        validerNom();

        verify(formulaireSortant).ajouterErreur("Le champ 'nom' est invalide. Il doit contenir uniquement des lettres.");
        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
        verify(mockExitHandler).exit(0);
    }

    @Test
    void testValiderNomAvecCaractereInvalide() throws IOException {
        when(formulaireEntrant.getNom()).thenReturn("Dupont123");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager exitManager = new ExitManager(mockExitHandler);
        this.exitManager = exitManager;

        validerNom();

        verify(formulaireSortant).ajouterErreur("Le champ 'nom' est invalide. Il doit contenir uniquement des lettres.");
        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
        verify(mockExitHandler).exit(0);
    }
    @Test
    void testValiderPrenomValide() throws IOException {
        when(formulaireEntrant.getPrenom()).thenReturn("Jean");
        validerPrenom();
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }
    @Test
    void testValiderPrenomAvecCaractereSpecial() throws IOException {
        when(formulaireEntrant.getPrenom()).thenReturn("Jean-Paul");
        validerPrenom();
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }


    @Test
    void testValiderPrenomInvalide() throws IOException {
        when(formulaireEntrant.getPrenom()).thenReturn("");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager exitManager = new ExitManager(mockExitHandler);
        this.exitManager = exitManager;

        validerPrenom();

        verify(formulaireSortant).ajouterErreur("Le champ 'prénom' est invalide. Il doit contenir uniquement des lettres.");
        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
        verify(mockExitHandler).exit(0);
    }

    @Test
    void testValiderPrenomAvecCaractereInvalide() throws IOException {
        when(formulaireEntrant.getPrenom()).thenReturn("Jean123");

        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager exitManager = new ExitManager(mockExitHandler);
        this.exitManager = exitManager;

        validerPrenom();

        verify(formulaireSortant).ajouterErreur("Le champ 'prénom' est invalide. Il doit contenir uniquement des lettres.");
        verify(formulaireSortant).ecrireLesResultatAuFichier(cheminDuFichierSortant);
        verify(mockExitHandler).exit(0);
    }

    @Test
    void testEstUneDateValideAvecDateValide() throws IOException {
        Activite activite = new Activite("Atelier de test", "atelier", 5, "2021-06-15");
        assertTrue(estUneDateValide(activite));
    }

    @Test
    void testEstUneDateValideAvecDateMinimum() throws IOException {
        Activite activite = new Activite("Atelier de test", "atelier", 5, "2020-01-01");
        assertTrue(estUneDateValide(activite));
    }

    @Test
    void testEstUneDateValideAvecDateMaximum() throws IOException {
        Activite activite = new Activite("Atelier de test", "atelier", 5, "2023-12-31");
        assertTrue(estUneDateValide(activite));
    }

    @Test
    void testEstUneDateValideAvecDateAvantMinimum() throws IOException {
        Activite activite = new Activite("Atelier de test", "atelier", 5, "2019-12-31");
        assertFalse(estUneDateValide(activite));
    }

    @Test
    void testEstUneDateValideAvecDateApresMaximum() throws IOException {
        Activite activite = new Activite("Atelier de test", "atelier", 5, "2024-01-01");
        assertFalse(estUneDateValide(activite));
    }

    // Méthode à tester
    protected boolean estUneDateValide(Activite activite) throws IOException, DateTimeException {
        estBisextileEtValide(activite.getDate());

        return ((LocalDate.parse(activite.getDate()).isAfter(DATE_MINIMUM_ACCEPTE) || LocalDate.parse(activite.getDate()).isEqual(DATE_MINIMUM_ACCEPTE)) &&
                (LocalDate.parse(activite.getDate()).isBefore(DATE_MAXIMUM_ACCEPTE) || LocalDate.parse(activite.getDate()).isEqual(DATE_MAXIMUM_ACCEPTE)));
    }

    @Test
    void testEstUneDateInvalide() throws IOException {
        Activite activite = new Activite("Cours de Java", "cours", 5, "2024-06-15");
        assertFalse(estUneDateValide(activite));
    }

    @Test
    void testValiderUneCategorieActivite() {
        Activite activite = new Activite("Atelier de test", "atelier", 5, "2021-06-15");
        assertTrue(validerUneCategorieActivite(activite));
    }

    @Test
    void testValiderUneCategorieActiviteInvalide() {
        Activite activite = new Activite("Activité inconnue", "inconnue", 5, "2021-06-15");
        assertFalse(validerUneCategorieActivite(activite));
    }

    @Test
    void testCalculerHeuresCours() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 5, "2021-06-15"));
        activites.add(new Activite("Cours de Python", "cours", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresCours(activites));
    }

    @Test
    void testCalculerHeuresCoursAvecErreur() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 15, "2021-06-15"));
        assertEquals(10, calculerHeuresCours(activites));
    }

    @Test
    void testInserrerErreurHeureJournalieres() {
        Activite activite = new Activite("Atelier de test", "atelier", 15, "2021-06-15");
        int heures = inserrerErreurHeureJournalieres(activite);
        assertEquals(10, heures);
    }

    @Test
    void testFinValidation() throws IOException {
        finValidation("src/main/Ressources/output.json");
        Mockito.verify(formulaireSortant).ecrireLesResultatAuFichier("src/main/Ressources/output.json");
    }

    @Test
    void testVerifierDateActiviteValide() throws IOException {
        Activite activite = new Activite("Cours de Java", "cours", 5, "2021-06-15");
        assertTrue(verifierDateActivite(activite));
    }

    @Test
    void testVerifierDateActiviteInvalide() throws IOException {
        Activite activite = new Activite("Cours de Java", "cours", 5, "2024-06-15");
        assertFalse(verifierDateActivite(activite));
    }

    @Test
    void testValiderToutesLesCategoriesDesActivites() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Atelier de test", "atelier", 5, "2021-06-15"));
        activites.add(new Activite("Activité inconnue", "inconnue", 5, "2021-06-15"));
        ArrayList<Activite> resultats = validerToutesLesCategoriesDesActivites(activites);
        assertEquals(1, resultats.size());
    }

    @Test
    void testValiderToutesLesDatesDesActivites() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 5, "2021-06-15"));
        activites.add(new Activite("Cours de Java", "cours", 5, "2024-06-15"));
        ArrayList<Activite> resultats = validerToutesLesDatesDesActivites(activites);
        assertEquals(1, resultats.size());
    }

    @Test
    void testValiderToutesLesHeuresDesActivites() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", -5, "2021-06-15"));
        activites.add(new Activite("Cours de Java", "cours", 5, "2021-06-15"));
        ArrayList<Activite> resultats = validerToutesLesHeuresDesActivites(activites);
        assertEquals(2, resultats.size());
    }
    @Test
    void testValiderToutesLesHeuresDesActivitesAvecListeVide() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        ArrayList<Activite> resultat = validerToutesLesHeuresDesActivites(activites);
        assertTrue(resultat.isEmpty());
    }
    @Test
    void testValiderToutesLesHeuresDesActivitesAvecHeuresInvalides() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours Java", "cours", -5, "2021-06-15")); // Heures invalides
        activites.add(new Activite("Atelier Python", "atelier", 0, "2021-06-16")); // Heures invalides
        activites.add(new Activite("Séminaire Spring", "séminaire", 8, "2021-06-17")); // Heures valides

        ArrayList<Activite> resultat = validerToutesLesHeuresDesActivites(activites);

        assertEquals(3, resultat.size());
        assertEquals("Cours Java", resultat.get(0).getDescription());
    }
    @Test
    void testValiderToutesLesHeuresDesActivitesAvecMix() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours Java", "cours", 5, "2021-06-15")); // Valide
        activites.add(new Activite("Atelier Python", "atelier", -10, "2021-06-16")); // Invalide
        activites.add(new Activite("Séminaire Spring", "séminaire", 8, "2021-06-17")); // Valide

        ArrayList<Activite> resultat = validerToutesLesHeuresDesActivites(activites);

        assertEquals(3, resultat.size());
        assertTrue(resultat.stream().anyMatch(a -> a.getDescription().equals("Cours Java")));
        assertTrue(resultat.stream().anyMatch(a -> a.getDescription().equals("Séminaire Spring")));
    }



    @Test
    void testCalculerHeuresAtelier() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Atelier 1", "atelier", 5, "2021-06-15"));
        activites.add(new Activite("Atelier 2", "atelier", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresAtelier(activites));
    }

    @Test
    void testCalculerHeuresAtelierAvecHeuresExcedentaires() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Atelier 1", "atelier", 15, "2021-06-15"));
        assertEquals(10, calculerHeuresAtelier(activites));
    }

    @Test
    void testCalculerHeuresSeminaire() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Séminaire 1", "séminaire", 5, "2021-06-15"));
        activites.add(new Activite("Séminaire 2", "séminaire", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresSeminaire(activites));
    }

    @Test
    void testCalculerHeuresColloque() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Colloque 1", "colloque", 5, "2021-06-15"));
        activites.add(new Activite("Colloque 2", "colloque", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresColloque(activites));
    }

    @Test
    void testCalculerHeuresConference() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Conférence 1", "conférence", 5, "2021-06-15"));
        activites.add(new Activite("Conférence 2", "conférence", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresConference(activites));
    }

    @Test
    void testCalculerHeuresLectureDirige() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Lecture Dirigée 1", "lecture dirigée", 5, "2021-06-15"));
        activites.add(new Activite("Lecture Dirigée 2", "lecture dirigée", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresLectureDirige(activites));
    }

    @Test
    void testCalculerHeuresPresentation() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Présentation 1", "présentation", 5, "2021-06-15"));
        activites.add(new Activite("Présentation 2", "présentation", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresPresentation(activites));
    }

    @Test
    void testCalculerHeuresGroupeDeDiscussion() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Groupe de Discussion 1", "groupe de discussion", 5, "2021-06-15"));
        activites.add(new Activite("Groupe de Discussion 2", "groupe de discussion", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresGroupeDeDiscussion(activites));
    }

    @Test
    void testCalculerHeuresProjetDeRecherche() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Projet de Recherche 1", "projet de recherche", 5, "2021-06-15"));
        activites.add(new Activite("Projet de Recherche 2", "projet de recherche", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresProjetDeRecherche(activites));
    }

    @Test
    void testCalculerHeuresRedactionProfessionnelle() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Rédaction Professionnelle 1", "rédaction professionnelle", 5, "2021-06-15"));
        activites.add(new Activite("Rédaction Professionnelle 2", "rédaction professionnelle", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresRedactionProfessionnelle(activites));
    }


    @Test
    void testEstBisextileEtValideAvecDateValide() throws IOException {
        String date = "2020-02-29";
        estBisextileEtValide(date);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }



    @Test
    void testCalculerHeureAComptabiliser() {
        Activite activite = new Activite("Atelier 1", "atelier", 15, "2021-06-15");
        assertEquals(10, CalculerHeureAComptabiliser(activite));
    }

    @Test
    void testCalculerHeureAComptabiliserAvecHeuresValides() {
        Activite activite = new Activite("Atelier 2", "atelier", 5, "2021-06-15");
        assertEquals(5, CalculerHeureAComptabiliser(activite));
    }
    @Test
    void testValiderDescriptionActiviteValide() {
        Activite activite = new Activite("Une description assez longue", "atelier", 5, "2021-06-15");
        assertTrue(validerDescriptionActivite(activite));
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testValiderDescriptionActiviteInvalide() {
        Activite activite = new Activite("Trop court", "atelier", 5, "2021-06-15");
        assertFalse(validerDescriptionActivite(activite));
        verify(formulaireSortant).ajouterErreur("La description de l'activité 'Trop court' contient moins de 21 caractères. Elle sera ignorée.");
    }
    @Test
    void testValiderToutesLesDescriptionsDesActivites() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Une description valide", "atelier", 5, "2021-06-15"));
        activites.add(new Activite("Trop court", "atelier", 5, "2021-06-15"));
        activites.add(new Activite("Description suffisante aussi", "cours", 5, "2021-06-15"));

        ArrayList<Activite> resultats = validerToutesLesDescriptionsDesActivites(activites);

        assertEquals(2, resultats.size());
        assertTrue(resultats.stream().anyMatch(a -> a.getDescription().equals("Une description valide")));
        assertTrue(resultats.stream().anyMatch(a -> a.getDescription().equals("Description suffisante aussi")));
    }


    @Test
    void testCreerListeDActivitesValides() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours sur la déontologie", "cours", 5, "2021-06-15"));
        activites.add(new Activite("Cours sur la déontologie", "atelier", 8, "2021-06-16"));
        activites.add(new Activite("Cours sur la déontologie", "inconnu", 3, "2021-06-17"));
        activites.add(new Activite("CCours sur la déontologie", "cours", -5, "2021-06-18"));
        activites.add(new Activite("Cours sur la déontologiee", "conférence", 4, "2021-06-19"));
        Mockito.when(formulaireEntrant.getAllActivite()).thenReturn(activites);
        Mockito.doNothing().when(formulaireSortant).ecrireLesResultatAuFichier(Mockito.anyString());
        ArrayList<Activite> listeValide = creerListeDActivitesValides();
        assertEquals(4, listeValide.size());
        assertTrue(listeValide.stream().anyMatch(a -> a.getCategorie().equals("cours") && a.getHeures() == 5));
        assertTrue(listeValide.stream().anyMatch(a -> a.getCategorie().equals("atelier") && a.getHeures() == 8));
        assertTrue(listeValide.stream().anyMatch(a -> a.getCategorie().equals("conférence") && a.getHeures() == 4));
    }


    @Test
    void testValiderToutesLesCategoriesDesActivitesAvecMix() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 5, "2021-06-15"));
        activites.add(new Activite("Activité inconnue", "inconnu", 5, "2021-06-16"));
        activites.add(new Activite("Atelier de test", "atelier", 8, "2021-06-17"));

        ArrayList<Activite> resultats = validerToutesLesCategoriesDesActivites(activites);

        assertEquals(2, resultats.size());
        assertTrue(resultats.stream().anyMatch(a -> a.getCategorie().equals("cours")));
        assertTrue(resultats.stream().anyMatch(a -> a.getCategorie().equals("atelier")));
    }

    @Test
    void testVerifierHeureActiviteAvecHeuresNegatives() throws IOException {
        Activite activite = new Activite("Cours invalide", "cours", -5, "2021-06-15");

        boolean result = verifierHeureActivite(activite);

        assertTrue(result);
        verify(formulaireSortant).ajouterErreur("L'activité Cours invalide a un nombre négatif d'heures Elle sera ignorée.");
    }

    @Test
    void testValiderNumeroPermisOrdreNonReconnu() throws IOException {
        when(formulaireEntrant.getOrdre()).thenReturn("inconnu");

        validerNumeroPermis();

        verify(formulaireSortant).ajouterErreur("Ordre professionnel non reconnu : inconnu");
    }

    @Test
    void testErreurDateBisextile() throws IOException {
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager exitManager = new ExitManager(mockExitHandler);
        this.exitManager = exitManager;
        String date = "2021-02-29";
        estBisextileEtValide(date);
        verify(formulaireSortant).ajouterErreur("L'année 2021 n'est pas une année bisextile, le 29 février n'est pas une date valide. Veuillez entrer seulement des dates valides.");
        verify(mockExitHandler).exit(0);
    }
    @Test
    void testDateBissextileValide() throws IOException {
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager exitManager = new ExitManager(mockExitHandler);
        this.exitManager = exitManager;
        String date = "2024-02-29";
        estBisextileEtValide(date);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
        verify(mockExitHandler, never()).exit(anyInt());
    }



    @Test
    void testCalculerHeuresPresentationAvecMaxHeures() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Présentation 1", "présentation", 25, "2021-06-15"));
        activites.add(new Activite("Présentation 2", "présentation", 20, "2021-06-16"));

        int heures = calculerHeuresPresentation(activites);

        assertEquals(20, heures);
    }

    @Test
    void testInserrerErreurHeureJournalieresAvecErreur() {
        Activite activite = new Activite("Atelier de test", "atelier", 15, "2021-06-15");
        int heures = inserrerErreurHeureJournalieres(activite);
        assertEquals(10, heures);
        verify(formulaireSortant).ajouterErreur("L'activité Atelier de test dépasse la limite de 10 heures");
    }

    @Test
    void testVerifierHeuresParJourNouvelleDate() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 5, "2021-06-15"));

        verifierHeuresParJour(activites);

        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testVerifierHeuresParJourCumulInferieurOuEgal10() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 5, "2021-06-15"));
        activites.add(new Activite("Atelier de Python", "atelier", 5, "2021-06-15"));

        verifierHeuresParJour(activites);

        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

    @Test
    void testVerifierHeuresParJourCumulDepasse10() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 6, "2021-06-15"));
        activites.add(new Activite("Atelier de Python", "atelier", 5, "2021-06-15"));

        verifierHeuresParJour(activites);

        verify(formulaireSortant).ajouterErreur("La somme des heures pour le 2021-06-15 dépasse 10 heures pour Atelier de Python . Seulement 10 heures seront comptabilisées.");
    }

    @Test
    void testVerifierHeuresParJourLimitationAppliquee() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 11, "2021-06-15"));

        verifierHeuresParJour(activites);

        verify(formulaireSortant).ajouterErreur("La somme des heures pour le 2021-06-15 dépasse 10 heures pour Cours de Java . Seulement 10 heures seront comptabilisées.");
    }


}