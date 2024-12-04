import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GestionaireDeStatistiquesTest {
    JSONObject objetAModifier;

    @BeforeEach
    void setUp() throws IOException, ParseException {
        objetAModifier = GestionaireDeStatistiques.creationDuFichierStatistiqueVierge();
    }

    @Test
    void lectureDuFichierStatistiques() {
    }

    @Test
    void incrementerUneStatistique() throws IOException, ParseException {
        objetAModifier = GestionaireDeStatistiques.incrementerUneStatistique("nombre_total_de_declarations_traitées");
        assertEquals(1, Integer.parseInt(objetAModifier.get("nombre_total_de_declarations_traitées").toString()));

        objetAModifier = GestionaireDeStatistiques.incrementerUneStatistique("nombre_total_de_declarations_traitées");
        assertEquals(2, Integer.parseInt(objetAModifier.get("nombre_total_de_declarations_traitées").toString()));

        objetAModifier = GestionaireDeStatistiques.creationDuFichierStatistiqueVierge();
        objetAModifier = GestionaireDeStatistiques.incrementerUneStatistique("nombre_total_de_declarations_sexe_inconnu");
        assertEquals(1, Integer.parseInt(objetAModifier.get("nombre_total_de_declarations_sexe_inconnu").toString()));
    }

    @Test
    void miseEnPageStatistiques() {

        String contenu = GestionaireDeStatistiques.miseEnPageStatistiques(objetAModifier);
        String expected = "{\n" +
                "    \"nombre_total_de_declarations_traitées\": \"0\",\n" +
                "    \"nombre_total_de_declarations_complètes\": \"0\",\n" +
                "    \"nombre_total_de_declarations_incomplètes_ou_invalides\": \"0\",\n" +
                "    \"nombre_total_de_declarations_hommes\": \"0\",\n" +
                "    \"nombre_total_de_declarations_femmes\": \"0\",\n" +
                "    \"nombre_total_de_declarations_sexe_inconnu\": \"0\",\n" +
                "    \"nombre_total_activitées_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
                "    \"nombre_activitées_par_catégorie_dans_les_déclarations_valides_incomplètes\": \"0\",\n" +
                "    \"nombre_total_de_déclarations_valides_et_complètes_par_ordre_professionnel\": \"0\",\n" +
                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_par_ordre_professionnel\": \"0\",\n" +
                "    \"nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide\": \"0\"\n" +
                "}\n";
        assertEquals(expected, contenu);
    }

    @Test
    void sauvegarderFicherStatistiques() throws IOException, ParseException {
        objetAModifier = GestionaireDeStatistiques.creationDuFichierStatistiqueVierge();


        String fichierDeSortie = "src/main/Ressources/testStats.json";
        GestionaireDeStatistiques.sauvegarderFicherStatistiques(objetAModifier, fichierDeSortie);

        File fichier = new File(fichierDeSortie);
        assertTrue(fichier.exists());

        String contenuFichier = new String(java.nio.file.Files.readAllBytes(fichier.toPath()));
        assertEquals("{\n" +
                "    \"nombre_total_de_declarations_traitées\": \"0\",\n" +
                "    \"nombre_total_de_declarations_complètes\": \"0\",\n" +
                "    \"nombre_total_de_declarations_incomplètes_ou_invalides\": \"0\",\n" +
                "    \"nombre_total_de_declarations_hommes\": \"0\",\n" +
                "    \"nombre_total_de_declarations_femmes\": \"0\",\n" +
                "    \"nombre_total_de_declarations_sexe_inconnu\": \"0\",\n" +
                "    \"nombre_total_activitées_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
                "    \"nombre_activitées_par_catégorie_dans_les_déclarations_valides_incomplètes\": \"0\",\n" +
                "    \"nombre_total_de_déclarations_valides_et_complètes_par_ordre_professionnel\": \"0\",\n" +
                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_par_ordre_professionnel\": \"0\",\n" +
                "    \"nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide\": \"0\"\n" +
                "}\n", contenuFichier);

        fichier.delete();
    }
}