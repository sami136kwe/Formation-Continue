import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.LocalDate;

public class VerificateurDeFormulairePsychologues extends VerificateurDeFormulaire {

    private static final int HEURES_DE_COURS_REQUISE = 25;
    private static final int HEURES_DE_COCONFERENCE_MAXIMUM = 15;
    protected static final String    ERREUR_HEURES_DE_COURS_BASSE =  "Un minimum de 25 heures doivent être " +
            "déclarées pour la catégorie : cours";

    private int heuresDeConference;

    @Override
    public void initialisationDuVerificateur(String entree) throws IOException, ParseException {
        super.initialisationDuVerificateur(entree);

        ANNEE_MINUMUM_DU_CYCLE   = "2020";
        ANNEE_MAXIMUM_DU_CYCLE   = "2025";
        DATE_MINIMUM_ACCEPTE     = LocalDate.of(2020,01,01);
        DATE_MAXIMUM_ACCEPTE     = LocalDate.of(2025,01,01);
        heuresMinimumPourLeCycle = 90;
    }

    protected boolean validerLeCycle() throws IOException {
        String cycle = formulaireEntrant.getCycle();
        if (!cycleEstValide()) {
            formulaireSortant.ajouterErreur("Le cycle " + cycle + " n'est pas valide. Seul le cycle " +
                                            "2020-2025 est accepté.");
            formulaireSortant.ecrireLesResultatAuFichier(cheminDuFichierSortant);
            System.exit(0);
            return false;
        }
        return true;
    }
    protected boolean cycleEstValide() {
        return (ANNEE_MINUMUM_DU_CYCLE.equals(formulaireEntrant.getCycle().split("-")[0]) &&
                ANNEE_MAXIMUM_DU_CYCLE.equals(formulaireEntrant.getCycle().split("-")[1]));
    }

    public int comptabiliserHeuresTotalesDeActivite(Activite activite) throws IOException {
        int heuresComptabilisees = 0;
        if ( estPrincipaleEtValide( activite ) ) {
            heuresComptabilisees = Math.max( activite.getHeures(), HEURES_MAX_PAR_JOUR);
        }
        return heuresComptabilisees;
    }
    public int comptabiliserHeuresTotalesDeCours(Activite activite){
        int heuresComptabilisees = 0;
        if ( activite.getCategorie().equalsIgnoreCase("cours") ) {
            heuresComptabilisees = Math.max( activite.getHeures(), HEURES_MAX_PAR_JOUR);
        }
        return heuresComptabilisees;
    }
    public int comptabiliserHeuresTotalesDeConference(Activite activite){
        int heuresComptabilisees = 0;
        if ( activite.getCategorie().equalsIgnoreCase("conférence") ) {
            heuresComptabilisees = Math.max( activite.getHeures(), HEURES_MAX_PAR_JOUR);
        }
        return heuresComptabilisees;
    }

    @Override
    public void verificationDesHeuresActivitesPrincipales() throws IOException {
        int heuresDeCours = 0;

        for (int i = 0; i < formulaireEntrant.getNombreDactivites(); i++) {
            heuresCumulees += comptabiliserHeuresTotalesDeActivite(formulaireEntrant.getActivite(i));
            heuresDeCours  += comptabiliserHeuresTotalesDeCours(formulaireEntrant.getActivite(i));
            heuresDeConference += comptabiliserHeuresTotalesDeConference(formulaireEntrant.getActivite(i));
        }

        if(heuresDeConference > HEURES_DE_COCONFERENCE_MAXIMUM) {
            heuresCumulees -= heuresDeConference - HEURES_DE_COCONFERENCE_MAXIMUM;
        }

        if (heuresDeCours < HEURES_DE_COURS_REQUISE) {
            formulaireSortant.ajouterErreur(ERREUR_HEURES_DE_COURS_BASSE);
        }
    }
}
