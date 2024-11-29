import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

class ExitManagerTest {

    @Test
    void testTerminateWithMockExitHandler() {
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager exitManager = new ExitManager(mockExitHandler);
        exitManager.terminate(1);
        verify(mockExitHandler, times(1)).exit(1);
    }

    @Test
    void testDefaultTerminate() {
        ExitManager.ExitHandler mockExitHandler = mock(ExitManager.ExitHandler.class);
        ExitManager exitManager = new ExitManager(mockExitHandler);
        exitManager.terminate(0);
        verify(mockExitHandler, times(1)).exit(0);
    }
}
