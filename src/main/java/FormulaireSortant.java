import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import java.io.IOException;
import java.util.ArrayList;

/**
 * La classe FormulaireSortant est une classe servant a maintenir les informations qui seront retourné dans le
 * fichier de sortie, comme les erreurs, heures incomplètes etc... Sous forme d'objet facilement accessible.
 */
public class FormulaireSortant{

    protected boolean formulaireEstComplet;
    protected ArrayList<String> erreurs = new ArrayList<String>();
    public JSONObject sortieDesResultats;

    public void setEstComplet(boolean estComplet) {
        formulaireEstComplet = estComplet;
    }

    public void ajouterErreur(String erreur){
        erreurs.add(erreur);
    }

    /**
     * @param fichierDeSortie Le chemin ou se trouvera le fichier de sortie désiré
     * @throws IOException si le chemin donné est innaccessible.
     */
    public void ecrireLesResultatAuFichier(String fichierDeSortie) throws IOException {
        if (erreurs.isEmpty()) {
            sortieDesResultats.put("complet", true);
        } else {
            sortieDesResultats.put("complet", false);
        }

        JSONArray listeDesErreures = (JSONArray)sortieDesResultats.get("erreurs");
        listeDesErreures.addAll(erreurs);

        CreateurDeFichierSortieJSON.sauvegarderFicherResultat(sortieDesResultats,fichierDeSortie);
        CreateurDeFichierSortieJSON.afficherResultats(sortieDesResultats);
    }

    /**
     *
     */
    public void formulaireSortantInit() {
        sortieDesResultats = CreateurDeFichierSortieJSON.initialisationDuFichierSortie();
    }
}
