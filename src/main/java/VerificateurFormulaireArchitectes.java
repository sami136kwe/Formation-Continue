import org.json.simple.parser.ParseException;

import java.io.IOException;
import java.time.LocalDate;

public class VerificateurFormulaireArchitectes extends VerificateurDeFormulaire {

    private static final String ANNEE_MINUMUM_DU_CYCLE_2023_2025 = "2023";
    private static final String ANNEE_MAXIMUM_DU_CYCLE_2023_2025 = "2025";

    private static final String ANNEE_MINUMUM_DU_CYCLE_2020_2022 = "2020";
    private static final String ANNEE_MAXIMUM_DU_CYCLE_2020_2022 = "2022";

    private static final String ANNEE_MINUMUM_DU_CYCLE_2018_2020 = "2018";
    private static final String ANNEE_MAXIMUM_DU_CYCLE_2018_2020 = "2020";

    private static final LocalDate DEBUT_CYCLE_2023_2025 = LocalDate.of(2023, 4, 1);
    private static final LocalDate FIN_CYCLE_2023_2025 = LocalDate.of(2025, 4, 1);
    private static final LocalDate DEBUT_CYCLE_2020_2022 = LocalDate.of(2020, 4, 1);
    private static final LocalDate FIN_CYCLE_2020_2022 = LocalDate.of(2022, 4, 1);
    private static final LocalDate DEBUT_CYCLE_2018_2020 = LocalDate.of(2018, 4, 1);
    private static final LocalDate FIN_CYCLE_2018_2020 = LocalDate.of(2020, 7, 1);

    private static final int HEURES_MINIMUM_POUR_LE_CYCLE = 42;


    private boolean validerCycle2018_2020() throws IOException {
        if(formulaireEntrant.getCycle().split("-")[0].equals(ANNEE_MINUMUM_DU_CYCLE_2018_2020) &&
                formulaireEntrant.getCycle().split("-")[1].equals(ANNEE_MAXIMUM_DU_CYCLE_2018_2020)){
            assignerDatesDebutEtFinDuCycle2018_2020();
        }
        return validerLeCycle();
    }

    private void assignerDatesDebutEtFinDuCycle2018_2020(){
        ANNEE_MINUMUM_DU_CYCLE   = ANNEE_MINUMUM_DU_CYCLE_2018_2020;
        ANNEE_MAXIMUM_DU_CYCLE   = ANNEE_MAXIMUM_DU_CYCLE_2018_2020;
        DATE_MINIMUM_ACCEPTE     = DEBUT_CYCLE_2018_2020;
        DATE_MAXIMUM_ACCEPTE     = FIN_CYCLE_2018_2020;
    }

    private boolean validerCycle2020_2022() throws IOException {
        if(formulaireEntrant.getCycle().split("-")[0].equals(ANNEE_MINUMUM_DU_CYCLE_2020_2022) &&
                formulaireEntrant.getCycle().split("-")[1].equals(ANNEE_MAXIMUM_DU_CYCLE_2020_2022)){
            assignerDatesDebutEtFinDuCycle2020_2022();
        }
        return validerLeCycle();
    }

    private void assignerDatesDebutEtFinDuCycle2020_2022(){
        ANNEE_MINUMUM_DU_CYCLE   = ANNEE_MINUMUM_DU_CYCLE_2020_2022;
        ANNEE_MAXIMUM_DU_CYCLE   = ANNEE_MAXIMUM_DU_CYCLE_2020_2022;
        DATE_MINIMUM_ACCEPTE     = DEBUT_CYCLE_2020_2022;
        DATE_MAXIMUM_ACCEPTE     = FIN_CYCLE_2020_2022;
    }

    private boolean validerCycle2023_2025(){
        if(formulaireEntrant.getCycle().split("-")[0].equals(ANNEE_MINUMUM_DU_CYCLE_2023_2025) &&
                formulaireEntrant.getCycle().split("-")[1].equals(ANNEE_MAXIMUM_DU_CYCLE_2023_2025)){
            assignerDatesDebutEtFinDuCycle2023_2025();
        }
        return (cycleEstValide());
    }

    private void assignerDatesDebutEtFinDuCycle2023_2025(){
        ANNEE_MINUMUM_DU_CYCLE   = ANNEE_MINUMUM_DU_CYCLE_2023_2025;
        ANNEE_MAXIMUM_DU_CYCLE   = ANNEE_MAXIMUM_DU_CYCLE_2023_2025;
        DATE_MINIMUM_ACCEPTE     = DEBUT_CYCLE_2023_2025;
        DATE_MAXIMUM_ACCEPTE     = FIN_CYCLE_2023_2025;
    }

    protected void initialisationDuCycle() throws IOException {
        validerCycle2018_2020();
        validerCycle2020_2022();
        validerCycle2023_2025();
        heuresMinimumPourLeCycle = HEURES_MINIMUM_POUR_LE_CYCLE;
    }

    @Override
    public void initialisationDuVerificateur(String entree) throws IOException, ParseException {
        super.initialisationDuVerificateur(entree);
        initialisationDuCycle();
        if (!validerLeCycle()){
            formulaireSortant.ajouterErreur("Le cycle " + formulaireEntrant.getCycle() + " n'est pas valide");
            System.out.println("Le cycle " + formulaireEntrant.getCycle() + " n'est pas valide");
            finValidation(cheminDuFichierSortant);
            System.exit(0);
        }
    }

   @Override
public void verificationDesHeuresActivitesPrincipales() throws IOException {
    boolean heuresMinimumVerifiees = false;
    for (Activite activite : formulaireEntrant.getAllActivite()) {
        if (estUneActivitePrincipale(activite) && verifierDateActivite(activite)) {
            if (!heuresMinimumVerifiees) {
                verifierHeuresMinimumArchitectes(activite.getHeures());
                heuresMinimumVerifiees = true;
            }
            inserrerErreurHeureJournalieres(activite);
        }
    }
}

    public void verifierHeuresMinimumArchitectes (int heuresCumulees){
        if (heuresCumulees < HEURES_MINIMUM_POUR_LE_CYCLE) {
            formulaireSortant.ajouterErreur("Un minimum de 42 heures de formation " +
                    "est requis pour les architectes");
        }
   }
}
