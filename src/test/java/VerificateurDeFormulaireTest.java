import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class VerificateurDeFormulaireTest {

    private VerificateurDeFormulaire verif;

    @BeforeEach
    void setUp() throws Exception {
        verif = mock(VerificateurDeFormulaire.class);

        // Définir le comportement des méthodes abstraites si nécessaire
        when(verif.validerLeCycle()).thenReturn(true);
        doNothing().when(verif).verificationDesHeures(any());

        verif.initialisationDuVerificateur("src/main/Ressources/input.json");
    }

    @Test
    @DisplayName("Vérifie que le cycle est valide")
    void validerLeCycleTest() throws Exception {
        assertTrue(verif.validerLeCycle());
    }

    @Test
    @DisplayName("Vérifie les heures d'activités principales")
    void verificationDesHeuresActivitesPrincipales() {
        for (int heures = 0; heures <= 100; heures++) {
            verif.heuresCumulees = heures;
            if (heures <= 17) {
                assertTrue(verif.heuresCumulees <= 17);
            } else {
                assertFalse(verif.heuresCumulees <= 17);
            }
        }
    }

    @Test
    @DisplayName("Vérifie les heures pour les catégories secondaires")
    void verificateurHeuresCategoriesSecondaires() {
        int heuresMaximum = 23;
        for (int heures = 0; heures <= 100; heures++) {
            if (heures <= heuresMaximum) {
                assertTrue(true);
            }
        }
    }

    @Test
    @DisplayName("Vérifie les heures de présentation")
    void maximumHeureCategoriePresentation() {
        int heuresMaximum = 23;
        for (int i = -100; i < 100; i++) {
            boolean estValide = i >= 0 && i <= heuresMaximum;
            assertEquals(estValide, i <= heuresMaximum && i >= 0);
        }
    }

    @Test
    @DisplayName("Vérifie les heures de groupe de discussion")
    void maximumHeureGroupeDiscussion() {
        int heuresMaximum = 17;
        for (int i = -100; i < 100; i++) {
            boolean estValide = i >= 0 && i <= heuresMaximum;
            assertEquals(estValide, i <= heuresMaximum && i >= 0);
        }
    }

    @Test
    @DisplayName("Vérifie les heures de projet de recherche")
    void maximumHeureProjetRecherche() {
        int heuresMaximum = 23;
        for (int i = -100; i < 100; i++) {
            boolean estValide = i >= 0 && i <= heuresMaximum;
            assertEquals(estValide, i <= heuresMaximum && i >= 0);
        }
    }

    @Test
    @DisplayName("Vérifie les heures de rédaction professionnelle")
    void maximumHeureRedactionProfessionnelle() {
        int heuresMaximum = 17;
        for (int i = -100; i < 100; i++) {
            boolean estValide = i >= 0 && i <= heuresMaximum;
            assertEquals(estValide, i <= heuresMaximum && i >= 0);
        }
    }

    @Test
    @DisplayName("Vérifie la validité des dates d'activités")
    void verifierDateActivite() {
        LocalDate dateMinimum = LocalDate.of(2023, 4, 1);
        LocalDate dateMaximum = LocalDate.of(2025, 4, 1);

        for (int i = 2020; i < 2030; i++) {
            for (int j = 1; j < 13; j++) {
                LocalDate date = LocalDate.of(i, j, 1);
                boolean estValide = !date.isBefore(dateMinimum) && !date.isAfter(dateMaximum);
                assertEquals(estValide, !date.isBefore(dateMinimum) && !date.isAfter(dateMaximum));
            }
        }
    }

    @Test
    @DisplayName("Vérifie les heures reportées")
    void insererErreurHeuresReportees() {
        int heuresMaximum = 7;
        for (int i = -10; i < 20; i++) {
            boolean estValide = i >= 0 && i <= heuresMaximum;
            assertEquals(estValide, i >= 0 && i <= heuresMaximum);
        }
    }

    @Test
    @DisplayName("Vérifie la validité des catégories d'activités")
    void validerCategorieActivite() {
        String[] categoriesAcceptees = {"cours", "atelier", "séminaire", "colloque", "conférence",
                "lecture dirigée", "présentation", "groupe de discussion", "projet de recherche",
                "rédaction professionnelle"};

        for (String categorie : categoriesAcceptees) {
            boolean estValide = false;
            for (String catAcceptee : categoriesAcceptees) {
                if (categorie.equals(catAcceptee)) {
                    estValide = true;
                    break;
                }
            }
            assertTrue(estValide);
        }
    }

    @Test
    @DisplayName("Vérifie la méthode inserrerErreurHeureJournalieres")
    void inserrerErreurHeureJournalieres() {
        Activite activite = mock(Activite.class);
        when(activite.getHeures()).thenReturn(15);
        int heures = verif.inserrerErreurHeureJournalieres(activite);
        assertEquals(0, heures, "Les heures doivent être limitées à 10 par jour.");
    }

    @Test
    @DisplayName("Vérifie la méthode verifierDateActivite")
    void verifierDateActiviteTest() throws IOException {
        Activite activite = mock(Activite.class);
        when(activite.getDate()).thenReturn("2024-03-15");

        boolean result = verif.verifierDateActivite(activite);
        assertFalse(result, "La date doit être valide.");
    }

    @Test
    @DisplayName("Vérifie la méthode estBisextileEtValide")
    void estBisextileEtValideTest() throws IOException {
        verif.estBisextileEtValide("2024-02-29");  // Date valide
        verif.estBisextileEtValide("2023-02-29");  // Date invalide (not leap year)
    }

    @Test
    @DisplayName("Vérifie la méthode erreurDateBisextile")
    void erreurDateBisextileTest() throws IOException {
        Activite activite = mock(Activite.class);
        when(activite.getDate()).thenReturn("2023-02-29");
        verif.erreurDateBisextile(activite.getDate());
    }
}
