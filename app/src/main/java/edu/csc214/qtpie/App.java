package edu.csc214.qtpie;

/**
 * Demonstrates a cutie-specific queue and a generic ArrayList-backed queue.
 */
public class App {
    // This is a brief demonstrator for the classes. It is not meant to be
    // exhaustive. The JUnit tests for ArrayListQueue and CutieQueue provide
    // the full behavior checks. This file simply shows how to create and use
    // these two queue types.

    public static void main(String[] args) {
        System.out.println();
        System.out.println("CSC214-M14A2-QTPie Functionality Demonstrator");
        System.out.println();
        System.out.println();
        System.out.println("A demonstration of CutieQueue:");
        demonstrateCutieQueue();
        System.out.println();
        System.out.println();
        System.out.println("A demonstration of ArrayListQueue:");
        demonstrateGenericQueue();
        System.out.println();
        System.out.println("Done.");
    }

    private static void demonstrateCutieQueue() {
        CutieQueue cuties = new CutieQueue(3);

        System.out.println("  Cutie Queue");

        System.out.println("   -Enqueuing puppy.");
        cuties.enqueue(new DemoCutie("puppy", 10));

        System.out.println("   -Enqueuing kitten.");
        cuties.enqueue(new DemoCutie("kitten", 9));

        System.out.println("   -Enqueuing otter.");
        cuties.enqueue(new DemoCutie("otter", 8));

        System.out.println("   -Attempting to enqueue extra red panda.");
        cuties.enqueue(new DemoCutie("extra red panda", 10));

        System.out.println("   -Size after enqueues: " + cuties.size());
        System.out.println("   -Dequeue: " + cuties.dequeue().description());
        System.out.println("   -Dequeue: " + cuties.dequeue().description());
        System.out.println("   -Size after dequeues: " + cuties.size());
    }

    private static void demonstrateGenericQueue() {
        ArrayListQueue<String> tasks = new ArrayListQueue<>(3);

        System.out.println("  Generic Queue");

        System.out.println("   -Enqueuing wash.");
        tasks.enqueue("wash");

        System.out.println("   -Enqueuing dry.");
        tasks.enqueue("dry");

        System.out.println("   -Enqueuing put away.");
        tasks.enqueue("put away");

        System.out.println("   -Size before clear: " + tasks.size());

        System.out.println("   -Clearing the queue.");
        tasks.clear();

        System.out.println("   -Size after clear: " + tasks.size());

        System.out.println("   -Enqueuing reuse after clear.");
        tasks.enqueue("reuse after clear");

        System.out.println("   -Dequeue after reuse: " + tasks.dequeue());
    }

    private record DemoCutie(String description, Integer cutenessRating) implements Cutie {
    }
}
