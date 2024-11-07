import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ParseurJSON {

    private final String filename;
    private final String outputFile;
    private JSONObject jsonObj;
    public JSONObject jsonOutput;

    public ParseurJSON(String filename, String outputFile)  {
        this.filename = filename;
        this.outputFile = outputFile;
        this.jsonObj = null;
        this.jsonOutput = null;
    }

    public void initializeJSON() throws IOException, ParseException{
        initialisationFichierEntree();
        initialisationFichierSortie();
    }

    private void initialisationFichierEntree() throws IOException, ParseException{

        try {
            Object obj = new JSONParser().parse(new FileReader(filename));
            jsonObj = (JSONObject) obj;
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
    }

    public JSONObject getFichierEntree(){
        return jsonObj;
    }

    public String getAttributEntree(String cleDemande) {

        return jsonObj.get(cleDemande).toString();
    }

    private void initialisationFichierSortie() {
        jsonOutput = new JSONObject();
        jsonOutput.put("complet", false);

        JSONArray erreurs = new JSONArray();
        jsonOutput.put("erreurs", erreurs);

    }

    public void sauvegarderFicherResultat() throws IOException {
        FileWriter file = new FileWriter(outputFile);
        file.write(jsonOutput.toJSONString());

        file.flush();
        file.close();
    }

    public void insererErreur(String erreur){
        JSONArray erreurs = (JSONArray)jsonOutput.get("erreurs");
        erreurs.add(erreur);
    }

    public void dossierEstComplet(boolean estComplet){
        jsonOutput.put("complet", estComplet);
    }

    public void afficherResultats(){
        boolean complet = (boolean)jsonOutput.get("complet");
        System.out.println("complet : "+ complet);

        System.out.print("erreurs : ");
        JSONArray erreurs = (JSONArray)jsonOutput.get("erreurs");

        if (erreurs.isEmpty()){
            System.out.println();
        }
        else {
            for (Object erreur : erreurs) {
                System.out.println(erreur);
            }
        }
    }
}


