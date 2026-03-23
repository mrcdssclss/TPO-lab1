package commands;

import model.Speed;
import model.SpeedAmount;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ChangeTest {
    @Test
    void testChangeSpeed() {
        Speed speed = new Speed(SpeedAmount.FOURTH);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        new Change(speed).execute();

        assertEquals(SpeedAmount.FIRST, speed.getSpeed());
    }
}
