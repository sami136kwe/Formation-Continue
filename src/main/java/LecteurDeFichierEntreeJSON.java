import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * La classe est utilisé pour retrouver des informations contenu dans un fichier .json et les retourné pour
 * qu'elle puissent être utilisées plus facilement.
 */
public class LecteurDeFichierEntreeJSON {

    /**
     * La méthode getAttributEntree retourne la valeur présente dans le fichier .json a l'endroit identifié
     * par la cleDemande.
     *
     * @param objetALire est le JSONObject contenant les information du formulaire de formation continue.
     * @param cleDemande est la valeur qu'on désire trouver dans le formulaire.
     * @return le contenu de la section identifié par la cleDemande.
     */
    public static String getAttributEntree(JSONObject objetALire, String cleDemande) {
        return objetALire.get(cleDemande).toString();
    }

    /**
     * La méthode getAttributEntree surchagée ici retourne spécifiquement une valeur d'un parametre d'une activité
     * se trouvant au rank de l'index entré parmis la liste d'activité se trouvant dans le JSONObject contenant
     * les informations du formulaire de formation continue.
     *
     * @param objetALire est le JSONObject contenant les information du formulaire de formation continue.
     * @param index le rank de l'activité désiré dans la liste d'activités.
     * @param cle Le nom de la valeur recherché pour l'activité en question.
     * @return le contenu de la section identifié par la cleDemande.
     */
    public static String getAttributEntree(JSONObject objetALire, int index, String cle) {
        JSONArray activites = (JSONArray) objetALire.get("activites");
        JSONObject valeur = (JSONObject) activites.get(index);
        return valeur.get(cle).toString();
    }

    /**
     * La méthode getNombreActivite est utiliser pour obtenir le nombre d'activités totales qui sont inscrite dans un
     * formulaire de formation continue.
     *
     * @param objetALire le JSONObject contenant les information du formulaire de formation continue.
     * @return le nombre totales d'activitéees dans la liste d'activité du formulaire de formation continue.
     */
    public static  int getNombreActivite(JSONObject objetALire){
        JSONArray activites = (JSONArray) objetALire.get("activites");
        return activites.size();
    }


    /**
     * La méthode initialisationDuFichierEntree prépare un JSONObject contenant les information contenue dans le
     * fichier .json du formulaire de formation continue.
     *
     * @param fichierALire un string contenant le chemin du fichier .json du formulaire qui a été fourni au programme.
     * @return un JSONObject contenant toutes les information du formulaire de formation continue.
     * @throws IOException si le fichier .json n'existe pas ou est innaccessible.
     * @throws ParseException si le fichier .json ne respecte pas le bon format.
     */
    protected static JSONObject initialisationDuFichierEntree(String fichierALire) throws IOException, ParseException{
        JSONObject objetEntree = null;
        try {
            Object obj = new JSONParser().parse(new FileReader(fichierALire));
            objetEntree = (JSONObject) obj;
        }
        catch(FileNotFoundException e) {
            ExitManager exitManager = new ExitManager();
            System.out.println("Le fichier n'a pas été trouvé a l'emplacement donné. Veuillez vérifier le chemin");
            exitManager.terminate(0);
        }
        catch(ParseException e) {
            System.out.println("Le fichier fourni ne contient pas des information dans le bon format. " +
                    "Veuillez vérifier que le fichier est bien un fichier .json");
            throw e;
        }
        catch(IOException e) {
            System.out.println("Le chemin de fichier donné n'existe pas ou est innaccessible. " +
                    "Veuillez entrer un fichier valide");
            throw e;
        }
        return objetEntree;
    }


}
