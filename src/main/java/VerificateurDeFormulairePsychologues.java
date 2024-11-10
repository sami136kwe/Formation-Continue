import org.json.simple.parser.ParseException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 */
public class VerificateurDeFormulairePsychologues extends VerificateurDeFormulaire {

    private static final int HEURES_DE_COURS_REQUISE = 25;
    private static final int HEURES_MINIMUM_POUR_LE_CYCLE = 90;
    private static final int HEURES_DE_COCONFERENCE_MAXIMUM = 15;
    protected static final String    ERREUR_HEURES_DE_COURS_BASSE =  "Un minimum de 25 heures doivent être " +
            "déclarées pour la catégorie : cours";

    /**
     * La méthode initialisationDuVerificateur sert a initialiser certaines variable et attributs selons les valeurs
     * authorisé pour l'ordre des psychologues.
     *
     * @param entree un string contenant le chemin du fichier .json du formulaire qui a été fourni au programme.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     * @throws ParseException si le fichier .json ne respecte pas le bon format.
     */
    @Override
    public void initialisationDuVerificateur(String entree) throws IOException, ParseException {
        super.initialisationDuVerificateur(entree);
        ANNEE_MINUMUM_DU_CYCLE   = "2020";
        ANNEE_MAXIMUM_DU_CYCLE   = "2025";
        DATE_MINIMUM_ACCEPTE     = LocalDate.of(2020,01,01);
        DATE_MAXIMUM_ACCEPTE     = LocalDate.of(2025,01,01);
    }

    /**
     * La méthode validerLeCycle valide que le cycle inscrit au dossier évalué est bien un cycle valide pour
     * l'ordre des psychologues.
     *
     * @return vrai si le cycle est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    protected boolean validerLeCycle() throws IOException {
        String cycle = formulaireEntrant.getCycle();
        if (!cycleEstValide()) {
            formulaireSortant.ajouterErreur("Le cycle " + cycle + " n'est pas valide. Seul le cycle " +
                                            "2020-2025 est accepté.");
            formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
            System.exit(0);
        }
        return true;
    }

    /**
     * La méthode heureDeCoursInsuffisantes inscrit un message d'erreur concernant le nombre d'heure de cours requis
     * n'ayant pas été atteint.
     *
     */
    protected void heureDeCoursInsuffisantes(){
        formulaireSortant.ajouterErreur(ERREUR_HEURES_DE_COURS_BASSE);
    }

    /**
     * La méthode calculerHeuresCours vérifie les activités de cours inscrite au dossier et totalise la somme des
     * heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     * Si le minimum requis n'est pas atteint un message d'erreur est produit.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de cours pour le cycle.
     */
    @Override
    public int calculerHeuresCours(ArrayList<Activite> listeDesActivites){
        if(super.calculerHeuresCours(listeDesActivites) < HEURES_DE_COURS_REQUISE){
            heureDeCoursInsuffisantes();
        }
        return super.calculerHeuresCours(listeDesActivites);
    }

    /**
     * La méthode calculerHeuresConference vérifie les activités de conférence inscrite au dossier et totalise la somme
     * des heures de ses activités en respectant la règle d'un maximum de 10 heures par jour. Si plus de 10 heures
     * sont inscrite pour une journée, un message d'erreur est ajouté et seulement 10 heures sont comptabilisés.
     * De plus si la quantité dépasse le total permis pour un cycle seulement le maximum est comptabilisé.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     * @return une valeur entière représentant le total des heures de conférence pour le cycle.
     */
    @Override
    public int calculerHeuresConference(ArrayList<Activite> listeDesActivites){
        return Math.min(super.calculerHeuresConference(listeDesActivites), HEURES_DE_COCONFERENCE_MAXIMUM);
    }

    /**
     * La méthode CalculerHeuresAucuneLimites Calcule les heures des activités ne nécéssitant aucun minimum d'heure
     * durant le cycle et retourne le nombre total d'heure comptabilisé.
     *
     * @param listeDesActivites la liste des activités valides à vérifier
     * @return un entier représentant le nombre d'heure total complété dans ces catégories.
     */
    protected int CalculerHeuresAucuneLimites(ArrayList<Activite> listeDesActivites) {
        int heuresMinimumCumulees = calculerHeuresAtelier(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresSeminaire(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresColloque(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresLectureDirige(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresPresentation(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresGroupeDeDiscussion(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresProjetDeRecherche(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresRedactionProfessionnelle(listeDesActivites);
        return heuresMinimumCumulees;
    }

    /**
     * La méthode verificationDesHeures gere les méthodes qui calculent les heures de catégories avec un minimum à
     * remplir puis ajoute les heures d'activités sans minimums et inscrit ce total aux heures cumulé totales.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     */
    @Override
    public void verificationDesHeures(ArrayList<Activite> listeDesActivites) throws IOException {
        heuresCumulees += calculerHeuresCours(listeDesActivites);
        heuresCumulees += calculerHeuresConference(listeDesActivites);
        heuresCumulees += CalculerHeuresAucuneLimites(listeDesActivites);
        verifierHeuresMinimumPsychologues (heuresCumulees);
    }

    /**
     * La méthode verifierHeuresMinimumPsychologues vérifie si le minimum d'heure durant un cycle a été atteinte.
     *
     * @param heuresCumulees un entier représentant toutes les heures cumulé durant le cycle.
     */
    public void verifierHeuresMinimumPsychologues (int heuresCumulees){
        if (heuresCumulees < HEURES_MINIMUM_POUR_LE_CYCLE) {
            formulaireSortant.ajouterErreur("Un minimum de 90 heures de formation " +
                    "est requis pour les psychologues");
        }
    }
}
