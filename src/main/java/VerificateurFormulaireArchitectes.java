import java.time.LocalDate;

public class VerificateurFormulaireArchitectes extends VerificateurDeFormulaire {

//    private static final String CYCLE_2023_2025 = "2023-2025";
//    private static final String CYCLE_2020_2022 = "2020-2022";
//    private static final String CYCLE_2018_2020 = "2018-2020";
//
//
//    private static final LocalDate DEBUT_CYCLE_2023_2025 = LocalDate.of(2023, 4, 1);
//    private static final LocalDate FIN_CYCLE_2023_2025 = LocalDate.of(2025, 4, 1);
//    private static final LocalDate DEBUT_CYCLE_2020_2022 = LocalDate.of(2020, 4, 1);
//    private static final LocalDate FIN_CYCLE_2020_2022 = LocalDate.of(2022, 4, 1);
//    private static final LocalDate DEBUT_CYCLE_2018_2020 = LocalDate.of(2018, 4, 1);
//    private static final LocalDate FIN_CYCLE_2018_2020 = LocalDate.of(2020, 7, 1);
//
//    private static final int HEURES_MINIMUM = 42;
//
//
//    @Override
//    public boolean validerLeCycle(String cycleAVerifier) {
//
//            LocalDate currentDate = LocalDate.now();
//            boolean validation = false;
//
//            switch (cycleAVerifier) {
//                case CYCLE_2023_2025:
//                    validation = !currentDate.isBefore(DEBUT_CYCLE_2023_2025) && !currentDate.isAfter(FIN_CYCLE_2023_2025);
//                    break;
//                case CYCLE_2020_2022:
//                    validation = !currentDate.isBefore(DEBUT_CYCLE_2020_2022) && !currentDate.isAfter(FIN_CYCLE_2020_2022);
//                    break;
//                case CYCLE_2018_2020:
//                    validation = !currentDate.isBefore(DEBUT_CYCLE_2018_2020) && !currentDate.isAfter
//                            (FIN_CYCLE_2018_2020.plusDays(1));
//                    break;
//                default:
//                    break;
//            }
//            if (!validation) {
//                formulaireSortant.ajouterErreur("Le cycle " + cycleAVerifier + " n'est pas valide pour les architectes");
//            }
//            return validation;
//        }
//
//        public void verifierHeuresMinimumArchitectes (int heuresCumulees){
//        if (heuresCumulees < HEURES_MINIMUM) {
//            formulaireSortant.ajouterErreur("Un minimum de 42 heures de formation est requis pour les architectes");
//        }
//    }
//
//    @Override
    public boolean validerLeCycle() throws Exception {
        return false;
    }

    @Override
    public void verificationDesHeuresActivitesPrincipales() throws Exception {

    }
}
