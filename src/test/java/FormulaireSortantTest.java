import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class FormulaireSortantTest {
    @AfterEach
    void tearDown() {
        File outputFile = new File("output.json");
        if (outputFile.exists()) {
            outputFile.delete();
        }
    }


    @Test
    void testFormulaireSortantInitComplet() throws IOException, ParseException {
        FormulaireSortant formulaireSortant = new FormulaireSortant();
        formulaireSortant.formulaireSortantInit("input.json", "output.json");
        assertNotNull(formulaireSortant.parseur);
    }


    @Test
    void testFichierEntreeInvalide() {
        String[] fichiers = new String[2];
        fichiers[0] = "inp.txt";
        fichiers[1] = "output.json";
        boolean estFichierEntreeValide = fichiers[0] != null && fichiers[0].endsWith(".json");
        assertFalse(estFichierEntreeValide, "Le fichier d'entrée est invalide");
    }
    @Test
    void testFichierSortieInvalide() {
        String[] fichiers = new String[2];
        fichiers[0] = "input.json";
        fichiers[1] = "output.js";
        boolean estValide = fichiers[1] != null && fichiers[1].endsWith(".json");
        assertFalse(estValide, "Le fichier d'entrée est invalide");
    }
    //
    @Test
    void testFichierEntreeSortieInvalides() {
        String[] fichiers = new String[2];
        fichiers[0] = "input.js";
        fichiers[1] = "output";
        boolean estValide = fichiers[1] != null && fichiers[1].endsWith(".json") && fichiers[0] != null && fichiers[0].endsWith(".json");
        assertFalse(estValide, "Le fichier d'entrée est invalide");

    }
    @Test
    void testEcrireLesResultatAuFichierSansErreur() throws IOException, ParseException {
        FormulaireSortant formulaireSortant = new FormulaireSortant();
        formulaireSortant.formulaireSortantInit("input.json", "output.json");
        formulaireSortant.setEstComplet(true);
        formulaireSortant.ecrireLesResultatAuFichier();
        File outputFile = new File("output.json");
        assertNotNull(outputFile);
        assertTrue(outputFile.exists());
    }

    @Test
    void testEcrireLesResultatAuFichierAvecErreur() throws IOException, ParseException {
        FormulaireSortant formulaireSortant = new FormulaireSortant();
        formulaireSortant.formulaireSortantInit("input.json", "output.json");
        formulaireSortant.setEstComplet(false);
        formulaireSortant.ajouterErreur("Erreur 1");
        formulaireSortant.ajouterErreur("Erreur 2");
        formulaireSortant.ecrireLesResultatAuFichier();
        File fichierOutput = new File("output.json");
        assertNotNull(fichierOutput);
        assertTrue(fichierOutput.exists());
    }
    @Test
    void testAjouterErreur() {
        FormulaireSortant formulaireSortant = new FormulaireSortant();
        formulaireSortant.ajouterErreur("Erreur 1");
        assertEquals(1, formulaireSortant.erreurs.size());
        formulaireSortant.ajouterErreur("Erreur 2");
        assertEquals(2, formulaireSortant.erreurs.size());
    }

    @Test
    void testSetEstComplet() {
        FormulaireSortant formulaireSortant = new FormulaireSortant();
        formulaireSortant.setEstComplet(true);
        assertTrue(formulaireSortant.formulaireEstComplet);
        formulaireSortant.setEstComplet(false);
        assertFalse(formulaireSortant.formulaireEstComplet);
    }
}