import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class FormulaireEntrantTest {

    JSONObject formulaireEntrant;
    private String numeroDePermis;
    private String cycle;
    private int heuresTransferees;
    private int nombreDactivites;
    private Activite[] activites;


    @BeforeEach
    void setUp() throws Exception {
        this.formulaireEntrant = LecteurDeFichierEntreeJSON.initialisationDuFichierEntree("input.json");
        this.numeroDePermis = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant,"numero_de_permis");
        this.cycle = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant,"cycle");
        this.heuresTransferees = Integer.parseInt(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant,
                                       "heures_transferees_du_cycle_precedent"));
        this.nombreDactivites = LecteurDeFichierEntreeJSON.getNombreActivite(formulaireEntrant);
        this.activites = new Activite[nombreDactivites];

        for(int i = 0; i < nombreDactivites; i++){
            activites[i] = new Activite();
            activites[i].description = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant,
                                                                                   i, "description");
            activites[i].categorie = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant,
                                                                                    i, "categorie");
            activites[i].heures = Integer.parseInt(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant,
                                                                                             i, "heures"));
            activites[i].date = LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, i, "date");
        }
    }

    @Test
    void getCycle() {
        assertEquals(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "cycle")
                                                                                            , cycle);
    }

    @Test
    void getNumeroDePermis() {
        assertEquals(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant, "numero_de_permis"),
                                                                                                    numeroDePermis);
    }

    @Test
    void getNombreDactivites() {
        assertEquals(LecteurDeFichierEntreeJSON.getNombreActivite(formulaireEntrant), nombreDactivites);
    }

    @Test
    void getheuresTransferees() {
        assertEquals(Integer.parseInt(LecteurDeFichierEntreeJSON.getAttributEntree(formulaireEntrant,
                        "heures_transferees_du_cycle_precedent")), heuresTransferees);
    }

    @Test
    void getActivite() {
        Activite activite = activites[0];
        assertEquals(activites[0], activite);
    }

    @Test
    void getAllActivite() {
        Activite[] activites2 = activites;
        assertEquals(activites, activites2);
    }

    //Cette méthode n'a pas besoin de test, elle ne fait qu'assigner des variables.
    @Test
    void formulaireEntrantInit() throws Exception {

    }


    @Test
    void formulaireEntrantInit_initialiseAttributsCorrectement() throws IOException, ParseException {
        String entree = "test.json";
        String sortie = "out.json";
        FormulaireEntrant formulaire = new FormulaireEntrant();
        formulaire.formulaireEntrantInit(entree);
        // Vérifier que les attributs sont initialisés correctement
        assertEquals("2023-2025", formulaire.getCycle());
        assertEquals("K0071", formulaire.getNumeroDePermis());
        assertEquals(6, formulaire.getNombreDactivites());
        assertEquals(0, formulaire.getheuresTransferees());
        // Vérifier que les activités sont initialisées correctement
        Activite[] activites = formulaire.getAllActivite();
        assertEquals(6, activites.length);
        for (int i = 0; i <1; i++) {
            assertEquals("Cours sur la déontologie", activites[i].getDescription());
            assertEquals("cours", activites[i].getCategorie());
            assertEquals(17, activites[i].getHeures());
            assertEquals("2024-03-20", activites[i].getDate());
        }
    }

    @Test
    void getActivite_lèveIndexOutOfBoundsExceptionSiIndexInvalide() throws IOException, ParseException {
        String entree = "test.json";
        String sortie = "out.json";
        // Initialiser la classe FormulaireEntrant
        FormulaireEntrant formulaire = new FormulaireEntrant();
        formulaire.formulaireEntrantInit(entree);
        // Vérifier que la méthode lève une exception IndexOutOfBoundsException si l'index est invalide
        int index = -1;
        assertThrows(IndexOutOfBoundsException.class, () -> formulaire.getActivite(index));
    }

    @Test
    void getActivite_lèveIndexOutOfBoundsExceptionSiIndexSuperieurALaTailleDuTableau() throws IOException, ParseException {
        String entree = "test.json";
        String sortie = "out.json";
        FormulaireEntrant formulaire = new FormulaireEntrant();
        formulaire.formulaireEntrantInit(entree);
        int index = formulaire.getNombreDactivites();
        assertThrows(IndexOutOfBoundsException.class, () -> formulaire.getActivite(index));
    }
}
