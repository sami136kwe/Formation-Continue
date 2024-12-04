import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.*;
import java.util.Arrays;
import java.util.List;

class Statistique{
    public String nom;
    public String valeur;
}

public class GestionaireDeStatistiques {

    public static List<String> listeNom = Arrays.asList("nombre_total_de_declarations_traitées",
            "nombre_total_de_declarations_complètes",
            "nombre_total_de_declarations_incomplètes_ou_invalides",
            "nombre_total_de_declarations_hommes", "nombre_total_de_declarations_femmes",
            "nombre_total_de_declarations_sexe_inconnu",
            "nombre_total_activitées_dans_les_déclarations_valides_et_complètes",
            "nombre_activitées_par_catégorie_dans_les_déclarations_valides_incomplètes",
            "nombre_total_de_déclarations_valides_et_complètes_par_ordre_professionnel",
            "nombre_total_de_déclarations_valide_complètes_ou_incomplètes_par_ordre_professionnel",
            "nombre_de_déclarations_soumises_avec_un_numéro_de_permis_invalide");

    public static JSONObject lectureDuFichierStatistiques() throws IOException, ParseException {
        try {
            Object obj = new JSONParser().parse(new FileReader("src/main/Ressources/statistiques.json"));
            JSONObject fichierStatistiques = (JSONObject) obj;
            return fichierStatistiques;
        }
        catch(FileNotFoundException e){
            return creationDuFichierStatistiqueVierge();
        }
    }

    public static JSONObject incrementerUneStatistique(String statistiqueAModifier) throws IOException, ParseException {
        JSONObject obj = lectureDuFichierStatistiques();
        int conteur = Integer.parseInt(obj.get(statistiqueAModifier).toString()) + 1;
        obj.put(statistiqueAModifier, conteur);
        sauvegarderFicherStatistiques(obj, "src/main/Ressources/statistiques.json");

        return obj;
    }


    public static JSONObject creationDuFichierStatistiqueVierge() throws IOException {
        JSONObject fichierStatistiques = new JSONObject();

        fichierStatistiques.clear();
        for(int i = 0; i < listeNom.size(); i++){
            String cle = listeNom.get(i);
            fichierStatistiques.put(listeNom.get(i), "0");
        }
        sauvegarderFicherStatistiques(fichierStatistiques, "src/main/Ressources/statistiques.json");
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

    public static void sauvegarderFicherStatistiques(JSONObject fichierStatistiques, String dossierDeSauvegarde) throws IOException {
        String contenuJSON = miseEnPageStatistiques(fichierStatistiques);
        FileWriter file = new FileWriter(dossierDeSauvegarde);
        file.write(contenuJSON);
        file.flush();
        file.close();
    }
}
