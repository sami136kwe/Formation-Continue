import org.json.simple.JSONArray;
import org.json.simple.parser.ParseException;
import java.io.IOException;
import java.util.ArrayList;

public class FormulaireSortant extends Formulaire {

    boolean formulaireEstComplet;
    ArrayList<String> erreurs = new ArrayList<String>();
    public void setEstComplet(boolean estComplet) {
        formulaireEstComplet = estComplet;
    }
    public void ajouterErreur(String erreur){
        erreurs.add(erreur);
    }
    public void ecrireLesResultatAuFichier() throws IOException, ParseException {
        if (erreurs.isEmpty()) {
            parseur.jsonOutput.put("complet", true);
        } else {
            parseur.jsonOutput.put("complet", false);
        }
        JSONArray listeDesErreures = (JSONArray)parseur.jsonOutput.get("erreurs");
        listeDesErreures.addAll(erreurs);

        parseur.sauvegarderFicherResultat();
        parseur.afficherResultats();
    }
    public void formulaireSortantInit(String entree, String sortie) throws IOException, ParseException {
        FormulaireInit(entree, sortie);

    }
}
