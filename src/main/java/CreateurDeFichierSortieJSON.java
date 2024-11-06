import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.io.StringWriter;

/**
 * La classe CreateurDeFichierSortieJSON se charge de créer les fichiers de sortie ainsi que de leurs mise en
 * page et finalement de leur sauvegarde sur le disque.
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
     * La méthode afficherResultats affiche à la console les informations qui se retrouvent sur le fichier
     * de sortie à la fin de l'analyse du dossier.
     *
     * @param objetAModifier est le JSONObject contenant toutes les informations destinées au fichier
     *                       de sortie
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
     * La méthode miseEnPageFichierSortie s'assure que le fichier JSON créer en fichier de sortie est lisible
     * pour l'oeil humain.
     *
     * @param objetAModifier est le JSONObject contenant toutes les informations destinées au fichier de sortie
     * @return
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
     * La méthode sauvegarderFicherResultat prend les informations contenues dans un JSONObject objetAModifier
     * et les écrit dans un fichier .json fichierDeSortie qui est sauvegarder sur le disque.
     *
     * @param objetAModifier est le JSONObject contenant toutes les informations destinées au fichier de sortie
     * @param fichierDeSortie est le chemin du fichier .json ou seront écrite les informations.
     * @throws IOException si il est impossible d'écrire dans l'emplacement donné.
     */
    public static void sauvegarderFicherResultat(JSONObject objetAModifier, String fichierDeSortie) throws IOException {
        String contenuJSON = miseEnPageFichierSortie(objetAModifier);
        FileWriter file = new FileWriter(fichierDeSortie);
        file.write(contenuJSON);
        file.flush();
        file.close();
    }

    /**
     * La méthode initialisationDuFichierSortie crée un fichier .json contenant les clés qui serront utilisées
     * plus tard pour remplir les informations du résultat de l'analyse du dossier.
     *
     * @return un JSONObject qui contiendra les information destiné a être remplies lors de l'analyze du dossier.
     */
    public static JSONObject initialisationDuFichierSortie() {
        JSONObject objetPourSortie = new JSONObject();
        objetPourSortie.put("complet", false);

        JSONArray erreurs = new JSONArray();
        objetPourSortie.put("erreurs", erreurs);

        return objetPourSortie;
    }
}
