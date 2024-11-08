import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class VerificateurFormulaireArchitectesTest {

    private VerificateurFormulaireArchitectes verificateur;
    private FormulaireEntrant formulaireEntrant;
    private FormulaireSortant formulaireSortant;

    @BeforeEach
    void setUp() {
        verificateur = new VerificateurFormulaireArchitectes();
        formulaireEntrant = mock(FormulaireEntrant.class);
        formulaireSortant = mock(FormulaireSortant.class);
        verificateur.formulaireEntrant = formulaireEntrant;
        verificateur.formulaireSortant = formulaireSortant;
    }

    @Test
    void testValiderLeCycle_ValidCycle() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2023-2025");
        verificateur.validerLeCycle();
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

//    @Test
//    void testValiderLeCycle_InvalidCycle() throws IOException {
//        when(formulaireEntrant.getCycle()).thenReturn("2026-2028");
//        verificateur.validerLeCycle();
//        verify(formulaireSortant).ajouterErreur(contains("n'est pas valide"));
//    }

    @Test
    void testInsererErreurHeuresReportees_Negatif() {
        verificateur.insererErreurHeuresReportees(-1);
        verify(formulaireSortant).ajouterErreur(verificateur.ERREUR_HEURES_REPORTEES_NEGATIF);
    }

    @Test
    void testInsererErreurHeuresReportees_Eleve() {
        verificateur.insererErreurHeuresReportees(8);
        verify(formulaireSortant).ajouterErreur(verificateur.ERREUR_HEURES_REPORTEES_ELEVEES);
    }

    @Test
    void testInsererErreurHeuresMinimum() {
        verificateur.insererErreurHeuresMinimum(10);
        verify(formulaireSortant).ajouterErreur(contains("seulement 10 ont été inscrite"));
    }

    @Test
    void testCalculerLesHeuresReportes_Negatif() {
        int result = verificateur.calculerLesHeuresReportes(-5);
        verify(formulaireSortant).ajouterErreur(verificateur.ERREUR_HEURES_REPORTEES_NEGATIF);
        assertEquals(0, result);
    }

    @Test
    void testCalculerLesHeuresReportes_Eleve() {
        int result = verificateur.calculerLesHeuresReportes(10);
        verify(formulaireSortant).ajouterErreur(verificateur.ERREUR_HEURES_REPORTEES_ELEVEES);
        assertEquals(0, result);
    }

    @Test
    void testCalculerLesHeuresReportes_Valid() {
        int result = verificateur.calculerLesHeuresReportes(5);
        assertEquals(5, result);
    }

    @Test
    void testHeuresAvecMinimumAtteint_EnDessousDuMinimum() {
        verificateur.heuresAvecMinimumAtteint(10);
        verify(formulaireSortant).ajouterErreur(contains("seulement 10"));
    }

    @Test
    void testHeuresAvecMinimumAtteint_AuMinimum() {
        boolean result = verificateur.heuresAvecMinimumAtteint(17);
        assertFalse(result);
    }

    @Test
    void testHeuresAvecMinimumAtteint_AboveMinimum() {
        boolean result = verificateur.heuresAvecMinimumAtteint(20);
        assertTrue(result);
    }



    @Test
    void testVerificationDesHeures_Invalid() throws IOException {
        when(formulaireEntrant.getheuresTransferees()).thenReturn(5);

        // Créez des instances d'Activite avec des catégories valides
        Activite activite1 = new Activite(); // Utilisation du constructeur par défaut
        activite1.description = "Description 1";
        activite1.categorie = "cours";
        activite1.heures = 10; // Heures valides
        activite1.date = "2023-10-10";

        Activite activite2 = new Activite(); // Utilisation du constructeur par défaut
        activite2.description = "Description 2";
        activite2.categorie = "atelier";
        activite2.heures = 5; // Heures valides
        activite2.date = "2023-10-11";

        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(activite1);
        activites.add(activite2);

        when(formulaireEntrant.getAllActivite()).thenReturn(activites);

        verificateur.verificationDesHeures(activites);
        verify(formulaireSortant).ajouterErreur(contains("Un minimum de 17 heures doivent être déclarées")); // Vérifie qu'une erreur est ajoutée
    }

//    @Test
//    void testVerificationDesHeures_Valid() throws IOException {
//        when(formulaireEntrant.getheuresTransferees()).thenReturn(5);
//
//        // Créez une instance d'Activite avec une catégorie valide
//        Activite activite = new Activite(); // Utilisation du constructeur par défaut
//        activite.description = "Description de l'activité";
//        activite.categorie = " cours";
//        activite.heures = 10;
//        activite.date = "2023-10-10";
//
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(activite);
//
//        when(formulaireEntrant.getAllActivite()).thenReturn(activites);
//
//        verificateur.verificationDesHeures(activites);
//        verify(formulaireSortant, never()).ajouterErreur(anyString());
//    }
//
//    @Test
//    void testVerificationDesHeures_Invalid() throws IOException {
//        when(formulaireEntrant.getheuresTransferees()).thenReturn(5);
//
//        // Créez des instances d'Activite avec des catégories valides
//        Activite activite1 = new Activite(); // Utilisation du constructeur par défaut
//        activite1.description = "Description 1";
//        activite1.categorie = "cours";
//        activite1.heures = 10;
//        activite1.date = "2023-10-10";
//
//        Activite activite2 = new Activite(); // Utilisation du constructeur par défaut
//        activite2.description = "Description 2";
//        activite2.categorie = "atelier";
//        activite2.heures = 5;
//        activite2.date = "2023-10-11";
//
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(activite1);
//        activites.add(activite2);
//
//        when(formulaireEntrant.getAllActivite()).thenReturn(activites);
//
//        verificateur.verificationDesHeures(activites);
//        verify(formulaireSortant).ajouterErreur(contains("Un minimum de 17 heures doivent être déclarées"));
//    }
}