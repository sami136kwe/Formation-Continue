import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import java.io.IOException;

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

    //geters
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

public class FormulaireEntrant{
    //getters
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
    public String getOrdre() {
        return ordre;
    }


    //Constructeur de la classe, qui lit et parse le fichier JSON donné en entrée.
    public void formulaireEntrantInit(String entree) throws IOException, ParseException {
        JSONObject formulaireEntrant = LecteurDeFichierEntreeJSON.initialisationDuFichierEntree(entree);
//En utilisant la classe du parseur. On fait l'initialisation des attributs initiaux en lisant les données du fichier JSON.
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


}

