package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpeedTest {

    @Test
    void testInitialSpeed() {
        Speed speed = new Speed(SpeedAmount.FOURTH);
        assertEquals(SpeedAmount.FOURTH, speed.getSpeed());
    }

    @Test
    void testSetSpeed() {
        Speed speed = new Speed(SpeedAmount.FOURTH);
        speed.setSpeed(SpeedAmount.FIRST);

        assertEquals(SpeedAmount.FIRST, speed.getSpeed());
    }
}
