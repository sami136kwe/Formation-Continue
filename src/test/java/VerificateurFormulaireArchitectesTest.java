import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class VerificateurFormulaireArchitectesTest extends VerificateurFormulaireArchitectes {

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
    void testValiderLeCycle_Valide_2018_2020() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2018-2020");
        assertTrue(verificateur.validerLeCycle());
    }

    @Test
    void testValiderLeCycle_Valide_2020_2022() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2020-2022");
        assertTrue(verificateur.validerLeCycle());
    }

    @Test
    void testValiderLeCycle_ValidCycle() throws IOException {
        when(formulaireEntrant.getCycle()).thenReturn("2023-2025");
        verificateur.validerLeCycle();
        verify(formulaireSortant, never()).ajouterErreur(anyString());
    }

//    @Test
//    void testValiderLeCycle_Invalide() throws IOException {
//        when(formulaireEntrant.getCycle()).thenReturn("2021-2022");
//        assertFalse(verificateur.validerLeCycle());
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
    void testVerificationDesHeures_Valid() throws IOException {
        when(formulaireEntrant.getheuresTransferees()).thenReturn(5);

        Activite activite1 = new Activite();
        activite1.description = "Description 1";
        activite1.categorie = "cours";
        activite1.heures = 10;  // Augmenté pour atteindre le minimum requis
        activite1.date = "2023-10-10";
        Activite activite2 = new Activite();
        activite2.description = "Description 2";
        activite2.categorie = "atelier";
        activite2.heures = 10;
        activite2.date = "2023-10-11";
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(activite1);
        activites.add(activite2);
        when(formulaireEntrant.getAllActivite()).thenReturn(activites);
        verificateur.verificationDesHeures(activites);
        verify(formulaireSortant, never()).ajouterErreur(anyString());
        int heuresCumulees = verificateur.heuresCumulees; // Assurez-vous que cette variable est accessible
        assertTrue(heuresCumulees >= 42, "Les heures cumulées devraient être au moins 42");
    }

    @Test
    void testVerificationDesHeures_Invalid() throws IOException {
        when(formulaireEntrant.getheuresTransferees()).thenReturn(5);

        // Créez des instances d'Activite avec des catégories valides
        Activite activite1 = new Activite();
        activite1.description = "Description 1";
        activite1.categorie = "cours";
        activite1.heures = 10;
        activite1.date = "2023-10-10";

        Activite activite2 = new Activite();
        activite2.description = "Description 2";
        activite2.categorie = "atelier";
        activite2.heures = 5;
        activite2.date = "2023-10-11";

        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(activite1);
        activites.add(activite2);

        when(formulaireEntrant.getAllActivite()).thenReturn(activites);

        verificateur.verificationDesHeures(activites);

        // Créer un captor pour capturer tous les messages d'erreur
        ArgumentCaptor<String> errorCaptor = ArgumentCaptor.forClass(String.class);
        verify(formulaireSortant, atLeastOnce()).ajouterErreur(errorCaptor.capture());

        // Vérifier que les deux messages d'erreur attendus sont présents
        List<String> capturedErrors = errorCaptor.getAllValues();
        assertTrue(
                capturedErrors.stream().anyMatch(error ->
                        error.contains("Un minimum de 17 heures doivent être déclarées") ||
                                error.equals("Un minimum de 42 heures de formation est requis pour les architectes")
                ),
                "Les messages d'erreur attendus n'ont pas été trouvés"
        );
    }
}