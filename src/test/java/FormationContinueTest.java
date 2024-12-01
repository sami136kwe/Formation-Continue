import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.IOException;
import org.json.simple.parser.ParseException;

public class FormationContinueTest {


        private static class MockExitManager extends ExitManager {
            private int status = -1;

            public MockExitManager() {
                super(status -> {});
            }

            @Override
            public void terminate(int status) {
                this.status = status;
            }

            public int getStatus() {
                return status;
            }
        }

        @Test
        public void testInvalidArguments() {
            ByteArrayOutputStream outContent = new ByteArrayOutputStream();
            PrintStream originalOut = System.out;
            System.setOut(new PrintStream(outContent));
            MockExitManager mockExitManager = new MockExitManager();
            FormationContinue formationContinue = new FormationContinue(mockExitManager);

            try {
                String[] args = {};
                formationContinue.run(args);
                System.out.flush();
                assertTrue(outContent.toString().trim().contains("Les arguments entrée sont invalides. Veuillez spécifier un fichier entrant et un fichier sortant."));
                assertEquals(1, mockExitManager.getStatus(), "Exit status should be 1");
            } catch (Exception e) {
                fail("Exception should not be thrown");
            } finally {
                System.setOut(originalOut);
            }
        }


    @Test
    public void testValidArguments() {
        String[] args = {"src/main/Ressources/input.json", "src/main/Ressources/output.json"};
        try {
            FormationContinue.main(args);
        } catch (IOException | ParseException e) {
            fail("IOException or ParseException should not be thrown");
        } catch (Exception e) {
            fail("Unexpected exception: " + e.getMessage());
        }
    }
}