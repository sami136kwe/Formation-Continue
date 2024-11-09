import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ActiviteTest {

    @Test
    void testConstructeurAvecParametres() {
        Activite activite = new Activite("Réunion", "Travail", 2, "2023-10-01");
        assertEquals("Réunion", activite.getDescription());
        assertEquals("Travail", activite.getCategorie());
        assertEquals(2, activite.getHeures());
        assertEquals("2023-10-01", activite.getDate());
    }

    @Test
    void testConstructeurSansParametres() {
        Activite activite = new Activite();
        assertNull(activite.getDescription());
        assertNull(activite.getCategorie());
        assertEquals(0, activite.getHeures());
        assertNull(activite.getDate());
    }

    @Test
    void testGetters() {
        Activite activite = new Activite("Formation", "Éducation", 3, "2023-10-02");
        assertEquals("Formation", activite.getDescription());
        assertEquals("Éducation", activite.getCategorie());
        assertEquals(3, activite.getHeures());
        assertEquals("2023-10-02", activite.getDate());
    }
}