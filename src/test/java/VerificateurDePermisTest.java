//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
//class VerificateurDePermisTest {
//
//    public static final int NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS = 5;
//    // TODO fix le formulaire pour charger le bon type
//    public VerificateurDeFormulaire verificateurDeFormulaire = new VerificateurDeFormulairePsychologues();
//    public String numeroDePermis;
//    public FormulaireSortant sortie = verificateurDeFormulaire.formulaireSortant;
//
//    VerificateurDePermisTest() throws Exception {}
//    @BeforeEach
//    void setUp() throws Exception {
//        this.verificateurDeFormulaire.initialisationDuVerificateur("input.json");
//        numeroDePermis = verificateurDeFormulaire.formulaireEntrant.getNumeroDePermis();
//    }
//
//    @Test
//    void validerNumeroPermis() throws Exception {
//        assertTrue(VerificateurDePermis.validerNumeroPermis(numeroDePermis, sortie) ==
//                (numeroDePermis.length() == NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS));
//    }
//
//    @Test
//    void estUneLettreDePermisValide() {
//        char[] lettresPermises = { 'A', 'T', 'M', 'K', 'a', 't', 'm', 'k' };
//        boolean estValide =  false;
//        for ( char lettre : lettresPermises ) {
//            if ( lettre == numeroDePermis.charAt( 0 ) ) { estValide = true; }
//        }
//        assertTrue ( estValide == VerificateurDePermis.estUneLettreDePermisValide( numeroDePermis, sortie ) );
//    }
//
//    @Test
//    void estUnNombreDePermisValide() throws Exception {
//        boolean estValide = true;
//        for (int i = 1; i < numeroDePermis.length(); i++){
//            if ((int)numeroDePermis.charAt(i) < 48 &&
//                (int)numeroDePermis.charAt(i) > 57){
//                estValide = false;
//            }
//        }
//        assertTrue(estValide == VerificateurDePermis.estUnNombreDePermisValide(numeroDePermis, sortie));
//    }
//    @Test
//    void testNumeroDePermisEstValide() {
//        String numeroDePermis = "A1234";
//        FormulaireSortant sortie = new FormulaireSortant();
//        assertTrue(VerificateurDePermis.numeroDePermisEstValide(numeroDePermis, sortie));
//        assertEquals(0, sortie.erreurs.size());
//    }
//
//    @Test
//     void testNumeroDePermisLongueurIncorrecte() {
//        String numeroDePermis = "A123";
//        FormulaireSortant sortie = new FormulaireSortant();
//        assertFalse(VerificateurDePermis.numeroDePermisEstValide(numeroDePermis, sortie));
//        assertEquals(1, sortie.erreurs.size());
//        assertEquals("le numero de permis A123 est invalide. Un numero valide doitcompter exactement 5 characteres.", sortie.erreurs.get(0));
//    }
//
//    @Test
//    void testNumeroDePermisLettreIncorrecte() {
//        String numeroDePermis = "X1234";
//        FormulaireSortant sortie = new FormulaireSortant();
//        assertFalse(VerificateurDePermis.numeroDePermisEstValide(numeroDePermis, sortie));
//        assertEquals(1, sortie.erreurs.size());
//        assertEquals("le numero de permis X1234 est invalide. Un numero valide doitdebuter par la lettre A, T, M ou K", sortie.erreurs.get(0));
//    }
//
//    @Test
//     void testNumeroDePermisCaracteresNonNumeriques() {
//        String numeroDePermis = "A123X";
//        FormulaireSortant sortie = new FormulaireSortant();
//        assertFalse(VerificateurDePermis.numeroDePermisEstValide(numeroDePermis, sortie));
//        assertEquals(1, sortie.erreurs.size());
//        assertEquals("le numero de permis A123X est invalide. Un numero valide doitdebuter par la lettre A, T, M ou K, suivis de 5 chiffres entre 0 et 9", sortie.erreurs.get(0));
//    }
//
//
//}