package commands;

import model.Car;
import model.Feeling;
import model.Person;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RideTest {
    @Test
    void testRideOutput() {
        Person person = new Person("вы", Feeling.LAZY);
        Car car = new Car("машины");

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        new Ride(person, car).execute();

        assertTrue(output.toString().contains("вы"));
    }
}
