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
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VerificateurDeFormulaireTest extends VerificateurDeFormulaire {

    @Override
    protected boolean validerLeCycle() {
        return true; // Implémentation fictive pour les tests
    }

    @Override
    public void verificationDesHeures(ArrayList<Activite> listeDesActivites) {
        // Implémentation fictive pour les tests
    }

    @BeforeEach
    void setUp() {
        this.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
        this.formulaireSortant = Mockito.mock(FormulaireSortant.class);
        this.cheminDuFichierEntrant = "src/main/Ressources/input.json";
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
    void testEstUneDateValide() throws IOException {
        Activite activite = new Activite("Cours de Java", "cours", 5, "2021-06-15");
        assertTrue(estUneDateValide(activite));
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
        activites.add(new Activite("Cours de Java", "cours", 15, "2021-06-15")); // Doit générer une erreur
        assertEquals(10, calculerHeuresCours(activites)); // Vérifie que seules 10 heures sont comptabilisées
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
        assertEquals(1, resultats.size()); // Une seule activité valide
    }

    @Test
    void testValiderToutesLesDatesDesActivites() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 5, "2021-06-15"));
        activites.add(new Activite("Cours de Java", "cours", 5, "2024-06-15")); // Date invalide
        ArrayList<Activite> resultats = validerToutesLesDatesDesActivites(activites);
        assertEquals(1, resultats.size()); // Une seule activité valide
    }

    @Test
    void testValiderToutesLesHeuresDesActivites() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", -5, "2021-06-15")); // Heures invalides
        activites.add(new Activite("Cours de Java", "cours", 5, "2021-06-15"));
        ArrayList<Activite> resultats = validerToutesLesHeuresDesActivites(activites);
        assertEquals(2, resultats.size()); // Une seule activité valide
    }
    @Test
    void testCalculerHeuresAtelier() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Atelier 1", "atelier", 5, "2021-06-15"));
        activites.add(new Activite("Atelier 2", "atelier", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresAtelier(activites)); // 5 + 5
    }

    @Test
    void testCalculerHeuresAtelierAvecHeuresExcedentaires() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Atelier 1", "atelier", 15, "2021-06-15")); // Doit compter 10 heures
        assertEquals(10, calculerHeuresAtelier(activites));
    }

    @Test
    void testCalculerHeuresSeminaire() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Séminaire 1", "séminaire", 5, "2021-06-15"));
        activites.add(new Activite("Séminaire 2", "séminaire", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresSeminaire(activites)); // 5 + 5
    }

    @Test
    void testCalculerHeuresColloque() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Colloque 1", "colloque", 5, "2021-06-15"));
        activites.add(new Activite("Colloque 2", "colloque", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresColloque(activites)); // 5 + 5
    }

    @Test
    void testCalculerHeuresConference() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Conférence 1", "conférence", 5, "2021-06-15"));
        activites.add(new Activite("Conférence 2", "conférence", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresConference(activites)); // 5 +  5
    }

    @Test
    void testCalculerHeuresLectureDirige() {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Lecture Dirigée 1", "lecture dirigée", 5, "2021-06-15"));
        activites.add(new Activite("Lecture Dirigée 2", "lecture dirigée", 8, "2021-06-16"));
        assertEquals(13, calculerHeuresLectureDirige(activites)); // 5 + 5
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
        assertEquals(10, CalculerHeureAComptabiliser(activite)); // Doit compter 10 heures
    }

    @Test
    void testCalculerHeureAComptabiliserAvecHeuresValides() {
        Activite activite = new Activite("Atelier 2", "atelier", 5, "2021-06-15");
        assertEquals(5, CalculerHeureAComptabiliser(activite)); // Doit compter 5 heures
    }
    @Test
    void testCreerListeDActivitesValides() throws IOException {
        ArrayList<Activite> activites = new ArrayList<>();
        activites.add(new Activite("Cours de Java", "cours", 5, "2021-06-15"));
        activites.add(new Activite("Atelier de test", "atelier", 8, "2021-06-16"));
        activites.add(new Activite("Séminaire invalide", "inconnu", 3, "2021-06-17")); // Catégorie invalide
        activites.add(new Activite("Cours invalide", "cours", -5, "2021-06-18")); // Heures invalides
        activites.add(new Activite("Conférence valide", "conférence", 4, "2021-06-19"));
        Mockito.when(formulaireEntrant.getAllActivite()).thenReturn(activites);
        Mockito.doNothing().when(formulaireSortant).ecrireLesResultatAuFichier(Mockito.anyString());
        ArrayList<Activite> listeValide = creerListeDActivitesValides();
        assertEquals(4, listeValide.size());
        assertTrue(listeValide.stream().anyMatch(a -> a.getCategorie().equals("cours") && a.getHeures() == 5));
        assertTrue(listeValide.stream().anyMatch(a -> a.getCategorie().equals("atelier") && a.getHeures() == 8));
        assertTrue(listeValide.stream().anyMatch(a -> a.getCategorie().equals("conférence") && a.getHeures() == 4));
    }
}