import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.io.StringWriter;

public class CreateurDeFichierSortieJSON {

    /**
     * La méthode afficherResultats affiche à la console les informations qui se retrouvent sur le fichier
     * de sortie à la fin de l'analyse du dossier.
     *
     * @param objetAModifier est le JSONObject contenant toutes les informations destinées au fichier
     *                       de sortie
     */

    public void insererErreur(JSONObject objetAModifier, String erreur){
        JSONArray erreurs = (JSONArray)objetAModifier.get("erreurs");
        erreurs.add(erreur);
    }
    public void dossierEstComplet(JSONObject objetAModifier, boolean estComplet){
        objetAModifier.put("complet", estComplet);
    }

    public static void afficherResultats(JSONObject objetAModifier){
        boolean complet = (boolean)objetAModifier.get("complet");
        System.out.println("complet : "+ complet);

        System.out.print("erreurs : \n");
        JSONArray erreurs = (JSONArray)objetAModifier.get("erreurs");

        if (erreurs.isEmpty()){
            System.out.println();
        }
        else {
            for (Object erreur : erreurs) {
                System.out.println(erreur);
            }
        }
    }

    protected static String miseEnPageFichierSortie(JSONObject objetAModifier) {
        StringWriter stringWriter = new StringWriter();
        stringWriter.append("{\n");
        stringWriter.append("  \"complet\": ").append(objetAModifier.get("complet").toString()).append(",\n");
        JSONArray erreurs = (JSONArray) objetAModifier.get("erreurs");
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

    public static void sauvegarderFicherResultat(JSONObject objetAModifier, String fichierDeSortie) throws IOException {
        String contenuJSON = miseEnPageFichierSortie(objetAModifier);
        FileWriter file = new FileWriter(fichierDeSortie);
        file.write(contenuJSON);
        file.flush();
        file.close();
    }

    public static JSONObject initialisationDuFichierSortie() {
        JSONObject objetPourSortie = new JSONObject();
        objetPourSortie.put("complet", false);

        JSONArray erreurs = new JSONArray();
        objetPourSortie.put("erreurs", erreurs);

        return objetPourSortie;
    }
}