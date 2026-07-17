package edu.csc214.qtpie;

/**
 * Represents a bounded queue specifically for {@link Cutie} objects.
 *
 * <p>This class keeps the cutie-focused assignment interface while reusing the
 * generic ArrayList-backed queue implementation.</p>
 */
public class CutieQueue extends ArrayListQueue<Cutie> {
    // I am basically using the exact same architecture here that I used for M14A1
    // just implementing a queue data structure instead of a stack.
    
    private static final int DEFAULT_CAPACITY = 10;

    public CutieQueue() {
        super(DEFAULT_CAPACITY);
    }

    public CutieQueue(int capacity) {
        super(capacity);
    }
}
