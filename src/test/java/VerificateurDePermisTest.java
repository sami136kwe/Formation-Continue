import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class VerificateurDePermisTest {

    public static final int NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS = 5;
    public VerificateurDeFormulaire verificateurDeFormulaire;
    public String numeroDePermis;

    @BeforeEach
    void setUp() throws Exception {
        verificateurDeFormulaire = new VerificateurDeFormulairePsychologues();
        verificateurDeFormulaire.initialisationDuVerificateur("src/main/Ressources/input.json");
        verificateurDeFormulaire.formulaireSortant = new FormulaireSortant(); // Initialisation ici
        numeroDePermis = verificateurDeFormulaire.formulaireEntrant.getNumeroDePermis();
    }

    @Test
    void validerNumeroPermis() throws Exception {
        assertTrue(VerificateurDePermis.validerNumeroPermis(verificateurDeFormulaire) ==
                (numeroDePermis.length() == NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS));
    }

    @Test
    void estUneLettreDePermisValide() throws IOException {
        char[] lettresPermises = { 'A', 'R', 'S', 'Z', 'a', 'r', 's', 'z' };
        boolean estValide = false;
        for (char lettre : lettresPermises) {
            if (lettre == numeroDePermis.charAt(0)) {
                estValide = true;
                break;
            }
        }
        assertTrue(estValide == VerificateurDePermis.estUneLettreDePermisValide(verificateurDeFormulaire));
    }

    @Test
    void estUnNombreDePermisValide() throws Exception {
        boolean estValide = true;
        for (int i = 1; i < numeroDePermis.length(); i++) {
            if (numeroDePermis.charAt(i) < '0' || numeroDePermis.charAt(i) > '9') {
                estValide = false;
                break;
            }
        }
        assertTrue(estValide == VerificateurDePermis.estUnNombreDePermisValide(verificateurDeFormulaire));
    }

    @Test
    void testNumeroDePermisEstValide() throws IOException {
        String numeroDePermis = "A1234";
        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
        assertTrue(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
        assertEquals(0, verificateurDeFormulaire.formulaireSortant.erreurs.size());
    }

    @Test
    void testNumeroDePermisLongueurIncorrecte() throws IOException {
        String numeroDePermis = "A123";
        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
        assertEquals(1, verificateurDeFormulaire.formulaireSortant.erreurs.size());
        assertEquals("le numero de permis A123 est invalide. Un numero valide doit compter exactement 5 characteres.", verificateurDeFormulaire.formulaireSortant.erreurs.get(0));
    }

    @Test
    void testNumeroDePermisLettreIncorrecte() throws IOException {
        String numeroDePermis = "X1234";
        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
        assertEquals(1, verificateurDeFormulaire.formulaireSortant.erreurs.size());
        assertEquals("le numero de permis X1234 est invalide. Un numero valide doit debuter par la lettre A, R, S ou Z", verificateurDeFormulaire.formulaireSortant.erreurs.get(0));
    }

    @Test
    void testNumeroDePermisCaracteresNonNumeriques() throws IOException {
        String numeroDePermis = "A123X";
        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
        assertEquals(1, verificateurDeFormulaire.formulaireSortant.erreurs.size());
        assertEquals("le numero de permis A123X est invalide. Un numero valide doit debuter par la lettre A, R, S ou Z, suivis de 4 chiffres entre 0 et 9", verificateurDeFormulaire.formulaireSortant.erreurs.get(0));
    }

    @Test
    void testNumeroDePermisValideAvecMajusculesEtMinuscules() throws IOException {
        String numeroDePermis = "a1234"; // Test avec une lettre minuscule
        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
        assertEquals(1, verificateurDeFormulaire.formulaireSortant.erreurs.size());
        assertEquals("le numero de permis a1234 est invalide. Un numero valide doit debuter par la lettre A, R, S ou Z", verificateurDeFormulaire.formulaireSortant.erreurs.get(0));
    }

    @Test
    void testNumeroDePermisValide() throws IOException {
        String numeroDePermis = "A1234"; // Test avec un numéro valide
        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
        assertTrue(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
        assertEquals(0, verificateurDeFormulaire.formulaireSortant.erreurs.size());
    }
}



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
//    private VerificateurDeFormulaire verificateurDeFormulaire;
//
//    @BeforeEach
//    void setUp() throws Exception {
//        verificateurDeFormulaire = new VerificateurDeFormulairePsychologues();
//        verificateurDeFormulaire.initialisationDuVerificateur("src/main/Ressources/input.json");
//        verificateurDeFormulaire.formulaireSortant = new FormulaireSortant(); // Initialisation ici
//    }
//
//    @Test
//    void validerNumeroPermis() throws Exception {
//        String numeroDePermis = "A1234";
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        assertTrue(VerificateurDePermis.validerNumeroPermis(verificateurDeFormulaire) ==
//                (numeroDePermis.length() == NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS));
//    }
//
//    @Test
//    void estUneLettreDePermisValide() throws IOException {
//        String numeroDePermis = "A1234";
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        char[] lettresPermises = { 'A', 'R', 'S', 'Z', 'a', 'r', 's', 'z' };
//        boolean estValide = false;
//        for (char lettre : lettresPermises) {
//            if (lettre == numeroDePermis.charAt(0)) {
//                estValide = true;
//                break;
//            }
//        }
//        assertTrue(estValide == VerificateurDePermis.estUneLettreDePermisValide(verificateurDeFormulaire));
//    }
//
//    @Test
//    void estUnNombreDePermisValide() throws Exception {
//        String numeroDePermis = "A1234";
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        boolean estValide = true;
//        for (int i = 1; i < numeroDePermis.length(); i++) {
//            if (numeroDePermis.charAt(i) < '0' || numeroDePermis.charAt(i) > '9') {
//                estValide = false;
//                break;
//            }
//        }
//        assertTrue(estValide == VerificateurDePermis.estUnNombreDePermisValide(verificateurDeFormulaire));
//    }
//
//    @Test
//    void testNumeroDePermisEstValide() throws IOException {
//        String numeroDePermis = "A1234";
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        assertTrue(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
//        assertEquals(0, verificateurDeFormulaire.formulaireSortant.erreurs.size());
//    }
//
//    @Test
//    void testNumeroDePermisLongueurIncorrecte() throws IOException {
//        String numeroDePermis = "A123"; // Longueur incorrecte
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
//        assertEquals(1, verificateurDeFormulaire.formulaireSortant.erreurs.size());
//        assertEquals("le numero de permis A123 est invalide. Un numero valide doit compter exactement 5 characteres.", verificateurDeFormulaire.formulaireSortant.erreurs.get(0));
//    }
//
//    @Test
//    void testNumeroDePermisLettreIncorrecte() throws IOException {
//        String numeroDePermis = "X1234"; // Lettre incorrecte
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
//        assertEquals(1, verificateurDeFormulaire.formulaireSortant.erreurs.size());
//        assertEquals("le numero de permis X1234 est invalide. Un numero valide doit debuter par la lettre A, R, S ou Z", verificateurDeFormulaire.formulaireSortant.erreurs.get(0));
//    }
//
//    @Test
//    void testNumeroDePermisCaracteresNonNumeriques() throws IOException {
//        String numeroDePermis = "A123X"; // Caractère non numérique
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
//        assertEquals(1, verificateurDeFormulaire.formulaireSortant.erreurs.size());
//        assertEquals("le numero de permis A123X est invalide. Un numero valide doit debuter par la lettre A, R, S ou Z, suivis de 4 chiffres entre 0 et 9", verificateurDeFormulaire.formulaireSortant.erreurs.get(0));
//    }
//
//    @Test
//    void testNumeroDePermisValideAvecMajusculesEtMinuscules() throws IOException {
//        String numeroDePermis = "a1234"; // Test avec une lettre minuscule
//        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = numeroDePermis;
//        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
//        assertEquals(1, verificateurDeFormulaire.formulaireSortant.erreurs.size());
//        assertEquals("le numero de permis a1234 est invalide. Un numero valide doit debuter par la lettre A, R, S ou Z", verificateurDeFormulaire.formulaireSortant.erreurs.get(0));
//    }
//    // Tests utilisant Mockito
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
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//// Tests utilisant Mockito
////    @Test
////    void testNumeroDePermisLongueurIncorrecteMockito() throws IOException {
////        verificateurDeFormulaire = Mockito.mock(VerificateurDeFormulaire.class);
////        verificateurDeFormulaire.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
////        verificateurDeFormulaire.formulaireSortant = Mockito.mock(FormulaireSortant.class);
////        Mockito.when(verificateurDeFormulaire.formulaireEntrant.getNumeroDePermis()).thenReturn("A123");
////
////        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
////        Mockito.verify(verificateurDeFormulaire.formulaireSortant).ajouterErreur("le numero de permis A123 est invalide. Un numero valide doit compter exactement 5 characteres.");
////    }
//
////    @Test
////    void testNumeroDePermisLettreIncorrecteMockito() throws IOException {
////        verificateurDeFormulaire = Mockito.mock(VerificateurDeFormulaire.class);
////        verificateurDeFormulaire.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
////        verificateurDeFormulaire.formulaireSortant = Mockito.mock(FormulaireSortant.class);
////        Mockito.when(verificateurDeFormulaire.formulaireEntrant.getNumeroDePermis()).thenReturn("X1234");
////
////        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
////        Mockito.verify(verificateurDeFormulaire.formulaireSortant).ajouterErreur("le numero de permis X1234 est invalide. Un numero valide doit debuter par la lettre A, R, S ou Z");
////    }
//
////    @Test
////    void testNumeroDePermisCaracteresNonNumeriquesMockito() throws IOException {
////        verificateurDeFormulaire = Mockito.mock(VerificateurDeFormulaire.class);
////        verificateurDeFormulaire.formulaireEntrant = Mockito.mock(FormulaireEntrant.class);
////        verificateurDeFormulaire.formulaireSortant = Mockito.mock(FormulaireSortant.class);
////        Mockito.when(verificateurDeFormulaire.formulaireEntrant.getNumeroDePermis()).thenReturn("A123X");
////
////        assertFalse(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
////        Mockito.verify(verificateurDeFormulaire.formulaireSortant).ajouterErreur("le numero de permis A123X est invalide. Un numero valide doit debuter par la lettre A, R, S ou Z, suivis de 4 chiffres entre 0 et 9");
////    }