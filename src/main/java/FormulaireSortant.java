import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import java.io.IOException;
import java.util.ArrayList;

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


    public void ecrireLesResultatAuFichier(String fichierDeSortie) throws IOException, ParseException {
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

    public void formulaireSortantInit() throws IOException, ParseException {
        sortieDesResultats = CreateurDeFichierSortieJSON.initialisationDuFichierSortie();
    }
}
