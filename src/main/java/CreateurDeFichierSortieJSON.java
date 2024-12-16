import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.io.StringWriter;
/**
 * Cette classe est responsable de la création, modification et gestion des fichiers JSON pour les résultats.
 */
public class CreateurDeFichierSortieJSON {
    /**
     * Ajoute un message d'erreur à un objet JSON.
     *
     * @param objetAModifier l'objet JSON à modifier
     * @param erreur le message d'erreur à ajouter
     */
    public static void insererErreur(JSONObject objetAModifier, String erreur){
        JSONArray erreurs = (JSONArray)objetAModifier.get("erreurs");
        erreurs.add(erreur);
    }
    /**
     * Met à jour le statut de complétion dans un objet JSON.
     *
     * @param objetAModifier l'objet JSON à modifier
     * @param estComplet indique si le dossier est complet
     */
    public void dossierEstComplet(JSONObject objetAModifier, boolean estComplet){
        objetAModifier.put("complet", estComplet);
    }
    /**
     * Affiche les résultats (statut et erreurs) dans la console.
     *
     * @param objetAModifier l'objet JSON contenant les résultats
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
     * Génère une représentation formatée d'un objet JSON pour l'écriture dans un fichier.
     *
     * @param objetAModifier l'objet JSON à formater
     * @return une chaîne formatée contenant les données JSON
     */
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
    /**
     * Sauvegarde un objet JSON dans un fichier spécifié.
     *
     * @param objetAModifier l'objet JSON à sauvegarder
     * @param fichierDeSortie le chemin du fichier où sauvegarder les données
     * @throws IOException en cas de problème d'écriture dans le fichier
     */
    public static void sauvegarderFicherResultat(JSONObject objetAModifier, String fichierDeSortie) throws IOException {
        String contenuJSON = miseEnPageFichierSortie(objetAModifier);
        FileWriter file = new FileWriter(fichierDeSortie);
        file.write(contenuJSON);
        file.flush();
        file.close();
    }
    /**
     * Initialise un nouvel objet JSON avec des champs par défaut.
     *
     * @return un objet JSON initialisé avec des champs vides
     */
    public static JSONObject initialisationDuFichierSortie() {
        JSONObject objetPourSortie = new JSONObject();
        objetPourSortie.put("complet", false);

        JSONArray erreurs = new JSONArray();
        objetPourSortie.put("erreurs", erreurs);

        return objetPourSortie;
    }
}