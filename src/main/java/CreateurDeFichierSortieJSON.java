import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.io.StringWriter;

/**
 *  La classe CreateurDeFichierSortieJSON est destinée a mettre en page et sauvegarder les informations
 *  obtenu ainsi que les erreurs rencontré lors de l'analyse des dossiers de formation continue.
 */
public class CreateurDeFichierSortieJSON {

    public void insererErreur(JSONObject objetAModifier, String erreur){
        JSONArray erreurs = (JSONArray)objetAModifier.get("erreurs");
        erreurs.add(erreur);
    }
    public void dossierEstComplet(JSONObject objetAModifier, boolean estComplet){
        objetAModifier.put("complet", estComplet);
    }

    /**
     * Methode utilisée pour imprimer au terminal le contenu du fichier de sortie.
     * @param objetAModifier: l'objet JSON contenant les informations qui se retrouverons au fichier de sortie.
     */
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

    /**
     * @param objetAModifier: l'objet JSON contenant les informations qui se retrouverons au fichier de sortie.
     * @return: retourne une version apres mise en page des information contenue dans le fichier de sortie.
     */
    private static String miseEnPageFichierSortie(JSONObject objetAModifier) {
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

    /**
     * @param objetAModifier est l'objet JSON contenant les information destinées à la sortie.
     * @param fichierDeSortie le chemin du fichier ou les information de sortie seront sauvegardées.
     * @throws IOException si le fichier de sortie est innaccessible.
     */
    public static void sauvegarderFicherResultat(JSONObject objetAModifier, String fichierDeSortie) throws IOException {
        String contenuJSON = miseEnPageFichierSortie(objetAModifier);
        FileWriter file = new FileWriter(fichierDeSortie);
        file.write(contenuJSON);
        file.flush();
        file.close();
    }

    /**
     * @return lòbjet JSON qui sera modifier puis utiliser pour ecrire le fichier de sortie.
     */
    public static JSONObject initialisationDuFichierSortie() {
        JSONObject objetPourSortie = new JSONObject();
        objetPourSortie.put("complet", false);

        JSONArray erreurs = new JSONArray();
        objetPourSortie.put("erreurs", erreurs);

        return objetPourSortie;
    }
}
