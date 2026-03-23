package commands;

import model.Feeling;
import model.Person;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FeelTest {

    @Test
    void testFeelOutput() {
        Person person = new Person("вы", Feeling.SHOCK);
        Person other = new Person("маша", Feeling.SAME);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        new Feel(person, other).execute();

        assertTrue(output.toString().contains("шокированно"));
        assertTrue(output.toString().contains("маша"));
        assertTrue(output.toString().contains("чувствовать"));

    }
}
