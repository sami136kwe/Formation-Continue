import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * La classe VerificateurDeFormulaireGeologues est utiliser pour valider les crtitères de formation continue
 * qui sont spécifiques a l'ordre des géologues.
 */
public class VerificateurDeFormulaireGeologues extends VerificateurDeFormulaire {
    private static final String ANNEE_MINIMUM_DU_CYCLE_2021_2024 = "2021";
    private static final String ANNEE_MAXIMUM_DU_CYCLE_2021_2024 = "2024";

    private static final int HEURES_DE_COURS_REQUISE = 22;
    private static final int HEURES_DE_PROJET_RECHERCHE_REQUISE = 3;
    private static final int HEURES_DE_GROUPE_DISCUSSION_REQUISE = 1;
    private static final int HEURES_MINIMUM_POUR_LE_CYCLE = 55;

    protected static final String ERREUR_HEURES_DE_COURS_BASSE = "Un minimum de 22 heures doivent être déclarées pour la catégorie : cours";
    protected static final String ERREUR_HEURES_DE_PROJET_BASSE = "Un minimum de 3 heures doivent être déclarées pour la catégorie : projet de recherche";
    protected static final String ERREUR_HEURES_DE_GROUPE_BASSE = "Un minimum d'une heure doit être déclarée pour la catégorie : groupe de discussion";
    protected static final String ERREUR_HEURES_TOTAL_BASSE = "Un minimum de 55 heures doivent être déclarées pour le cycle";

    /**
     * La méthode validerLeCycle valide que le cycle inscrit au dossier évalué est bien un cycle valide pour
     * l'ordre des géologues.
     *
     * @return vrai si le cycle est valide, sinon retourne faux.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     */
    @Override
    protected boolean validerLeCycle() throws IOException {
        if (!cycleEstValide()){
            formulaireSortant.ajouterErreur("Le cycle " + formulaireEntrant.getCycle() + " n'est pas valide. Seul le" +
                    " cycle '2021-2024' est supporté.");
            finValidation(cheminDuFichierSortant);
            System.exit(0);
        }
        return cycleEstValide();
    }

    /**
     * La méthode initialisationDuVerificateur sert a initialiser certaines variable et attributs selons les valeurs
     * authorisé pour l'ordre des géologues.
     *
     * @param entree un string contenant le chemin du fichier .json du formulaire qui a été fourni au programme.
     * @throws IOException si le chemin du fichier de sortie est invalide ou innaccessible.
     * @throws ParseException si le fichier .json ne respecte pas le bon format.
     */
    @Override
    public void initialisationDuVerificateur(String entree) throws IOException, ParseException {
        super.initialisationDuVerificateur(entree);

        ANNEE_MINUMUM_DU_CYCLE = ANNEE_MINIMUM_DU_CYCLE_2021_2024;
        ANNEE_MAXIMUM_DU_CYCLE = ANNEE_MAXIMUM_DU_CYCLE_2021_2024;
        DATE_MINIMUM_ACCEPTE = LocalDate.of(2021, 6, 1);
        DATE_MAXIMUM_ACCEPTE = LocalDate.of(2024, 6, 1);
    }

    /**
     * La méthode CalculerHeuresAvecMinimum Calcule les heures des activités nécéssitant un minimum d'heure durant
     * le cycle et retourne le nombre total d'heure comptabilisé. Des messages d'erreurs seront produit pour les
     * activités ne remplissant pas les minimums requis.
     *
     * @param listeDesActivites la liste des activités valides à vérifier
     * @return un entier représentant le nombre d'heure total complété dans ces catégories.
     */
    protected int CalculerHeuresAvecMinimum(ArrayList<Activite> listeDesActivites) {
        int heuresMinimumCumulees = calculerHeuresCours(listeDesActivites);
        heuresCoursAtteint(calculerHeuresCours(listeDesActivites));
        heuresMinimumCumulees += calculerHeuresProjetDeRecherche(listeDesActivites);
        heuresProjetDeRechercheAtteint(calculerHeuresProjetDeRecherche(listeDesActivites));
        heuresMinimumCumulees += calculerHeuresGroupeDeDiscussion(listeDesActivites);
        heuresGroupeDeDiscussionAtteint(calculerHeuresGroupeDeDiscussion(listeDesActivites));
        return heuresMinimumCumulees;
    }

    /**
     * La méthode heuresCoursAtteint valide si les exigence en heure pour la catégorie cours ont été remplis.
     * Si elle ne sont pas ateinte un message d'erreur est inscrit au dossier.
     *
     * @param nombreHeure le nombre d'heures total calculé pour la catégorie cour au dossier.
     * @return vrai si les exigeances sont atteintes, sinon retourne faux
     */
    private boolean heuresCoursAtteint(int nombreHeure){
        if(nombreHeure < HEURES_DE_COURS_REQUISE){
            formulaireSortant.ajouterErreur(ERREUR_HEURES_DE_COURS_BASSE);
        }
        return nombreHeure > HEURES_DE_COURS_REQUISE;
    }

    /**
     * La méthode heuresCoursAtteint valide si les exigence en heure pour la catégorie projet de recherche ont été
     * remplis. Si elle ne sont pas ateinte un message d'erreur est inscrit au dossier.
     *
     * @param nombreHeure le nombre d'heures total calculé pour la catégorie projet de recherche au dossier.
     * @return vrai si les exigeances sont atteintes, sinon retourne faux
     */
    private boolean heuresProjetDeRechercheAtteint(int nombreHeure){
        if(nombreHeure < HEURES_DE_PROJET_RECHERCHE_REQUISE){
            formulaireSortant.ajouterErreur(ERREUR_HEURES_DE_PROJET_BASSE);
        }
        return nombreHeure > HEURES_DE_PROJET_RECHERCHE_REQUISE;
    }

    /**
     * La méthode heuresCoursAtteint valide si les exigence en heure pour la catégorie groupe de discussion ont été
     * remplis. Si elle ne sont pas ateinte un message d'erreur est inscrit au dossier.
     *
     * @param nombreHeure le nombre d'heures total calculé pour la catégorie groupe de discussion au dossier.
     * @return vrai si les exigeances sont atteintes, sinon retourne faux
     */
    private boolean heuresGroupeDeDiscussionAtteint(int nombreHeure){
        if(nombreHeure < HEURES_DE_GROUPE_DISCUSSION_REQUISE){
            formulaireSortant.ajouterErreur(ERREUR_HEURES_DE_GROUPE_BASSE);
        }
        return nombreHeure > HEURES_DE_GROUPE_DISCUSSION_REQUISE;
    }

    /**
     * La méthode verificationDesHeures gere les méthodes qui calculent les heures de catégories avec un minimum à
     * remplir puis ajoute le total des heures de catégories sans minimum et ajoute ce total aux heures cumulé totales.
     *
     * @param listeDesActivites la liste de toutes les activité inscrite dans le dossier traité
     */
    @Override
    public void verificationDesHeures(ArrayList<Activite> listeDesActivites){
        heuresCumulees += CalculerHeuresAvecMinimum(listeDesActivites);
        heuresCumulees += CalculerHeuresSansMinimum(listeDesActivites);
        verifierHeuresMinimumGeologues (heuresCumulees);
    }

    /**
     * La méthode CalculerHeuresSansMinimum Calcule les heures des activités ne nécéssitant aucun minimum d'heure
     * durant le cycle et retourne le nombre total d'heure comptabilisé.
     *
     * @param listeDesActivites la liste des activités valides à vérifier
     * @return un entier représentant le nombre d'heure total complété dans ces catégories.
     */
    protected int CalculerHeuresSansMinimum(ArrayList<Activite> listeDesActivites) {
        int heuresMinimumCumulees = calculerHeuresAtelier(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresSeminaire(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresColloque(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresConference(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresLectureDirige(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresPresentation(listeDesActivites);
        heuresMinimumCumulees += calculerHeuresRedactionProfessionnelle(listeDesActivites);
        return heuresMinimumCumulees;
    }

    /**
     * La méthode verifierHeuresMinimumGeologues vérifie si le minimum d'heure durant un cycle a été atteinte.
     *
     * @param heuresCumulees un entier représentant toutes les heures cumulé durant le cycle.
     */
    public void verifierHeuresMinimumGeologues (int heuresCumulees){
        if (heuresCumulees < HEURES_MINIMUM_POUR_LE_CYCLE) {
            formulaireSortant.ajouterErreur("Un minimum de 55 heures de formation " +
                    "est requis pour les géologues");
        }
    }
}