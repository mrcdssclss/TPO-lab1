import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArccosTest {

    private static final double EPS = 1e-6;
    @Test()
    void boundaryTest(){
        assertEquals(0.0, Trigonometry.arccos(1.0, 10),EPS);
        assertEquals(Math.PI, Trigonometry.arccos(-1.0, 10),EPS);
        assertEquals(Math.PI /2, Trigonometry.arccos(0.0, 10),EPS);
    }

    @Test
    void normalTest(){
        assertEquals(Math.acos(0.5), Trigonometry.arccos(0.5, 10),EPS);
        assertEquals(Math.acos(-0.5), Trigonometry.arccos(-0.5, 10),EPS);
    }

    @Test
    void nearBoundaryTest(){
        assertEquals(Math.acos(0.99), Trigonometry.arccos(0.99, 200), 1e-3);
        assertEquals(Math.acos(-0.99), Trigonometry.arccos(-0.99, 200), 1e-3);
    }

    @Test
    void incorrectTest(){
        assertThrows(IllegalArgumentException.class, () -> Trigonometry.arccos(1.1, 10));
        assertThrows(IllegalArgumentException.class, () -> Trigonometry.arccos(-1.1, 10));
        assertThrows(IllegalArgumentException.class, () -> Trigonometry.arccos(0.5, 0));
        assertThrows(IllegalArgumentException.class, () -> Trigonometry.arccos(0.5, -5));
    }
}
