package edu.csc214.qtpie;

import java.util.ArrayList;
import java.util.Objects;

/**
 * Represents a bounded, ArrayList-backed queue.
 *
 * <p>The queue stores values in first-in-first-out order. It supports enqueue,
 * dequeue, size, and clear operations while enforcing a fixed capacity.</p>
 *
 * @param <T> the type of item stored in the queue
 */
public class ArrayListQueue<T> {
    private final ArrayList<T> items;
    private final int capacity;

    public ArrayListQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1.");
        }

        this.capacity = capacity;
        this.items = new ArrayList<>(capacity);
    }

    public void enqueue(T item) {
        Objects.requireNonNull(item, "Item cannot be null.");

        if (items.size() == capacity) {
            System.out.println("Queue is full. Item was not added.");
            return;
        }

        items.add(item);
    }

    public T dequeue() {
        if (items.isEmpty()) {
            return null;
        }

        return items.remove(0);
    }

    public int size() {
        return items.size();
    }

    public int capacity() {
        return capacity;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public boolean isFull() {
        return items.size() == capacity;
    }

    public void clear() {
        items.clear();
    }
}
