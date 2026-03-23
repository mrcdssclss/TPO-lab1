package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PersonTest {
    @Test
    void testPersonCreation() {
        Person person = new Person("вы", Feeling.HAPPY);

        assertEquals("вы", person.getName());
        assertEquals(Feeling.HAPPY, person.getFeeling());
    }

    @Test
    void testDescription() {
        Person person = new Person("вы", Feeling.LAZY);

        String desc = person.description(Feeling.LAZY);
        assertNotNull(desc);
    }
}
