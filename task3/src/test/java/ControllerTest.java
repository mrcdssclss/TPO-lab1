import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ControllerTest {
    @Test
    void testControllerExecutesAllCommands() {

        Controller controller = new Controller();

        controller.addCommand(() -> System.out.print("A"));
        controller.addCommand(() -> System.out.print("B"));
        controller.addCommand(() -> System.out.print("C"));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        controller.execute();
        assertEquals("ABC", output.toString());
    }

}
