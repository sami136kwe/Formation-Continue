import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import java.io.IOException;
import java.util.ArrayList;

/**
 * La classe Activite est une classe créé pour contenir les informations contenues dans une activité se trouvant
 * au formulaire analysé.
 */
class Activite{
    protected String description;
    protected String categorie;
    protected int heures;
    protected String date;

    /**
     * Constructeur paramétrique de la classe Activité prenant toutes les données se retrouvant dans une activité.
     *
     * @param description est un String contenant une description de l'activité.
     * @param categorie est un String contenant la catégorie à laquelle appartient l'activité et servira a valider
     *                  les activités.
     * @param heures est un int qui contient la durée en heure de l'activité en question.
     * @param date est un string contenant la date à laquelle l'activité a été réalisée.
     */
    public Activite(String description, String categorie, int heures, String date) {
        this.description = description;
        this.categorie = categorie;
        this.heures = heures;
        this.date = date;
    }

    /**
     * Constructeur vide pour la classe qui doit être créé, étant donné la création du constructeur paramétrique
     * ci haut.
     */
    public Activite() {}

    /**
     * @return getter pour la variable date.
     */
    public String getDate(){
        return date;
    }

    /**
     * @return getter pour la variable description.
     */
    public String getDescription(){
        return description;
    }

    /**
     * @return getter pour la variable heures.
     */
    public int getHeures(){
        return heures;
    }

    /**
     * @return getter pour la variable categorie.
     */
    public String getCategorie(){
        return categorie;
    }
}

/**
 * La classe FormulaireEntrant est une classe Objet destiné a contenir toutes les informations qui se retrouve sur
 * le formulaire de formation continue qui sera analyzé.
 */
public class FormulaireEntrant{
    protected String numeroDePermis;
    String cycle;
    private int heuresTransferees;
    private int nombreDactivites;
    ArrayList<Activite> activites;
    private String ordreProfessionnel;

    /**
     * @return getter pour la variable cycle.
     */
    public String getCycle(){
        return cycle;
    }

    /**
     * @return getter pour la variable numerosDePermis.
     */
    public String getNumeroDePermis(){
        return numeroDePermis;
    }

    /**
     * @return getter pour la variable nombreDactivites
     */
    public int getNombreDactivites() { return nombreDactivites; }

    /**
     * @return getter pour la variable heuresTransferees.
     */
    public int getheuresTransferees(){
        return heuresTransferees;
    }

    /**
     * La méthode getActivite retourne lèactivité se trouvant a l'index sélectionné dans la liste d'activités
     * inscrite au formulaire de formation continue.
     *
     * @param index le rang dans la liste de l'activité qui sera retourné.
     * @return l'activité se trouvant au rang de l'index sélectionné.
     */
    public Activite getActivite(int index){
        return activites.get(index);
    }

    /**
     * @return getter qui retourne une liste de toutes les activités
     */
    public ArrayList<Activite> getAllActivite(){
        return activites;
    }

    /**
     * @return getter pour la variable ordreProfessionnel.
     */
    public String getOrdreProfessionnel() {
        return ordreProfessionnel;
    }

    /**
     * La méthode formulaireEntrantInit a pour but d'assigné les valeurs aux variables qui compose la classe en les
     * lisant dans le formulaire .json fourni au programme.
     *
     * @param entree un string contenant le chemin du fichier .json du formulaire qui a été fourni au programme.
     * @throws IOException si le fichier .json n'existe pas ou est innaccessible.
     * @throws ParseException si le fichier .json ne respecte pas le bon format.
     */
    public void formulaireEntrantInit(String entree) throws IOException, ParseException {
        JSONObject formulaireEntrant = LecteurDeFichierEntreeJSON.initialisationDuFichierEntree(entree);
        this.numeroDePermis = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "numero_de_permis");
        this.cycle = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "cycle");
        this.heuresTransferees = Integer.parseInt(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "heures_transferees_du_cycle_precedent"));
        this.nombreDactivites = LecteurDeFichierEntreeJSON.getNombreActivite(formulaireEntrant);
        this.activites = new ArrayList<Activite>(nombreDactivites);
        this.ordreProfessionnel = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "ordre");
        initializeActivites(formulaireEntrant);
    }

    /**
     * La classe initializeActivites va ajouter un objet Activite au formulaire entrant pour chaque activité
     * retrouvé sur le formulaire analysé.
     *
     * @param formulaireEntrant est le JSONObject dans lequel se trouve les données provenant du formulaire de
     *                          formation continue.
     * @throws IOException si le fichier .json n'existe pas ou est innaccessible.
     * @throws ParseException si le fichier .json ne respecte pas le bon format.
     */
    protected void initializeActivites(JSONObject formulaireEntrant) throws IOException, ParseException {
        for(int i = 0; i < nombreDactivites; i++){
            activites.add(new Activite());
            activites.get(i).description = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, i, "description");
            activites.get(i).categorie = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, i, "categorie");
            activites.get(i).heures = Integer.parseInt(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, i, "heures"));
            activites.get(i).date = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, i, "date");

        }
    }
}
