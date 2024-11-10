import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

class CreateurDeFichierSortieJSONTest {

    private CreateurDeFichierSortieJSON createur;
    private JSONObject objetAModifier;

    @BeforeEach
    void setUp() {
        createur = new CreateurDeFichierSortieJSON();
        objetAModifier = CreateurDeFichierSortieJSON.initialisationDuFichierSortie();
    }

    @Test
    void testInsererErreur() {
        createur.insererErreur(objetAModifier, "Erreur 1");
        assertEquals(1, ((JSONArray) objetAModifier.get("erreurs")).size());
        assertEquals("Erreur 1", ((JSONArray) objetAModifier.get("erreurs")).getFirst());

        createur.insererErreur(objetAModifier, "Erreur 2");
        assertEquals(2, ((JSONArray) objetAModifier.get("erreurs")).size());
        assertEquals("Erreur 2", ((JSONArray) objetAModifier.get("erreurs")).get(1));
    }

    @Test
    void testDossierEstComplet() {
        createur.dossierEstComplet(objetAModifier, true);
        assertTrue((Boolean) objetAModifier.get("complet"));

        createur.dossierEstComplet(objetAModifier, false);
        assertFalse((Boolean) objetAModifier.get("complet"));
    }

    @Test
    void testAfficherResultats() {
        createur.insererErreur(objetAModifier, "Erreur 1");
        createur.dossierEstComplet(objetAModifier, true);

        assertEquals("Erreur 1", ((JSONArray) objetAModifier.get("erreurs")).get(0));
        assertTrue((Boolean) objetAModifier.get("complet"));
    }

    @Test
    void testMiseEnPageFichierSortie() {
        createur.insererErreur(objetAModifier, "Erreur 1");
        createur.dossierEstComplet(objetAModifier, true);

        String contenu = CreateurDeFichierSortieJSON.miseEnPageFichierSortie(objetAModifier);
        String expected = "{\n" +
                "  \"complet\": true,\n" +
                "  \"erreurs\": [\n" +
                "    \"Erreur 1\"\n" +
                "  ]\n" +
                "}\n";
        assertEquals(expected, contenu);
    }

    @Test
    void testMiseEnPageFichierSortieAvecPlusieursErreurs() {
        createur.insererErreur(objetAModifier, "Erreur 1");
        createur.insererErreur(objetAModifier, "Erreur 2");
        createur.dossierEstComplet(objetAModifier, true);

        String contenu = CreateurDeFichierSortieJSON.miseEnPageFichierSortie(objetAModifier);
        String expected = "{\n" +
                "  \"complet\": true,\n" +
                "  \"erreurs\": [\n" +
                "    \"Erreur 1\",\n" +
                "    \"Erreur 2\"\n" +
                "  ]\n" +
                "}\n";
        assertEquals(expected, contenu);
    }

    @Test
    void testSauvegarderFicherResultat() throws IOException {
        createur.insererErreur(objetAModifier, "Erreur 1");
        createur.dossierEstComplet(objetAModifier, true);

        String fichierDeSortie = "test.json";
        createur.sauvegarderFicherResultat(objetAModifier, fichierDeSortie);

        File fichier = new File(fichierDeSortie);
        assertTrue(fichier.exists());

        String contenuFichier = new String(java.nio.file.Files.readAllBytes(fichier.toPath()));
        assertEquals("{\n" +
                "  \"complet\": true,\n" +
                "  \"erreurs\": [\n" +
                "    \"Erreur 1\"\n" +
                "  ]\n" +
                "}\n", contenuFichier);

        fichier.delete();
    }

    @Test
    void testInitialisationDuFichierSortie() {
        JSONObject objet = CreateurDeFichierSortieJSON.initialisationDuFichierSortie();
        assertFalse((Boolean) objet.get("complet"));
        assertEquals(0, ((JSONArray) objet.get("erreurs")).size());
    }

    @Test
    void testMultipleErrorsAndCompletion() {
        createur.insererErreur(objetAModifier, "Erreur 1");
        createur.insererErreur(objetAModifier, "Erreur 2");
        createur.dossierEstComplet(objetAModifier, false);

        assertFalse((Boolean) objetAModifier.get("complet"));
        assertEquals(2, ((JSONArray) objetAModifier.get("erreurs")).size());
    }
}

//le reste des couverture est faite dans les test du `FormulaireSortant`