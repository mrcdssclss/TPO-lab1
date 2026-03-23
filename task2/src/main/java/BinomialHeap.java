import java.util.*;

public class BinomialHeap {
    private BinomialNode head;
    private BinomialNode min;

    public BinomialHeap() {
        head = null;
        min = null;
    }

    public void insert(int key) {
        BinomialHeap tempHeap = new BinomialHeap();
        tempHeap.head = new BinomialNode(key);
        tempHeap.min = tempHeap.head;
        this.union(tempHeap);
    }

    private void union(BinomialHeap other) {
        head = merge(this.head, other.head);
        if (head == null) {
            min = null;
            return;
        }

        BinomialNode prev = null;
        BinomialNode curr = head;
        BinomialNode next = curr.sibling;

        min = curr;

        while (next != null) {
            if (curr.degree != next.degree ||
                    (next.sibling != null && next.sibling.degree == curr.degree)) {
                prev = curr;
                curr = next;
            } else {
                if (curr.key <= next.key) {
                    curr.sibling = next.sibling;
                    link(next, curr);
                } else {
                    if (prev == null) {
                        head = next;
                    } else {
                        prev.sibling = next;
                    }
                    link(curr, next);
                    curr = next;
                }
            }

            if (curr.key < min.key) min = curr;

            next = curr.sibling;
        }
    }

    private BinomialNode merge(BinomialNode h1, BinomialNode h2) {
        if (h1 == null) return h2;
        if (h2 == null) return h1;

        BinomialNode head;
        BinomialNode tail;

        if (h1.degree <= h2.degree) {
            head = h1;
            h1 = h1.sibling;
        } else {
            head = h2;
            h2 = h2.sibling;
        }

        tail = head;

        while (h1 != null && h2 != null) {
            if (h1.degree <= h2.degree) {
                tail.sibling = h1;
                h1 = h1.sibling;
            } else {
                tail.sibling = h2;
                h2 = h2.sibling;
            }
            tail = tail.sibling;
        }

        tail.sibling = (h1 != null) ? h1 : h2;
        return head;
    }

    private void link(BinomialNode y, BinomialNode z) {
        y.parent = z;
        y.sibling = z.child;
        z.child = y;
        z.degree++;
    }

    public int findMin() {
        if (min == null) throw new NoSuchElementException("Heap is empty");
        return min.key;
    }

    public int extractMin() {
        if (head == null) throw new NoSuchElementException("Heap is empty");

        BinomialNode prevMin = null;
        BinomialNode curr = head;
        BinomialNode prev = null;
        BinomialNode minNode = head;

        while (curr != null) {
            if (curr.key < minNode.key) {
                minNode = curr;
                prevMin = prev;
            }
            prev = curr;
            curr = curr.sibling;
        }

        if (prevMin == null) {
            head = minNode.sibling;
        } else {
            prevMin.sibling = minNode.sibling;
        }

        BinomialNode child = minNode.child;
        BinomialNode newHead = null;
        while (child != null) {
            BinomialNode next = child.sibling;
            child.sibling = newHead;
            child.parent = null;
            newHead = child;
            child = next;
        }

        BinomialHeap tempHeap = new BinomialHeap();
        tempHeap.head = newHead;
        union(tempHeap);

        min = head;
        BinomialNode iter = head;
        while (iter != null) {
            if (iter.key < min.key) min = iter;
            iter = iter.sibling;
        }

        return minNode.key;
    }
}