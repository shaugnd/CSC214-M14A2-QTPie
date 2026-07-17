package edu.csc214.qtpie;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ArrayListQueueTest {
    @Test
    @Order(1)
    @Tag("Z")
    void zeroNewQueueHasSizeZeroAndReturnsNullOnDequeue() {
        ArrayListQueue<String> queue = new ArrayListQueue<>(3);

        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
        assertNull(queue.dequeue());
    }

    @Test
    @Order(2)
    @Tag("O")
    void oneEnqueuedItemCanBeDequeued() {
        ArrayListQueue<String> queue = new ArrayListQueue<>(3);

        queue.enqueue("first");

        assertEquals(1, queue.size());
        assertEquals("first", queue.dequeue());
        assertEquals(0, queue.size());
    }

    @Test
    @Order(3)
    @Tag("M")
    void manyItemsDequeueInFirstInFirstOutOrder() {
        ArrayListQueue<String> queue = new ArrayListQueue<>(3);

        queue.enqueue("first");
        queue.enqueue("second");
        queue.enqueue("third");

        assertEquals("first", queue.dequeue());
        assertEquals("second", queue.dequeue());
        assertEquals("third", queue.dequeue());
    }

    @Test
    @Order(4)
    @Tag("B")
    void boundaryFullQueueDoesNotAcceptExtraItem() {
        ArrayListQueue<String> queue = new ArrayListQueue<>(2);

        queue.enqueue("first");
        queue.enqueue("second");
        queue.enqueue("third");

        assertTrue(queue.isFull());
        assertEquals(2, queue.size());
        assertEquals("first", queue.dequeue());
        assertEquals("second", queue.dequeue());
    }

    @Test
    @Order(5)
    @Tag("B")
    void boundaryCapacityMustBeAtLeastOne() {
        assertThrows(IllegalArgumentException.class, () -> new ArrayListQueue<String>(0));
    }

    @Test
    @Order(6)
    @Tag("I")
    void interfaceGenericQueueWorksWithIntegers() {
        ArrayListQueue<Integer> queue = new ArrayListQueue<>(2);

        queue.enqueue(10);
        queue.enqueue(20);

        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
    }

    @Test
    @Order(7)
    @Tag("I")
    void interfaceClearRemovesAllItemsAndAllowsReuse() {
        ArrayListQueue<String> queue = new ArrayListQueue<>(2);

        queue.enqueue("first");
        queue.enqueue("second");
        queue.clear();

        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
        assertNull(queue.dequeue());

        queue.enqueue("after clear");

        assertEquals("after clear", queue.dequeue());
    }

    @Test
    @Order(8)
    @Tag("E")
    void exceptionNullItemsAreRejected() {
        ArrayListQueue<String> queue = new ArrayListQueue<>(2);

        assertThrows(NullPointerException.class, () -> queue.enqueue(null));
    }
}
