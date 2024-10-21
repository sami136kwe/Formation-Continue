import org.json.simple.parser.ParseException;
import java.io.IOException;

public class Formulaire {

    public ParseurJSON parseur;

    public void FormulaireInit(String entree, String sortie) throws IOException, ParseException {
        this.parseur = new ParseurJSON();
        this.parseur.initializeJSON(entree, sortie);
    }
}
