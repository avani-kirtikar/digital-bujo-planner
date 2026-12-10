package bujo.util;

import java.util.NoSuchElementException;

/**
 * Custom generic First-In, First-Out (FIFO) Queue backed by CustomLinkedList.
 * Used in the Digital BuJo to step through planned workout exercises in order.
 * 
 * @param <E> the generic type of elements in this queue
 * @author Avani
 */
public class CustomQueue<E> {

    /** Underlying linked list storing queued items from front to back. */
    private CustomLinkedList<E> list;

    /**
     * Constructs an empty CustomQueue.
     */
    public CustomQueue() {
        this.list = new CustomLinkedList<>();
    }

    /**
     * Adds an element to the back of the queue.
     *
     * @param element the element to enqueue
     * @throws IllegalArgumentException if element is null
     */
    public void enqueue(E element) {
        list.add(element);
    }

    /**
     * Removes and returns the element at the front of the queue.
     *
     * @return the front element
     * @throws NoSuchElementException if the queue is empty
     */
    public E dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot dequeue from an empty queue.");
        }
        return list.remove(0);
    }

    /**
     * Returns (without removing) the element at the front of the queue.
     *
     * @return the front element
     * @throws NoSuchElementException if the queue is empty
     */
    public E peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot peek into an empty queue.");
        }
        return list.get(0);
    }

    /**
     * Returns the number of elements currently waiting in the queue.
     * @return queue size
     */
    public int size() {
        return list.size();
    }

    /**
     * Returns true if the queue has no elements.
     * @return true if empty
     */
    public boolean isEmpty() {
        return list.isEmpty();
    }
}
