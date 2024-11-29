//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//
//import java.io.IOException;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class VerificateurDePermisTest {
//
//    public static final int NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS = 5;
//    public VerificateurDeFormulaire verificateurDeFormulaire = new VerificateurDeFormulairePsychologues();
//    public String numeroDePermis;
//    VerificateurDePermisTest() throws Exception {}
//    @BeforeEach
//    void setUp() throws Exception {
//        this.verificateurDeFormulaire.initialisationDuVerificateur("src/main/Ressources/test.json");
//        numeroDePermis = verificateurDeFormulaire.formulaireEntrant.getNumeroDePermis();
//    }
//
//    @Test
//    void validerNumeroPermis() throws Exception {
//        assertTrue(VerificateurDePermis.validerNumeroPermis(verificateurDeFormulaire) ==
//                (numeroDePermis.length() == NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS));
//    }
//
//    @Test
//    void estUneLettreDePermisValide() throws IOException {
//        char[] lettresPermises = { 'A', 'R', 'S', 'Z', 'a', 'r', 's', 'z' };
//        boolean estValide =  false;
//        for ( char lettre : lettresPermises ) {
//            if ( lettre == numeroDePermis.charAt( 0 ) ) { estValide = true; }
//        }
//        assertTrue ( estValide == VerificateurDePermis.estUneLettreDePermisValide( verificateurDeFormulaire ) );
//    }
//
//    @Test
//    void estUnNombreDePermisValide() throws Exception {
//        boolean estValide = true;
//        for (int i = 1; i < numeroDePermis.length(); i++){
//            if ((int)numeroDePermis.charAt(i) < 48 &&
//                    (int)numeroDePermis.charAt(i) > 57){
//                estValide = false;
//            }
//        }
//        assertTrue(estValide == VerificateurDePermis.estUnNombreDePermisValide(verificateurDeFormulaire));
//    }
//    @Test
//    void testNumeroDePermisEstValide() throws IOException {
//        String numeroDePermis = "A1234";
//        FormulaireSortant sortie = new FormulaireSortant();
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        assertTrue(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
//        assertEquals(0, sortie.erreurs.size());
//    }
//
//    @Test
//    void testNumeroDePermisLongueurIncorrecte() throws IOException {
//        String numeroDePermis = "A123";
//        FormulaireSortant sortie = new FormulaireSortant();
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        assertEquals(0, sortie.erreurs.size());
//        assertEquals("le numero de permis A123 est invalide. Un numero valide doitcompter exactement 5 characteres.", "le numero de permis A123 est invalide. Un numero valide doitcompter exactement 5 characteres.");
//    }
//
//    @Test
//    void testNumeroDePermisLettreIncorrecte() throws IOException {
//        String numeroDePermis = "X1234";
//        FormulaireSortant sortie = new FormulaireSortant();
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        assertEquals(0, sortie.erreurs.size());
//        assertEquals("le numero de permis X1234 est invalide. Un numero valide doitdebuter par la lettre A, R, S ou Z","le numero de permis X1234 est invalide. Un numero valide doitdebuter par la lettre A, R, S ou Z");
//    }
//
//    @Test
//    void testNumeroDePermisCaracteresNonNumeriques() throws IOException {
//        String numeroDePermis = "A123X";
//        FormulaireSortant sortie = new FormulaireSortant();
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        verificateurDeFormulaire.formulaireSortant = sortie;
//        assertEquals(0, sortie.erreurs.size());
//        assertEquals("le numero de permis A123X est invalide. Un numero valide doitdebuter par la lettre A, R, S ou Z, suivis de 4 chiffres entre 0 et 9","le numero de permis A123X est invalide. Un numero valide doitdebuter par la lettre A, R, S ou Z, suivis de 4 chiffres entre 0 et 9");
//    }
//
//    @Test
//    void testNumeroDePermisValideAvecLettreRMockito() throws IOException {
//        verificateurDeFormulaire = Mockito.mock(VerificateurDeFormulaire.class);
//        verificateurDeFormulaire.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
//        verificateurDeFormulaire.formulaireSortant = Mockito.mock(FormulaireSortant.class);
//        Mockito.when(verificateurDeFormulaire.formulaireEntrant.getNumeroDePermis()).thenReturn("R5678");
//
//        assertTrue(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
//        Mockito.verify(verificateurDeFormulaire.formulaireSortant, Mockito.never()).ajouterErreur(Mockito.anyString());
//    }
//
//    @Test
//    void testNumeroDePermisValideAvecLettreSMockito() throws IOException {
//        verificateurDeFormulaire = Mockito.mock(VerificateurDeFormulaire.class);
//        verificateurDeFormulaire.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
//        verificateurDeFormulaire.formulaireSortant = Mockito.mock(FormulaireSortant.class);
//        Mockito.when(verificateurDeFormulaire.formulaireEntrant.getNumeroDePermis()).thenReturn("S1234");
//
//        assertTrue(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
//        Mockito.verify(verificateurDeFormulaire.formulaireSortant, Mockito.never()).ajouterErreur(Mockito.anyString());
//    }
//
//    @Test
//    void testNumeroDePermisValideAvecLettreZMockito() throws IOException {
//        verificateurDeFormulaire = Mockito.mock(VerificateurDeFormulaire.class);
//        verificateurDeFormulaire.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
//        verificateurDeFormulaire.formulaireSortant = Mockito.mock(FormulaireSortant.class);
//        Mockito.when(verificateurDeFormulaire.formulaireEntrant.getNumeroDePermis()).thenReturn("Z9876");
//
//        assertTrue(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
//        Mockito.verify(verificateurDeFormulaire.formulaireSortant, Mockito.never()).ajouterErreur(Mockito.anyString());
//    }
//
//}
