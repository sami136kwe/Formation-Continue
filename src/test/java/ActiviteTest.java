import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ActiviteTest {

    protected String description = "une description";
    protected String categorie = "une categorie";
    protected int heures = 9;
    protected String date = "2023-12-18";


    @Test
    void getDate() {
        assertEquals("2023-12-18", date);
    }

    @Test
    void getDescription() {
        assertEquals("une description", description);
    }

    @Test
    void getHeures() {
        assertEquals(9, heures);
    }

    @Test
    void getCategorie() {
        assertEquals("une categorie", categorie);
    }

    @Test
    void initialiserFihcierJson() {
        Activite activite = new Activite("description", "categorie", 10, "2022-01-01");
        assertEquals("description", activite.getDescription());
        assertEquals("categorie", activite.getCategorie());
        assertEquals(10, activite.getHeures());
        assertEquals("2022-01-01", activite.getDate());
    }

    @Test
    void initialiserFichierDefault() {
        Activite activite = new Activite();
        assertEquals(null, activite.getDescription());
        assertEquals(null, activite.getCategorie());
        assertEquals(0, activite.getHeures());
        assertEquals(null, activite.getDate());
    }

    @Test
    void getDate_RetourneLaDateCorrecte() {
        Activite activite = new Activite("description", "categorie", 10, "2022-01-01");
        assertEquals("2022-01-01", activite.getDate());
    }

    @Test
    void getDescription_RetourneLaDescriptionCorrecte() {
        Activite activite = new Activite("description", "categorie", 10, "2022-01-01");
        assertEquals("description", activite.getDescription());
    }

    @Test
    void getHeures_RetourneLesHeuresCorrectes() {
        Activite activite = new Activite("description", "categorie", 10, "2022-01-01");
        assertEquals(10, activite.getHeures());
    }

    @Test
    void getCategorie_RetourneLaCategorieCorrecte() {
        Activite activite = new Activite("description", "categorie", 10, "2022-01-01");
        assertEquals("categorie", activite.getCategorie());
    }


}