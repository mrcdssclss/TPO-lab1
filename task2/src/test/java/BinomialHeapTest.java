import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BinomialHeapTest {
    private BinomialHeap heap;

    @BeforeEach
    public void setUp(){
        heap = new BinomialHeap();
    }

    @Test
    void insertAndFindMinTest(){
        heap.insert(5);
        assertEquals(5, heap.findMin());

        heap.insert(2);
        assertEquals(2, heap.findMin());

        heap.insert(3);
        assertEquals(2, heap.findMin());
    }

    @Test
    void extractMin(){
        heap.insert(5);
        heap.insert(2);
        heap.insert(3);
        assertEquals(2, heap.extractMin());
        assertEquals(3, heap.extractMin());
        assertEquals(5, heap.extractMin());

        assertThrows(NoSuchElementException.class, () -> heap.extractMin());
    }

    @Test
    void insertTest(){
        heap.insert(5);
        heap.insert(2);
        heap.insert(3);

        assertEquals(2, heap.findMin());
        assertEquals(2, heap.extractMin());
        assertEquals(3, heap.findMin());
        assertEquals(3, heap.extractMin());
        assertEquals(5, heap.findMin());
        assertEquals(5, heap.extractMin());
    }
}
