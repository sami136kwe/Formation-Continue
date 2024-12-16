import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/**
 * Cette classe gère la collecte, l'affichage et la mise à jour des statistiques.
 */
public class GestionaireDeStatistiques {
    private static final String jsonPath= "src/main/Ressources/statistiques.json";
    private static String FILE_PATH = resolvePath(jsonPath);


    public static void setFilePath(String newFilePath) {
        FILE_PATH = newFilePath;
    }


    public static List<String> listeNom = Arrays.asList("nombre_total_de_declarations_traitées",
            "nombre_total_de_declarations_complètes",
            "nombre_total_de_declarations_incomplètes_ou_invalides",
            "nombre_total_de_declarations_hommes",
            "nombre_total_de_declarations_femmes",
            "nombre_total_de_declarations_sexe_inconnu",
            "nombre_total_activitées_dans_les_déclarations_valides_complètes_ou_incompletes",
            "nombre_de_cours_dans_les_déclarations_valides_et_complètes",
            "nombre_de_atelier_dans_les_déclarations_valides_et_complètes",
            "nombre_de_séminaire_dans_les_déclarations_valides_et_complètes",
            "nombre_de_colloque_dans_les_déclarations_valides_et_complètes",
            "nombre_de_conférence_dans_les_déclarations_valides_et_complètes",
            "nombre_de_lecture_dirigée_dans_les_déclarations_valides_et_complètes",
            "nombre_de_présentation_dans_les_déclarations_valides_et_complètes",
            "nombre_de_groupe_de_discussion_dans_les_déclarations_valides_et_complètes",
            "nombre_de_projet_de_recherche_dans_les_déclarations_valides_et_complètes",
            "nombre_de_rédaction_professionnelle_dans_les_déclarations_valides_et_complètes",
            "nombre_total_de_déclarations_valides_et_complètes_architectes",
            "nombre_total_de_déclarations_valides_et_complètes_psychologues",
            "nombre_total_de_déclarations_valides_et_complètes_géologues",
            "nombre_total_de_déclarations_valides_et_complètes_podiatres",
            "nombre_total_de_déclarations_valide_complètes_ou_incomplètes_architectes",
            "nombre_total_de_déclarations_valide_complètes_ou_incomplètes_psychologues",
            "nombre_total_de_déclarations_valide_complètes_ou_incomplètes_géologues",
            "nombre_total_de_déclarations_valide_complètes_ou_incomplètes_podiatres",
            "nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide");

//    public static JSONObject lectureDuFichierStatistiques() throws IOException, ParseException {
//        try {
//            Object obj = new JSONParser().parse(new FileReader("src/main/Ressources/statistiques.json"));
//            JSONObject fichierStatistiques = (JSONObject) obj;
//            return fichierStatistiques;
//        }catch (ClassCastException | ParseException e) {
//            throw new ParseException(ParseException.ERROR_UNEXPECTED_TOKEN, "Fichier JSON corrompu");
//        }catch(FileNotFoundException e){
//            return creationDuFichierStatistiqueVierge();
//        }
//    }


    public static String resolvePath(String relativePath) {
        File currentDir = new File(System.getProperty("user.dir")); // Recupère le rrépertoire de travail courant
        while (currentDir != null) {
            File potentialResource = new File(currentDir, relativePath); // Fait une recherche dans le répertoire courant
            if (potentialResource.exists()) {
                return potentialResource.getAbsolutePath();
            } currentDir = currentDir.getParentFile(); // Remonte d'un cran au répertoire parent
        }
        throw new RuntimeException("Unable to locate the resource: " + relativePath);
    }


    public static JSONObject lectureDuFichierStatistiques() throws IOException, ParseException {
        try (FileReader reader = new FileReader(FILE_PATH)) {
            Object obj = new JSONParser().parse(reader);
            return (JSONObject) obj;
        } catch (FileNotFoundException e) {
            return creationDuFichierStatistiqueVierge();
        } catch (ClassCastException | ParseException e) {
            throw new ParseException(ParseException.ERROR_UNEXPECTED_TOKEN, "Fichier JSON corrompu");
        }
    }

    public static JSONObject incrementerUneStatistique(String statistiqueAModifier, int valeurIncrementale){

        try{
            JSONObject obj = lectureDuFichierStatistiques();
            int conteur = Integer.parseInt(obj.get(statistiqueAModifier).toString()) + valeurIncrementale;
            obj.put(statistiqueAModifier, conteur);
            sauvegarderFicherStatistiques(obj, FILE_PATH);
            return obj;
        }
        catch(ParseException e) {
            System.out.println("Le fichier fourni ne contient pas des information dans le bon format. " +
                    "Veuillez vérifier que le fichier est bien un fichier .json");
        }
        catch(IOException e) {
            System.out.println("Le chemin de fichier donné n'existe pas ou est innaccessible. " +
                    "Veuillez entrer un fichier valide");
        }
        return null;
    }


    public static JSONObject creationDuFichierStatistiqueVierge() throws IOException {
        JSONObject fichierStatistiques = new JSONObject();

        //fichierStatistiques.clear();
        for(int i = 0; i < listeNom.size(); i++){
            fichierStatistiques.put(listeNom.get(i), "0");
        }
        sauvegarderFicherStatistiques(fichierStatistiques, FILE_PATH);
        return fichierStatistiques;
    }

    protected static String miseEnPageStatistiques(JSONObject fichierStatistiques){
        StringWriter stringWriter = new StringWriter();
        stringWriter.append("{\n");
        for (int i = 0; i < fichierStatistiques.keySet().size(); i++) {
            String cle = listeNom.get(i);
            stringWriter.append("    \"").append(cle).append("\": \"" ).append(
                    fichierStatistiques.get(cle).toString()).append("\"");
            if (i < fichierStatistiques.keySet().size() - 1) {
                stringWriter.append(",\n");
            } else {
                stringWriter.append("\n");
            }
        }
        stringWriter.append("}\n");
        return stringWriter.toString();
    }
    /**
     * Sauvegarde les statistiques dans un fichier JSON.
     *
     * @param fichierStatistiques l'objet JSON des statistiques à sauvegarder
     * @param dossierDeSauvegarde le chemin du fichier où sauvegarder
     * @throws IOException en cas de problème d'écriture dans le fichier
     */
    public static void sauvegarderFicherStatistiques(JSONObject fichierStatistiques, String dossierDeSauvegarde) throws IOException {
        String contenuJSON = miseEnPageStatistiques(fichierStatistiques);
        FileWriter file = new FileWriter(dossierDeSauvegarde);
        file.write(contenuJSON);
        file.flush();
        file.close();
    }


    public static void afficherLesStatistiquesALaConsole(){
        try {
            System.out.println( miseEnPageStatistiques(lectureDuFichierStatistiques()));
//            for (int i = 0; i < lectureDuFichierStatistiques().keySet().size(); i++) {
//                System.out.println(lectureDuFichierStatistiques().keySet().);
//            }
        }
        catch(ParseException e) {
            System.out.println("Le fichier fourni ne contient pas des information dans le bon format. " +
                    "Veuillez vérifier que le fichier est bien un fichier .json");
        }
        catch(IOException e) {
            System.out.println("Le chemin de fichier donné n'existe pas ou est innaccessible. " +
                    "Veuillez entrer un fichier valide");
        }
    }
//    public static void reinitialisationDesStatistiques(){
//        if(argument1 == "SR"){
//            creationDuFichierStatistiqueVierge();
//        }
//    }

    protected static void comptabiliserPermisInvalide(ArrayList<String> erreurs){
        boolean estInvalide = false;
        for( var v : erreurs){
            if (v.toString().contains("invalide") && v.toString().contains("permis"))  {
                estInvalide = true;
                break;
            }
        }
        if (estInvalide) {
            incrementerUneStatistique("nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide", 1);
        }
    }

    protected static void comptabiliserSexe(int sexe){
        switch (sexe) {
            case 0:
                incrementerUneStatistique("nombre_total_de_declarations_sexe_inconnu", 1);
                break;
            case 1:
                incrementerUneStatistique("nombre_total_de_declarations_hommes", 1);
                break;
            case 2:
                incrementerUneStatistique("nombre_total_de_declarations_femmes", 1);
                break;
            default:
                break;
        }
    }

    protected static void comptabiliserDeclarationsTotales(){
        incrementerUneStatistique("nombre_total_de_declarations_traitées", 1);
    }

    protected static void comptabiliserDeclarationsValidesEtCompletesParOrdre(String ordre){
        switch (ordre) {
            case "architectes":
                incrementerUneStatistique("nombre_total_de_déclarations_valides_et_complètes_architectes", 1);
                break;
            case "psychologues":
                incrementerUneStatistique("nombre_total_de_déclarations_valides_et_complètes_psychologues", 1);
                break;
            case "géologues":
                incrementerUneStatistique("nombre_total_de_déclarations_valides_et_complètes_géologues", 1);
                break;
            case "podiatres":
                incrementerUneStatistique("nombre_total_de_déclarations_valides_et_complètes_podiatres", 1);
                break;
            default:
                break;
        }
    }
    protected static void comptabiliserDeclarationsValideCompleteOuIncompletesParOrdre(String ordre){
        switch (ordre) {
            case "architectes":
                incrementerUneStatistique("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_architectes", 1);
                break;
            case "psychologues":
                incrementerUneStatistique("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_psychologues", 1);
                break;
            case "géologues":
                incrementerUneStatistique("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_géologues", 1);
                break;
            case "podiatres":
                incrementerUneStatistique("nombre_total_de_déclarations_valide_complètes_ou_incomplètes_podiatres", 1);
                break;
            default:
                break;
        }
    }

    protected static void comptabiliserDeclarationsTotalesParOrdre(VerificateurDeFormulaire verificateurEnCours){
        if(verificateurEnCours.formulaireSortant.formulaireEstComplet){
            comptabiliserDeclarationsValidesEtCompletesParOrdre(verificateurEnCours.formulaireEntrant.getOrdre());
            comptabiliserDeclarationsValideCompleteOuIncompletesParOrdre(verificateurEnCours.formulaireEntrant.getOrdre());
            incrementerUneStatistique("nombre_total_de_declarations_complètes", 1);

            comptabiliserActivitesDansLesDeclarationsValidesCompletesOuIncompletes(
                    verificateurEnCours.formulaireEntrant.getNombreDactivites());

            comptabiliserActivitesDansLesDeclarationsValidesEtCompletes(verificateurEnCours.formulaireEntrant.getAllActivite());
        }
        else{
            comptabiliserDeclarationsValideCompleteOuIncompletesParOrdre(verificateurEnCours.formulaireEntrant.getOrdre());
            comptabiliserDeclarationsIncompletesOuInvalides();

            comptabiliserActivitesDansLesDeclarationsValidesCompletesOuIncompletes(
                    verificateurEnCours.formulaireEntrant.getNombreDactivites());
        }
    }

    protected static void comptabiliserCoursDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites){
        for(var v : listeDesActivites){
            if(v.getCategorie().equalsIgnoreCase("cours")){
                incrementerUneStatistique("nombre_de_cours_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }
    protected static void comptabiliserAtelierDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites){
        for(var v : listeDesActivites) {
            if (v.getCategorie().equalsIgnoreCase("atelier")) {
                incrementerUneStatistique("nombre_de_atelier_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }
    protected static void comptabiliserSeminaireDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites){
        for(var v : listeDesActivites) {
            if (v.getCategorie().equalsIgnoreCase("séminaire")) {
                incrementerUneStatistique("nombre_de_séminaire_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }
    protected static void comptabiliserColloqueDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites){
        for(var v : listeDesActivites) {
            if (v.getCategorie().equalsIgnoreCase("colloque")) {
                incrementerUneStatistique("nombre_de_colloque_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }
    protected static void comptabiliserConferenceDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites){
        for(var v : listeDesActivites) {
            if (v.getCategorie().equalsIgnoreCase("conférence")) {
                incrementerUneStatistique("nombre_de_conférence_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }
    protected static void comptabiliserLectureDirigeeDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites) {
            for (var v : listeDesActivites) {
                if (v.getCategorie().equalsIgnoreCase("lecture_dirigée")) {
                incrementerUneStatistique("nombre_de_lecture_dirigée_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }
    protected static void comptabiliserPresentationDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites) {
        for (var v : listeDesActivites) {
            if (v.getCategorie().equalsIgnoreCase("présentation")) {
                incrementerUneStatistique("nombre_de_présentation_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }
    protected static void comptabiliserGroupeDeDiscussionDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites) {
        for (var v : listeDesActivites) {
            if (v.getCategorie().equalsIgnoreCase("groupe_de_discussion")) {
                incrementerUneStatistique("nombre_de_groupe_de_discussion_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }
    protected static void comptabiliserProjetDeRechercheDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites) {
        for (var v : listeDesActivites) {
            if (v.getCategorie().equalsIgnoreCase("projet_de_recherche")) {
                incrementerUneStatistique("nombre_de_projet_de_recherche_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }
    protected static void comptabiliserRedactionProfessionnelleDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites) {
        for (var v : listeDesActivites) {
            if (v.getCategorie().equalsIgnoreCase("rédaction_professionnelle")) {
                        incrementerUneStatistique("nombre_de_rédaction_professionnelle_dans_les_déclarations_valides_et_complètes", 1);
            }
        }
    }

    protected static void comptabiliserActivitesDansLesDeclarationsValidesEtCompletes(ArrayList<Activite> listeDesActivites){
        comptabiliserCoursDansLesDeclarationsValidesEtCompletes(listeDesActivites);
        comptabiliserAtelierDansLesDeclarationsValidesEtCompletes(listeDesActivites);
        comptabiliserSeminaireDansLesDeclarationsValidesEtCompletes(listeDesActivites);
        comptabiliserColloqueDansLesDeclarationsValidesEtCompletes(listeDesActivites);
        comptabiliserConferenceDansLesDeclarationsValidesEtCompletes(listeDesActivites);
        comptabiliserLectureDirigeeDansLesDeclarationsValidesEtCompletes(listeDesActivites);
        comptabiliserPresentationDansLesDeclarationsValidesEtCompletes(listeDesActivites);
        comptabiliserGroupeDeDiscussionDansLesDeclarationsValidesEtCompletes(listeDesActivites);
        comptabiliserProjetDeRechercheDansLesDeclarationsValidesEtCompletes(listeDesActivites);
        comptabiliserRedactionProfessionnelleDansLesDeclarationsValidesEtCompletes(listeDesActivites);
    }


    protected static void comptabiliserActivitesDansLesDeclarationsValidesCompletesOuIncompletes(int nombreActivites){
        incrementerUneStatistique("nombre_total_activitées_dans_les_déclarations_valides_complètes_ou_incompletes", nombreActivites);
    }

    protected static void comptabiliserDeclarationsIncompletesOuInvalides(){
        incrementerUneStatistique("nombre_total_de_declarations_incomplètes_ou_invalides", 1);
    }


    public static void ajustementDesStatistiquesDeclarationValide(VerificateurDeFormulaire verificateurEnCours){
        ArrayList<String> erreurs = verificateurEnCours.formulaireSortant.erreurs;

        comptabiliserDeclarationsTotales();
        comptabiliserPermisInvalide(erreurs);
        comptabiliserSexe(verificateurEnCours.formulaireEntrant.getSexe());
        comptabiliserDeclarationsTotalesParOrdre(verificateurEnCours);
    }
    public static void ajustementDesStatistiquesDeclarationInvalide(VerificateurDeFormulaire verificateurEnCours){
        ArrayList<String> erreurs = verificateurEnCours.formulaireSortant.erreurs;

        comptabiliserDeclarationsTotales();
        comptabiliserPermisInvalide(erreurs);
        comptabiliserSexe(verificateurEnCours.formulaireEntrant.getSexe());
        comptabiliserDeclarationsIncompletesOuInvalides();
    }
}
