import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class LecteurDeFichierEntreeJSON {

    public static String getAttributEntree(JSONObject objetALire, String cleDemande) {
        return objetALire.get(cleDemande).toString();
    }

    //Récupérer un attribut spécifique à partir d'une liste d'activités
    public static String getAttributEntree(JSONObject objetALire, int index, String cle) {
        JSONArray activites = (JSONArray) objetALire.get("activites");
        JSONObject valeur = (JSONObject) activites.get(index);
        return valeur.get(cle).toString();
    }
    public static  int getNombreActivite(JSONObject objetALire){
        JSONArray activites = (JSONArray) objetALire.get("activites");
        return activites.size();
    }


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
