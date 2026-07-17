package edu.csc214.qtpie;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CutieQueueTest {
    @Test
    @Order(1)
    @Tag("Z")
    void zeroNewCutieQueueStartsEmpty() {
        CutieQueue queue = new CutieQueue();

        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
    }

    @Test
    @Order(2)
    @Tag("O")
    void oneCutieCanBeDequeued() {
        CutieQueue queue = new CutieQueue();
        Cutie puppy = new TestCutie("puppy", 10);

        queue.enqueue(puppy);

        assertSame(puppy, queue.dequeue());
        assertEquals(0, queue.size());
    }

    @Test
    @Order(3)
    @Tag("M")
    void manyCutiesDequeueInFirstInFirstOutOrder() {
        CutieQueue queue = new CutieQueue(3);
        Cutie puppy = new TestCutie("puppy", 10);
        Cutie kitten = new TestCutie("kitten", 9);
        Cutie otter = new TestCutie("otter", 8);

        queue.enqueue(puppy);
        queue.enqueue(kitten);
        queue.enqueue(otter);

        assertSame(puppy, queue.dequeue());
        assertSame(kitten, queue.dequeue());
        assertSame(otter, queue.dequeue());
    }

    @Test
    @Order(4)
    @Tag("B")
    void boundaryCutieQueueUsesRequestedCapacity() {
        CutieQueue queue = new CutieQueue(2);

        queue.enqueue(new TestCutie("puppy", 10));
        queue.enqueue(new TestCutie("kitten", 9));
        queue.enqueue(new TestCutie("extra otter", 8));

        assertEquals(2, queue.size());
        assertTrue(queue.isFull());
    }

    @Test
    @Order(5)
    @Tag("I")
    void interfaceCutieQueueExtendsArrayListQueueOfCutie() {
        ArrayListQueue<Cutie> queue = new CutieQueue(2);
        Cutie puppy = new TestCutie("puppy", 10);

        queue.enqueue(puppy);

        assertSame(puppy, queue.dequeue());
    }

    @Test
    @Order(6)
    @Tag("I")
    void interfaceClearWorksThroughCutieQueue() {
        CutieQueue queue = new CutieQueue(2);

        queue.enqueue(new TestCutie("puppy", 10));
        queue.enqueue(new TestCutie("kitten", 9));
        queue.clear();

        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
    }

    // Creating a quick concrete class that implements the necessary methods.
    // Basically a fake Cutie object. It seems a bit like cheating, but it 
    // serves the purpose of the testing.
    
    private record TestCutie(String description, Integer cutenessRating) implements Cutie {
    }
}
