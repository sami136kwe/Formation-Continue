import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
        assertEquals(VerificateurDePermis.validerNumeroPermis(verificateurDeFormulaire), (numeroDePermis.length() == NOMBRE_DE_CHARACTERE_DANS_LE_NUMEROS_DE_PERMIS));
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
        assertEquals(estValide, VerificateurDePermis.estUneLettreDePermisValide(verificateurDeFormulaire));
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
        assertEquals(estValide, VerificateurDePermis.estUnNombreDePermisValide(verificateurDeFormulaire));
    }

    @Test
    void testNumeroDePermisEstValide() throws IOException {
        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = "A1234";
        assertTrue(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
        assertEquals(0, verificateurDeFormulaire.formulaireSortant.erreurs.size());
    }

    @Test
    void testNumeroDePermisValide() throws IOException {
        verificateurDeFormulaire.formulaireEntrant.numeroDePermis = "A1234";
        assertTrue(VerificateurDePermis.numeroDePermisEstValide(verificateurDeFormulaire));
        assertEquals(0, verificateurDeFormulaire.formulaireSortant.erreurs.size());
    }

}



