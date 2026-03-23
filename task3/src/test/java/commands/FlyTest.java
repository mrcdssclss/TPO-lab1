package commands;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FlyTest {

    @Test
    void flyTest(){
        List<String> object = new ArrayList<>();
        object.add("a");
        object.add("b");

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        new Fly(object).execute();

        assertTrue(outputStream.toString().contains("a"));
        assertTrue(outputStream.toString().contains("вылетают"));

    }
}
