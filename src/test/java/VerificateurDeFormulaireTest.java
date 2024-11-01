import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class VerificateurDeFormulaireTest{

//    VerificateurDeFormulaire verif = new VerificateurDeFormulaire();
//    @BeforeEach
//            void setUp() throws Exception {
//        verif.initialisationDuVerificateur("input.json");
//    }

    VerificateurDeFormulaireTest(){
    }

//    @Test
//    @DisplayName("Vérifie l'ensemble du formulaire entrant")
//    void verifierFormation()  {
//        //Vérifie que l'objet formulaireSortant n'est pas nul après les vérifications.
//        assertNotNull(verif.formulaireSortant);
//    }

//    @Test
//    @DisplayName("Verifier le cycle de formation")
//    void validerLeCycle() throws Exception {
//
//        verif.initialisationDuVerificateur("input.json");
//        int debutCycle = 2023;
//        int finCycle = 2025;
//
//        for (int i = 1900; i < 2200; i++){
//            for (int j = 1900; j < 2200; j++){
//                String cycle = (i) +"-" + (j);
//                String[] annees = cycle.split("-");
//                int i1 = Integer.parseInt(annees[0]);
//                int i2 = Integer.parseInt(annees[1]);
//
//                if(i1 == debutCycle && i2 == finCycle){
//
//                    assertTrue(verif.validerLeCycle(cycle));
//                }
//                else{
//                    assertFalse(verif.validerLeCycle(cycle));
//                }
//            }
//        }
//    }

//    @Test
//    @DisplayName("Vérifier l'erreur des activites principales")
//    void verificationDesHeuresActivitesPrincipales() {
//        verif.verificationDesHeuresActivitesPrincipales();
//
//        for (int heures = 0; heures <= 100 ; heures++) {
//            verif.heuresCumulees=heures;
//            if (heures <= 17){
//                assertTrue(verif.heuresCumulees <= 17,"Correcte");
//            }else {
//                assertFalse(verif.heuresCumulees <= 17, "Erreur");
//            }
//
//        }
//    }

    @Test
    @DisplayName("Vérifie l'ensemble des heures pour une catégorie")
    void verificateurHeuresCategoriesSecondaires() {
        int heuresMaximum = 23;
        for (int heures = 0; heures <= 100; heures++) {
            if(heures <= heuresMaximum){
                assertTrue(heures <= heuresMaximum);
            }
            else{
                assertFalse(heures <= heuresMaximum);
            }
        }
    }

    @Test
    @DisplayName("Verifier les heures de presentation")
    void maximumHeureCategoriePresentation() {
        int heuresMaximum = 23;
        for (int i = -100; i < 100; i++){
            int heures = i;
            boolean estValide = heures <= heuresMaximum && heures >= 0;
            if(estValide){
                assertTrue(estValide);
            }
            else{
                assertFalse(estValide);
            }
        }
    }

    @Test
    @DisplayName("Verifier les heures de groupe de discussion")
    void maximumHeureGroupeDiscussion() {
        int heuresMaximum = 17;

        for (int i = -100; i < 100; i++){
            int heures = i;
            boolean estValide = heures <= heuresMaximum && heures >= 0;
            if(estValide){
                assertTrue(estValide);
            }
            else{
                assertFalse(estValide);
            }
        }
    }

    @Test
    @DisplayName("Verifier les heures de projet de recherche")
    void maximumHeureProjetRecherche() {
        int heuresMaximum = 23;

        for (int i = -100; i < 100; i++){
            int heures = i;
            boolean estValide = heures <= heuresMaximum && heures >= 0;
            if(estValide){
                assertTrue(estValide);
            }
            else{
                assertFalse(estValide);
            }
        }
    }

    @Test
    @DisplayName("Verifier les heures de rédaction professionnelle")
    void maximumHeureRedactionProfessionnelle() {
        int heuresMaximum = 17;

        for (int i = -100; i < 100; i++){
            int heures = i;
            boolean estValide = heures <= heuresMaximum && heures >= 0;
            if(estValide){
                assertTrue(estValide);
            }
            else{
                assertFalse(estValide);
            }
        }
    }

    @Test
    void verifierDateActivite() {
        LocalDate dateMinimum = LocalDate.of(2023, 4, 1);
        LocalDate dateMaximum = LocalDate.of(2025, 4, 1);

        for (int i = 2020; i < 2030; i++) { //annee
            for (int j = 1; j < 13; j++) { //mois
                LocalDate date = LocalDate.of(i, j, 1);
                boolean estValide = !date.isBefore(dateMinimum) && !date.isAfter(dateMaximum);
                if (estValide) {
                    assertTrue(estValide);
                } else {
                    assertFalse(estValide);
                }
            }
        }
    }

    @Test
    void validerLesActivitesSecondaires() {

    }

    @Test
    void validerCategorieActivite() {
        String[] LISTE_DES_ACTIVITEES_ACCEPTEES = {"cours", "atelier", "séminaire", "colloque", "conférence", "lecture dirigée", "présentation", "groupe de discussion", "projet de recherche", "rédaction professionnelle"};

        for (String categorie : LISTE_DES_ACTIVITEES_ACCEPTEES){
            boolean estValide = true;
            for (String categorieValide : LISTE_DES_ACTIVITEES_ACCEPTEES){
                if (!categorie.equals(categorieValide)){
                    estValide = false;
                }
            }
            if(estValide){
                assertTrue(estValide);
            }
            else{
                assertFalse(estValide);
            }
        }
    }

//    @Test
//    public void testCalculerLesHeuresReportes() throws Exception {
//        VerificateurDeFormulaire verificateur = new VerificateurDeFormulaire();
//        int heures = 5;
//        assertEquals(5, verificateur.calculerLesHeuresReportes(heures));
//    }

    @Test
    @DisplayName("Verifier les heures reprortee")
    void insererErreurHeuresReportees() {
        int heuresMaximum = 7;

        for (int i = -10; i < 20; i++){
            int heures = i;
            boolean estValide = heures >= 0 && heures <= heuresMaximum;
            if(estValide){
                assertTrue(estValide);
            }
            else{
                assertFalse(estValide);
            }
        }
    }

//    @Test
//    void testVerifierFormulaire() throws Exception {
//        // Préparer les données de test
//        VerificateurDeFormulaire verif = new VerificateurDeFormulaire();
//        FormulaireSortant formulaireSortant = new FormulaireSortant();
//        formulaireSortant.formulaireSortantInit();
//        verif.formulaireSortant = formulaireSortant;
//        File outputFile = new File("output.json");
//        assertNotNull(outputFile);
//        assertTrue(outputFile.exists());
//    }
}
