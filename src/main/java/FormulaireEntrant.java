import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import java.io.IOException;

/**
 * La classe Avtivité est une classe concu pour maintenir les activités de formation continue se trouvant
 * dans le formulaire analysé sous forme dòbjet facilement accessible.
 */
class Activite{
    protected String description;
    protected String categorie;
    protected int heures;
    protected String date;

    public Activite(String description, String categorie, int heures, String date) {
        this.description = description;
        this.categorie = categorie;
        this.heures = heures;
        this.date = date;
    }

    public Activite() {}

    public String getDate(){
        return date;
    }
    public String getDescription(){
        return description;
    }
    public int getHeures(){
        return heures;
    }
    public String getCategorie(){
        return categorie;
    }
}

/**
 * La classe FormulaireEntrant est une classe servant a maintenir les informations retrouvé dans le formulaire en
 * cours d'analyse sous forme d'objet facilement accessible.
 */
public class FormulaireEntrant{
    private String numeroDePermis;
    private String cycle;
    private int heuresTransferees;
    private int nombreDactivites;
    private Activite[] activites;
    private String ordre;

//    retoune les variables du fichier json
    public String getCycle(){
        return cycle;
    }
    public String getNumeroDePermis(){
        return numeroDePermis;
    }
    public int getNombreDactivites() { return nombreDactivites; }
    public int getheuresTransferees(){
        return heuresTransferees;
    }
    public Activite getActivite(int index){
        return activites[index];
    }
    public Activite[] getAllActivite(){
        return activites;
    }

//Constructeur de la classe, qui lit et parse le fichier JSON donné en entrée.
    /**
     * @param cheminDuFichierEntree le chemin pour accéder au formulaire à analyser.
     * @throws IOException si le fichier n'est pas accessible.
     * @throws ParseException si le fichier ne respecte pas le format JSON correctement.
     */
    public void formulaireEntrantInit(String cheminDuFichierEntree) throws IOException, ParseException {
        JSONObject formulaireEntrant = LecteurDeFichierEntreeJSON.initialisationDuFichierEntree(cheminDuFichierEntree);
        this.numeroDePermis = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "numero_de_permis");
        this.cycle = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "cycle");
        this.heuresTransferees = Integer.parseInt(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "heures_transferees_du_cycle_precedent"));
        this.nombreDactivites = LecteurDeFichierEntreeJSON.getNombreActivite(formulaireEntrant);
        this.activites = new Activite[nombreDactivites];
        this.ordre = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "ordre");

//En utilisant la classe du parseur. On fait l'initialisation des attributs de chaque activité en lisant à partir du fichier JSON.
        for(int i = 0; i < nombreDactivites; i++){
            activites[i] = new Activite();
            activites[i].description = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, i, "description");
            activites[i].categorie = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, i, "categorie");
            activites[i].heures = Integer.parseInt(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, i, "heures"));
            activites[i].date = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, i, "date");

        }
    }

    public String getOrdre() {
        return ordre;
    }



}
