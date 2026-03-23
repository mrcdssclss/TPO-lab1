import java.util.NoSuchElementException;

public class App {
    public static void main(String[] args) {
        BinomialHeap heap = new BinomialHeap();

        heap.insert(10);
        heap.insert(6);
        heap.insert(1);

        System.out.println("min:" + heap.findMin());

        int min = heap.extractMin();
        System.out.println("извлеченный минимум: " + min );
        System.out.println("new min: " + heap.findMin());
        System.out.println("извлечение: " + heap.extractMin());
        System.out.println("извлечение: " + heap.extractMin());
        try {
            heap.findMin();
        } catch (NoSuchElementException e) {
            System.out.println("куча пуста ");
        }
    }
}
