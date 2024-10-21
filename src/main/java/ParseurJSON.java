import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;


import java.io.*;

public class ParseurJSON {

    private String filename;
    private String outPut;
    private JSONObject jsonObj;
    public JSONObject jsonOutput;

   //Constructeur par defaut.
    public ParseurJSON(){

    }
    // Initialiser les fichiers d'entrée et de sortie
    public void initializeJSON(String entree, String sortie) throws IOException, ParseException{
        initialisationFichierEntree(entree);
        initialisationFichierSortie(sortie);
    }
    private void initialisationFichierEntree(String entree) throws IOException, ParseException{
        try {
            this.filename = entree;
            this.jsonObj = null;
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
    private void initialisationFichierSortie(String sortie) {
        this.outPut = sortie;
        jsonOutput = new JSONObject();
        jsonOutput.put("complet", false);

        JSONArray erreurs = new JSONArray();
        jsonOutput.put("erreurs", erreurs);
    }

    public JSONObject getFichierEntree(){
        return jsonObj;
    }

    public String getAttributEntree(String cleDemande) {
        return jsonObj.get(cleDemande).toString();
    }
    //Récupérer un attribut spécifique à partir d'une liste d'activités
    public String getAttributEntree(String listeJSON, int index, String cle) {
        JSONArray activites = (JSONArray) jsonObj.get("activites");
        JSONObject valeur = (JSONObject) activites.get(index);
        return valeur.get(cle).toString();
    }
    // Retourner le nombre d'activités
    public int getNombreActivite(){
        JSONArray activites = (JSONArray) jsonObj.get("activites");
        return activites.size();
    }


    private String creeOutJSON() {
        StringWriter stringWriter = new StringWriter();
        stringWriter.append("{\n");
        stringWriter.append("  \"complet\": ").append(jsonOutput.get("complet").toString()).append(",\n");
        JSONArray erreurs = (JSONArray) jsonOutput.get("erreurs");
        stringWriter.append("  \"erreurs\": [\n");
        for (int i = 0; i < erreurs.size(); i++) {
            stringWriter.append("    \"").append(erreurs.get(i).toString()).append("\"");
            if (i < erreurs.size() - 1) {
                stringWriter.append(",\n");
            } else {
                stringWriter.append("\n");
            }
        }
        stringWriter.append("  ]\n");
        stringWriter.append("}\n");
        return stringWriter.toString();
    }

    public void sauvegarderFicherResultat() throws IOException {
        String contenuJSON = creeOutJSON();
        FileWriter file = new FileWriter(outPut);
        file.write(contenuJSON);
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

        System.out.print("erreurs : \n");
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


