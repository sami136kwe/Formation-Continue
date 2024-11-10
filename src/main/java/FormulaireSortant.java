import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import java.io.IOException;
import java.util.ArrayList;

/**
 * La classe FormulaireSortant est une classe destiné a contenir les données qui seront imprimées sur le
 * fichier .json. Il contient donc les résultats de l'analyze du dossier de formation continue.
 */
public class FormulaireSortant{

    protected boolean formulaireEstComplet;
    protected ArrayList<String> erreurs = new ArrayList<String>();
    public JSONObject sortieDesResultats;

    /**
     * @param estComplet setter pour le boolean estComplet
     */
    public void setEstComplet(boolean estComplet) {
        formulaireEstComplet = estComplet;
    }

    /**
     * La méthode ajouterErreur nous permet d'ajouter un message d'erreur dans la liste des erreurs se trouvant
     * dans le formulaire sortant qui seront envoyer vers le fichier de sortie.
     *
     * @param erreur le message d'erreur qui sera ajouter a la liste d'erreurs.
     */
    public void ajouterErreur(String erreur){
        erreurs.add(erreur);
    }

    /**
     * La méthode ecrireLesResultatAuFichier transmet les résultats receuillit à la classe CreateurDeFichierSortieJSON
     * et lui demande de sauvegarder le fichier et d'imprimer les résultats.
     *
     * @param fichierDeSortie le chemin du fichier .json qui sera créé pour les informations de sortie.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    public void ecrireLesResultatAuFichier(String fichierDeSortie) throws IOException {
        if ( erreurs.isEmpty() ) { sortieDesResultats.put( "complet", true ); }
        else { sortieDesResultats.put( "complet", false ); }
        JSONArray listeDesErreures = (JSONArray)sortieDesResultats.get("erreurs");
        listeDesErreures.addAll(erreurs);

        CreateurDeFichierSortieJSON.sauvegarderFicherResultat( sortieDesResultats,fichierDeSortie );
        CreateurDeFichierSortieJSON.afficherResultats( sortieDesResultats );
    }

    /**
     * La méthode formulaireSortantInit demande au créateur de fichier de créer un fichier qui sera utilisé pour
     * inscrire les résultats de l'analyze du dossier de formation continue.
     */
    public void formulaireSortantInit()  {
        sortieDesResultats = CreateurDeFichierSortieJSON.initialisationDuFichierSortie();
    }
}
