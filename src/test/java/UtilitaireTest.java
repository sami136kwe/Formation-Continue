import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UtilitaireTest {



    @Test
    void comparerStringEtTableau_STRING() {
        String[] tableauDeString = {"string1", "string2", "string3"};
        assertTrue(Utilitaire.comparerStringEtTableau("string2", tableauDeString));
    }

    @Test
    void comparerStringEtTableau_StringNonExitent() {
        String[] tableauDeString = {"string1", "string2", "string3"};
        assertFalse(Utilitaire.comparerStringEtTableau("string4", tableauDeString));
    }

    @Test
    void comparerStringEtTableau_TableauVide() {
        String[] tableauDeString = {};
        assertFalse(Utilitaire.comparerStringEtTableau("string1", tableauDeString));
    }



    @Test
    void comparerCharEtTableau_Char() {
        char[] lettre = {'a', 'b', 'c'};
        assertTrue(Utilitaire.comparerCharEtTableau('c', lettre));
    }

    @Test
    void comparerCharEtTableau_CharNonExistent() {
        char[] lettre = {'a', 'b', 'c'};
        assertFalse(Utilitaire.comparerCharEtTableau('d', lettre));
    }

    @Test
    void comparerCharEtTableau_TableauVide() {
        char[] lettre = {};
        assertFalse(Utilitaire.comparerCharEtTableau('a', lettre));
    }



    @Test
    void charEstUnNombre_Chiffre() {
        assertTrue(Utilitaire.charEstUnNombre('5'));
    }

    @Test
    void charEstUnNombre_PasChiffre() {
        assertFalse(Utilitaire.charEstUnNombre('%'));
    }



    @Test
    void contientSeulementDesNombres_ChaineChiffre() {
        assertTrue(Utilitaire.contientSeulementDesNombres("12345"));
    }

    @Test
    void contientSeulementDesNombres_ChaineChiffreChar() {
        assertFalse(Utilitaire.contientSeulementDesNombres("123abc"));
    }

    @Test
    void contientSeulementDesNombres_ChaineVide() {
        assertTrue(Utilitaire.contientSeulementDesNombres(""));

    }
}