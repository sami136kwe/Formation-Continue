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

    public void setHeures(int heures) {
        this.heures = heures;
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
    private String ordre;
    protected String nom;
    protected String prenom;
    protected int sexe;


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
        return activites.get(index);
    }
    public ArrayList<Activite> getAllActivite(){
        return activites;
    }
    public String getOrdre() {
        return ordre;
    }
    public String getNom(){return nom; }
    public String getPrenom(){ return prenom; }
    public int getSexe(){return sexe;}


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
        this.nombreDactivites = LecteurDeFichierEntreeJSON.getNombreActivite(formulaireEntrant);
        this.activites = new ArrayList<>(nombreDactivites);
        this.ordre = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "ordre").toLowerCase();
        this.nom = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "nom");
        this.prenom = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "prenom");
        this.sexe = Integer.parseInt(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "sexe"));
        this.heuresTransferees = ordre.equalsIgnoreCase("architectes") && formulaireEntrant.containsKey("heures_transferees_du_cycle_precedent")
                ? Integer.parseInt(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "heures_transferees_du_cycle_precedent"))
                : 0;

        if (!ordre.equalsIgnoreCase("architectes") && formulaireEntrant.containsKey("heures_transferees_du_cycle_precedent")) {
            throw new IllegalArgumentException("Le champ 'heures_transferees_du_cycle_precedent' n'est valide que pour les architectes.");
        }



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
