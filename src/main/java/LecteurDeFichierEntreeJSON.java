import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * La classe LecteurDeFichierEntreeJSON sert a prendre un fichier JSON et analyser son contenu afin d'aller
 * chercher l'information se trouvant dans les champs divers pour qu'elle puisse ensuite être utilisée par
 * d'autre classes.
 */
public class LecteurDeFichierEntreeJSON {

    /**
     * @param objetALire est l'objet JSON ou sont storer les données du fichier JSON utilisé en entrée
     * @param cleDemande est la catégorie qu'on désire lire dans le fichier JSON
     * @return l'information  contenu dans le champ sélectionné. Par example pour une cleDemande de ''cycle''
     * on se verais retourner l'information contenue dans le champ cycle de l'objet JSON.
     */
    public static String getAttributEntree(JSONObject objetALire, String cleDemande) {
        return objetALire.get(cleDemande).toString();
    }

    /**
     * @param objetALire est l'objet JSON ou sont storer les données du fichier JSON utilisé en entrée
     * @param index est la position de l'activité qu'on veut lire dans la liste d'activités
     * @param cle est le champs qu'on désire lire dans l'activité choisi
     * @return les informations contenues dans le champ choisi pour l'activité selectionnée
     */
    //Récupérer un attribut spécifique à partir d'une liste d'activités
    public static String getAttributEntree(JSONObject objetALire, int index, String cle) {
        JSONArray activites = (JSONArray) objetALire.get("activites");
        JSONObject valeur = (JSONObject) activites.get(index);
        return valeur.get(cle).toString();
    }

    /**
     * @param objetALire est l'objet JSON ou sont storer les données du fichier JSON utilisé en entrée
     * @return le nombre d'activités totales contenue dans la liste d'activité de l'objetALire
     */
    public static  int getNombreActivite(JSONObject objetALire){
        JSONArray activites = (JSONArray) objetALire.get("activites");
        return activites.size();
    }


    /**
     * @param fichierALire est le chemin au disque du fichier du formulaire qu'on désire analyser
     * @return un JSONObject qui contient toutes les informations qui ont été lue dans le fichierALire, facilement
     *         accessible sous forme d'objet.
     * @throws IOException si le fichier entré est innaccessible
     * @throws ParseException si les informations dans le fichier entré ne respectent pas le format JSON correctement
     */
    protected static JSONObject initialisationDuFichierEntree(String fichierALire) throws IOException, ParseException{
        JSONObject objetEntree = null;
        try {
            Object obj = new JSONParser().parse(new FileReader(fichierALire));
            objetEntree = (JSONObject) obj;
        }
        catch(FileNotFoundException e) {
            System.out.println("Input file not found. Please enter a valid JSON file.");
            System.exit(0);
        }
        catch(ParseException e) {
            System.out.println("Error parsing file. Please enter a valid JSON file.");
            throw e;
        }
        catch(IOException e) {
            System.out.println("Error reading file. Please enter a valid JSON file.");
            throw e;
        }
        return objetEntree;
    }


}
