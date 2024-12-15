//import org.json.simple.JSONObject;
//import org.json.simple.parser.ParseException;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.io.TempDir;
//
//import java.io.*;
//import java.nio.file.Path;
//import java.util.ArrayList;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.when;
//
//class GestionaireDeStatistiquesTest {
//    JSONObject objetAModifier;
//
//    @BeforeEach
//    void setUp() throws IOException, ParseException {
//        objetAModifier = GestionaireDeStatistiques.creationDuFichierStatistiqueVierge();
//    }
////    @Test
////    void lectureDuFichierStatistiques() throws IOException, ParseException {
////        // Créer un fichier vierge pour simuler un fichier JSON existant
////        String fichierDeSortie = "src/main/Ressources/statistiques.json";
////        GestionaireDeStatistiques.sauvegarderFicherStatistiques(objetAModifier, fichierDeSortie);
////
////        // Lecture d'un fichier existant
////        JSONObject fichierLu = GestionaireDeStatistiques.lectureDuFichierStatistiques();
////        assertNotNull(fichierLu);
////
////        // Supprimer le fichier temporaire
////        new File(fichierDeSortie).delete();
////    }
////    @Test
////    void lectureDuFichierStatistiquesFichierInexistant() throws IOException, ParseException {
////        // Simuler un fichier inexistant
////        File fichier = new File("src/test/resources/statistiques_inexistant.json");
////        if (fichier.exists()) fichier.delete();
////
////        JSONObject fichierLu = GestionaireDeStatistiques.lectureDuFichierStatistiques();
////        assertNotNull(fichierLu);
////    }
//
//    @Test
//    void testLectureDuFichierStatistiques_SuccessfulRead() throws IOException, ParseException {
//        File tempFile = tempDir.resolve("statistiques.json").toFile();
//        try (FileWriter writer = new FileWriter(tempFile)) {
//            writer.write("{\"nombre_total_de_declarations_traitées\": \"0\"}");
//        }
//        GestionaireDeStatistiques.sauvegarderFicherStatistiques(new JSONObject(), tempFile.getPath());
//        JSONObject result = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("0", result.get("nombre_total_de_declarations_traitées"));
//    }
//
//    @TempDir
//    Path tempDir;
//    @Test
//    void testLectureDuFichierStatistiques_FileNotFound() throws IOException, ParseException {
//        File tempFile = tempDir.resolve("statistiques.json").toFile();
//        assertFalse(tempFile.exists());
//        JSONObject result = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertFalse(tempFile.exists());
//        assertEquals("0", result.get("nombre_total_de_declarations_traitées"));
//    }
//
//    @Test
//    void testLectureDuFichierStatistiques_InvalidJson() {
//        File originalFile = new File("src/main/Ressources/statistiques.json");
//        File backupFile = new File("src/main/Ressources/statistiques_backup.json");
//        if (originalFile.exists()) {
//            originalFile.renameTo(backupFile);
//        }
//        try (FileWriter writer = new FileWriter(originalFile)) {
//            writer.write("invalid json");
//        } catch (IOException e) {
//            fail("Failed to write to temporary file");
//        }
//        assertThrows(ParseException.class, () -> {
//            GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        });
//        if (backupFile.exists()) {
//            backupFile.renameTo(originalFile);
//        }
//    }
//
//    @Test
//    void incrementerUneStatistique() throws IOException {
//        objetAModifier = GestionaireDeStatistiques.incrementerUneStatistique("nombre_total_de_declarations_traitées", 1);
//        assertEquals(1, Integer.parseInt(objetAModifier.get("nombre_total_de_declarations_traitées").toString()));
//
//        objetAModifier = GestionaireDeStatistiques.incrementerUneStatistique("nombre_total_de_declarations_traitées", 1);
//        assertEquals(2, Integer.parseInt(objetAModifier.get("nombre_total_de_declarations_traitées").toString()));
//
//        objetAModifier = GestionaireDeStatistiques.creationDuFichierStatistiqueVierge();
//        objetAModifier = GestionaireDeStatistiques.incrementerUneStatistique("nombre_total_de_declarations_sexe_inconnu", 1);
//        assertEquals(1, Integer.parseInt(objetAModifier.get("nombre_total_de_declarations_sexe_inconnu").toString()));
//    }
//    @Test
//    void incrementerUneStatistique_Success() throws IOException {
//        objetAModifier = GestionaireDeStatistiques.incrementerUneStatistique("nombre_total_de_declarations_traitées", 1);
//        assertNotNull(objetAModifier);
//        assertEquals("1", objetAModifier.get("nombre_total_de_declarations_traitées").toString());
//    }
//
//    @Test
//    void incrementerUneStatistique_ParseException() throws IOException {
//        String fichierCorrompu = "src/main/Ressources/statistiques.json";
//        try (FileWriter writer = new FileWriter(fichierCorrompu)) {
//            writer.write("Contenu non JSON");
//        }
//
//        JSONObject result = GestionaireDeStatistiques.incrementerUneStatistique("nombre_total_de_declarations_traitées", 1);
//        assertNull(result);
//    }
//
//
//    @Test
//    void miseEnPageStatistiques() {
//
//        String contenu = GestionaireDeStatistiques.miseEnPageStatistiques(objetAModifier);
//        String expected = "{\n" +
//                "    \"nombre_total_de_declarations_traitées\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_complètes\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_incomplètes_ou_invalides\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_hommes\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_femmes\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_sexe_inconnu\": \"0\",\n" +
//                "    \"nombre_total_activitées_dans_les_déclarations_valides_complètes_ou_incompletes\": \"0\",\n" +
//                "    \"nombre_de_cours_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_atelier_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_séminaire_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_colloque_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_conférence_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_lecture_dirigée_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_présentation_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_groupe_de_discussion_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_projet_de_recherche_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_rédaction_professionnelle_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valides_et_complètes_architectes\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valides_et_complètes_psychologues\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valides_et_complètes_géologues\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valides_et_complètes_podiatres\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_architectes\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_psychologues\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_géologues\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_podiatres\": \"0\",\n" +
//                "    \"nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide\": \"0\"\n" +
//                "}\n";
//        assertEquals(expected, contenu);
//    }
//
//    @Test
//    void sauvegarderFicherStatistiques() throws IOException {
//        objetAModifier = GestionaireDeStatistiques.creationDuFichierStatistiqueVierge();
//
//
//        String fichierDeSortie = "src/main/Ressources/testStats.json";
//        GestionaireDeStatistiques.sauvegarderFicherStatistiques(objetAModifier, fichierDeSortie);
//
//        File fichier = new File(fichierDeSortie);
//        assertTrue(fichier.exists());
//
//        String contenuFichier = new String(java.nio.file.Files.readAllBytes(fichier.toPath()));
//        assertEquals("{\n" +
//                "    \"nombre_total_de_declarations_traitées\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_complètes\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_incomplètes_ou_invalides\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_hommes\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_femmes\": \"0\",\n" +
//                "    \"nombre_total_de_declarations_sexe_inconnu\": \"0\",\n" +
//                "    \"nombre_total_activitées_dans_les_déclarations_valides_complètes_ou_incompletes\": \"0\",\n" +
//                "    \"nombre_de_cours_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_atelier_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_séminaire_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_colloque_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_conférence_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_lecture_dirigée_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_présentation_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_groupe_de_discussion_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_projet_de_recherche_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_de_rédaction_professionnelle_dans_les_déclarations_valides_et_complètes\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valides_et_complètes_architectes\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valides_et_complètes_psychologues\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valides_et_complètes_géologues\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valides_et_complètes_podiatres\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_architectes\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_psychologues\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_géologues\": \"0\",\n" +
//                "    \"nombre_total_de_déclarations_valide_complètes_ou_incomplètes_podiatres\": \"0\",\n" +
//                "    \"nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide\": \"0\"\n" +
//                "}\n", contenuFichier);
//
//        fichier.delete();
//    }
//
//    @Test
//    void testAfficherLesStatistiquesALaConsole() {
//        try {
//            GestionaireDeStatistiques.creationDuFichierStatistiqueVierge();
//        } catch (IOException e) {
//            fail("Erreur inattendue lors de la création du fichier vierge.");
//        }
//        ByteArrayOutputStream sortieConsole = new ByteArrayOutputStream();
//        System.setOut(new PrintStream(sortieConsole));
//
//        GestionaireDeStatistiques.afficherLesStatistiquesALaConsole();
//
//        String sortie = sortieConsole.toString();
//        assertTrue(sortie.contains("\"nombre_total_de_declarations_traitées\": \"0\""), "Les statistiques doivent être affichées correctement.");
//    }
//
//    @Test
//    void testAfficherLesStatistiquesALaConsole_ParseException() {
//        try (FileWriter writer = new FileWriter("src/main/Ressources/statistiques.json")) {
//            writer.write("contenu non JSON");
//        } catch (IOException e) {
//            fail("Erreur inattendue lors de la corruption du fichier JSON.");
//        }
//        ByteArrayOutputStream sortieConsole = new ByteArrayOutputStream();
//        System.setOut(new PrintStream(sortieConsole));
//
//        GestionaireDeStatistiques.afficherLesStatistiquesALaConsole();
//
//        String sortie = sortieConsole.toString();
//        assertTrue(sortie.contains("Le fichier fourni ne contient pas des information dans le bon format"), "Le message d'erreur pour ParseException doit être affiché.");
//    }
//
//    @Test
//    void testAfficherLesStatistiquesALaConsole_IOException() {
//        File fichierOriginal = new File("src/main/Ressources/statistiques.json");
//        File dossierInvalide = new File("src/main/Ressources/statistiques.json");
//
//        try {
//            if (fichierOriginal.exists()) {
//                fichierOriginal.renameTo(new File("src/main/Ressources/statistiques_temp.json"));
//            }
//            dossierInvalide.mkdir();
//            ByteArrayOutputStream sortieConsole = new ByteArrayOutputStream();
//            System.setOut(new PrintStream(sortieConsole));
//            GestionaireDeStatistiques.afficherLesStatistiquesALaConsole();
//            String sortie = sortieConsole.toString();
//            assertTrue(sortie.contains("Le chemin de fichier donné n'existe pas ou est innaccessible"), "Le message d'erreur pour IOException doit être affiché.");
//        } finally {
//            dossierInvalide.delete();
//            File fichierTemp = new File("src/main/Ressources/statistiques_temp.json");
//            if (fichierTemp.exists()) {
//                fichierTemp.renameTo(fichierOriginal);
//            }
//        }
//    }
//
//
//    /** *******************************************
//     * permis
//     * **********************************************/
//
//    @Test
//    void testComptabiliserPermisInvalide_CorrespondanceTrouvee() throws IOException, ParseException {
//        ArrayList<String> erreurs = new ArrayList<>();
//        erreurs.add("numéro de permis invalide");
//        erreurs.add("autre erreur");
//
//        GestionaireDeStatistiques.comptabiliserPermisInvalide(erreurs);
//
//        JSONObject statistiques = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", statistiques.get("nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide").toString());
//    }
//    @Test
//    void testComptabiliserPermisInvalide_ListeVide() throws IOException, ParseException {
//        ArrayList<String> erreurs = new ArrayList<>();
//
//        GestionaireDeStatistiques.comptabiliserPermisInvalide(erreurs);
//
//        JSONObject statistiques = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("0", statistiques.get("nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide").toString());
//    }
//
//
//    @Test
//    void testComptabiliserPermisInvalide_PasDeCorrespondance() throws IOException, ParseException {
//        ArrayList<String> erreurs = new ArrayList<>();
//        erreurs.add("erreur aléatoire");
//        erreurs.add("format incorrect");
//
//        GestionaireDeStatistiques.comptabiliserPermisInvalide(erreurs);
//
//        JSONObject statistiques = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("0", statistiques.get("nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide").toString());
//    }
//
//
//    @Test
//    void testComptabiliserPermisInvalide_InvalideSeulement() throws IOException, ParseException {
//        ArrayList<String> erreurs = new ArrayList<>();
//        erreurs.add("numéro invalide");
//
//        GestionaireDeStatistiques.comptabiliserPermisInvalide(erreurs);
//
//        JSONObject statistiques = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("0", statistiques.get("nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide").toString());
//    }
//
//
//    @Test
//    void testComptabiliserPermisInvalide_PermisSeulement() throws IOException, ParseException {
//        ArrayList<String> erreurs = new ArrayList<>();
//        erreurs.add("numéro de permis correct");
//
//        GestionaireDeStatistiques.comptabiliserPermisInvalide(erreurs);
//
//        JSONObject statistiques = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("0", statistiques.get("nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide").toString());
//    }
//
//
//    @Test
//    void testComptabiliserPermisInvalide_InvalideEtPermis() throws IOException, ParseException {
//        ArrayList<String> erreurs = new ArrayList<>();
//        erreurs.add("numéro de permis invalide");
//
//        GestionaireDeStatistiques.comptabiliserPermisInvalide(erreurs);
//
//        JSONObject statistiques = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", statistiques.get("nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide").toString());
//    }
//
//
//
//    /** *******************************************
//     * sex
//     * **********************************************/
//
//
//    @Test
//    void testComptabiliserSexe_SexeInconnu() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserSexe(0);
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_declarations_sexe_inconnu").toString());
//    }
//
//    @Test
//    void testComptabiliserSexe_Hommes() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserSexe(1);
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_declarations_hommes").toString());
//    }
//
//    @Test
//    void testComptabiliserSexe_Femmes() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserSexe(2);
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_declarations_femmes").toString());
//    }
//
//    @Test
//    void testComptabiliserSexe_DefaultCase() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserSexe(3);
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//
//        assertEquals("0", stats.get("nombre_total_de_declarations_sexe_inconnu").toString());
//        assertEquals("0", stats.get("nombre_total_de_declarations_hommes").toString());
//        assertEquals("0", stats.get("nombre_total_de_declarations_femmes").toString());
//    }
//
//
//    @Test
//    void testComptabiliserDeclarationsTotales() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsTotales();
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_declarations_traitées").toString());
//    }
//
//
//    @Test
//    void testComptabiliserDeclarationsValidesEtCompletesParOrdre_Architectes() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValidesEtCompletesParOrdre("architectes");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_déclarations_valides_et_complètes_architectes").toString());
//    }
//
//    @Test
//    void testComptabiliserDeclarationsValidesEtCompletesParOrdre_Psychologues() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValidesEtCompletesParOrdre("psychologues");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_déclarations_valides_et_complètes_psychologues").toString());
//    }
//
//    @Test
//    void testComptabiliserDeclarationsValidesEtCompletesParOrdre_Geologues() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValidesEtCompletesParOrdre("géologues");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_déclarations_valides_et_complètes_géologues").toString());
//    }
//
//    @Test
//    void testComptabiliserDeclarationsValidesEtCompletesParOrdre_Podiatres() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValidesEtCompletesParOrdre("podiatres");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_déclarations_valides_et_complètes_podiatres").toString());
//    }
//
//    @Test
//    void testComptabiliserDeclarationsValidesEtCompletesParOrdre_Default() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValidesEtCompletesParOrdre("autre");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("0", stats.get("nombre_total_de_déclarations_valides_et_complètes_architectes").toString());
//        assertEquals("0", stats.get("nombre_total_de_déclarations_valides_et_complètes_psychologues").toString());
//        assertEquals("0", stats.get("nombre_total_de_déclarations_valides_et_complètes_géologues").toString());
//        assertEquals("0", stats.get("nombre_total_de_déclarations_valides_et_complètes_podiatres").toString());
//    }
//
//
//    @Test
//    void testComptabiliserDeclarationsValideCompleteOuIncompletesParOrdre_Architectes() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValideCompleteOuIncompletesParOrdre("architectes");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_architectes").toString());
//    }
//
//    @Test
//    void testComptabiliserDeclarationsValideCompleteOuIncompletesParOrdre_Psychologues() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValideCompleteOuIncompletesParOrdre("psychologues");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_psychologues").toString());
//    }
//
//    @Test
//    void testComptabiliserDeclarationsValideCompleteOuIncompletesParOrdre_Geologues() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValideCompleteOuIncompletesParOrdre("géologues");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_géologues").toString());
//    }
//
//    @Test
//    void testComptabiliserDeclarationsValideCompleteOuIncompletesParOrdre_Podiatres() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValideCompleteOuIncompletesParOrdre("podiatres");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_podiatres").toString());
//    }
//
//    @Test
//    void testComptabiliserDeclarationsValideCompleteOuIncompletesParOrdre_Default() throws IOException, ParseException {
//        GestionaireDeStatistiques.comptabiliserDeclarationsValideCompleteOuIncompletesParOrdre("autre");
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//
//        assertEquals("0", stats.get("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_architectes").toString());
//        assertEquals("0", stats.get("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_psychologues").toString());
//        assertEquals("0", stats.get("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_géologues").toString());
//        assertEquals("0", stats.get("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_podiatres").toString());
//    }
//
//    @Test
//    void testComptabiliserCoursDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "cours", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "atelier", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserCoursDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_cours_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//
//    @Test
//    void testComptabiliserAtelierDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "atelier", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "cours", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserAtelierDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_atelier_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//    @Test
//    void testComptabiliserSeminaireDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "séminaire", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "atelier", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserSeminaireDansLesDeclarationsValidesEtCompletes(activites);
//
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_séminaire_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//    @Test
//    void testComptabiliserColloqueDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "colloque", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "cours", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserColloqueDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_colloque_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//    @Test
//    void testComptabiliserConferenceDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "conférence", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "atelier", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserConferenceDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_conférence_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//    @Test
//    void testComptabiliserLectureDirigeeDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "lecture_dirigée", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "cours", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserLectureDirigeeDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_lecture_dirigée_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//
//    @Test
//    void testComptabiliserPresentationDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "présentation", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "atelier", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserPresentationDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_présentation_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//    @Test
//    void testComptabiliserGroupeDeDiscussionDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "groupe_de_discussion", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "cours", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserGroupeDeDiscussionDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_groupe_de_discussion_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//    @Test
//    void testComptabiliserProjetDeRechercheDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "projet_de_recherche", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "séminaire", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserProjetDeRechercheDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_projet_de_recherche_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//    @Test
//    void testComptabiliserRedactionProfessionnelleDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "rédaction_professionnelle", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "colloque", 3, "2023-10-02"));
//
//        GestionaireDeStatistiques.comptabiliserRedactionProfessionnelleDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_rédaction_professionnelle_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//    @Test
//    void testComptabiliserActivitesDansLesDeclarationsValidesEtCompletes() throws Exception {
//        ArrayList<Activite> activites = new ArrayList<>();
//        activites.add(new Activite("Description 1", "cours", 2, "2023-10-01"));
//        activites.add(new Activite("Description 2", "atelier", 3, "2023-10-02"));
//        activites.add(new Activite("Description 3", "séminaire", 1, "2023-10-03"));
//        activites.add(new Activite("Description 4", "colloque", 4, "2023-10-04"));
//        activites.add(new Activite("Description 5", "conférence", 2, "2023-10-05"));
//        activites.add(new Activite("Description 6", "lecture_dirigée", 3, "2023-10-06"));
//        activites.add(new Activite("Description 7", "présentation", 2, "2023-10-07"));
//        activites.add(new Activite("Description 8", "groupe_de_discussion", 1, "2023-10-08"));
//        activites.add(new Activite("Description 9", "projet_de_recherche", 5, "2023-10-09"));
//        activites.add(new Activite("Description 10", "rédaction_professionnelle", 2, "2023-10-10"));
//        activites.add(new Activite("Description 11", "autre", 2, "2023-10-11"));
//
//        GestionaireDeStatistiques.comptabiliserActivitesDansLesDeclarationsValidesEtCompletes(activites);
//
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_de_cours_dans_les_déclarations_valides_et_complètes").toString());
//        assertEquals("1", stats.get("nombre_de_atelier_dans_les_déclarations_valides_et_complètes").toString());
//        assertEquals("1", stats.get("nombre_de_séminaire_dans_les_déclarations_valides_et_complètes").toString());
//        assertEquals("1", stats.get("nombre_de_colloque_dans_les_déclarations_valides_et_complètes").toString());
//        assertEquals("1", stats.get("nombre_de_conférence_dans_les_déclarations_valides_et_complètes").toString());
//        assertEquals("1", stats.get("nombre_de_lecture_dirigée_dans_les_déclarations_valides_et_complètes").toString());
//        assertEquals("1", stats.get("nombre_de_présentation_dans_les_déclarations_valides_et_complètes").toString());
//        assertEquals("1", stats.get("nombre_de_groupe_de_discussion_dans_les_déclarations_valides_et_complètes").toString());
//        assertEquals("1", stats.get("nombre_de_projet_de_recherche_dans_les_déclarations_valides_et_complètes").toString());
//        assertEquals("1", stats.get("nombre_de_rédaction_professionnelle_dans_les_déclarations_valides_et_complètes").toString());
//    }
//
//    @Test
//    void testComptabiliserActivitesDansLesDeclarationsValidesCompletesOuIncompletes() throws Exception {
//        GestionaireDeStatistiques.comptabiliserActivitesDansLesDeclarationsValidesCompletesOuIncompletes(5);
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("5", stats.get("nombre_total_activitées_dans_les_déclarations_valides_complètes_ou_incompletes").toString());
//    }
//
//    @Test
//    void testComptabiliserDeclarationsIncompletesOuInvalides() throws Exception {
//        GestionaireDeStatistiques.comptabiliserDeclarationsIncompletesOuInvalides();
//        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
//        assertEquals("1", stats.get("nombre_total_de_declarations_incomplètes_ou_invalides").toString());
//    }
//
////    @Test
////    void testAjustementDesStatistiquesDeclarationValide() throws Exception {
////        // Mock a VerificateurDeFormulaire with valid data
////        VerificateurDeFormulaire verificateur = mock(VerificateurDeFormulaire.class);
////        FormulaireEntrant formulaireEntrant = mock(FormulaireEntrant.class);
////        FormulaireSortant formulaireSortant = mock(FormulaireSortant.class);
////
////        when(verificateur.formulaireEntrant).thenReturn(formulaireEntrant);
////        when(verificateur.formulaireSortant).thenReturn(formulaireSortant);
////        when(formulaireEntrant.getSexe()).thenReturn(1);
////        when(formulaireSortant.erreurs).thenReturn(new ArrayList<>());
////
////        // Call the method
////        GestionaireDeStatistiques.ajustementDesStatistiquesDeclarationValide(verificateur);
////
////        // Verify the statistics were incremented correctly
////        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
////        assertEquals("1", stats.get("nombre_total_de_declarations_traitées").toString());
////        assertEquals("1", stats.get("nombre_total_de_declarations_hommes").toString());
////    }
//
////    @Test
////    void testAjustementDesStatistiquesDeclarationInvalide() throws Exception {
////        // Mock a VerificateurDeFormulaire with invalid data
////        VerificateurDeFormulaire verificateur = mock(VerificateurDeFormulaire.class);
////        FormulaireEntrant formulaireEntrant = mock(FormulaireEntrant.class);
////        FormulaireSortant formulaireSortant = mock(FormulaireSortant.class);
////
////        when(verificateur.formulaireEntrant).thenReturn(formulaireEntrant);
////        when(verificateur.formulaireSortant).thenReturn(formulaireSortant);
////        when(formulaireEntrant.getSexe()).thenReturn(2);
////        when(formulaireSortant.erreurs).thenReturn(new ArrayList<>());
////
////        // Call the method
////        GestionaireDeStatistiques.ajustementDesStatistiquesDeclarationInvalide(verificateur);
////
////        // Verify the statistics were incremented correctly
////        JSONObject stats = GestionaireDeStatistiques.lectureDuFichierStatistiques();
////        assertEquals("1", stats.get("nombre_total_de_declarations_traitées").toString());
////        assertEquals("1", stats.get("nombre_total_de_declarations_femmes").toString());
////        assertEquals("1", stats.get("nombre_total_de_declarations_incomplètes_ou_invalides").toString());
////    }
//
//
//
//
//}