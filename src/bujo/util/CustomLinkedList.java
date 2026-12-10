package bujo.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Custom generic singly-linked list built from scratch (no java.util.LinkedList used).
 * Implements Iterable so it can be traversed cleanly with Java's enhanced for-each loop.
 * 
 * @param <E> the generic type of elements stored in this list
 * @author Avani
 */
public class CustomLinkedList<E> implements Iterable<E> {

    /**
     * Private inner Node class holding one element and a pointer to the next Node.
     */
    private class ListNode {
        /** Data stored in this node. */
        private E data;
        /** Reference to the next node in the chain (null if at the tail). */
        private ListNode next;

        /**
         * Constructs a ListNode pointing to the given next node.
         */
        public ListNode(E data, ListNode next) {
            this.data = data;
            this.next = next;
        }
    }

    /** Reference to the first node in the linked list (null when empty). */
    private ListNode front;
    /** Number of elements currently in the list. */
    private int size;

    /**
     * Constructs an empty CustomLinkedList.
     */
    public CustomLinkedList() {
        this.front = null;
        this.size = 0;
    }

    /**
     * Appends a non-null element to the end of the linked list.
     *
     * @param element the element to add
     * @throws IllegalArgumentException if element is null
     */
    public void add(E element) {
        add(size, element);
    }

    /**
     * Inserts a non-null element at the specified 0-based index.
     *
     * @param index   position to insert (0 <= index <= size)
     * @param element element to insert
     * @throws IllegalArgumentException  if element is null
     * @throws IndexOutOfBoundsException if index < 0 or index > size
     */
    public void add(int index, E element) {
        if (element == null) {
            throw new IllegalArgumentException("Cannot add null element to list.");
        }
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }

        if (index == 0) {
            front = new ListNode(element, front);
        } else {
            ListNode current = front;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            current.next = new ListNode(element, current.next);
        }
        size++;
    }

    /**
     * Returns the element at the specified index without removing it.
     *
     * @param index 0-based index
     * @return the element at index
     * @throws IndexOutOfBoundsException if index < 0 or index >= size
     */
    public E get(int index) {
        checkIndex(index);
        ListNode current = front;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Removes and returns the element at the specified index.
     *
     * @param index 0-based index to remove
     * @return the removed element
     * @throws IndexOutOfBoundsException if index < 0 or index >= size
     */
    public E remove(int index) {
        checkIndex(index);
        E removedData;

        if (index == 0) {
            removedData = front.data;
            front = front.next;
        } else {
            ListNode current = front;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            removedData = current.next.data;
            current.next = current.next.next;
        }
        size--;
        return removedData;
    }

    /**
     * Checks whether this list contains an element equal to the target.
     *
     * @param element the element to look for
     * @return true if found, false otherwise
     */
    public boolean contains(E element) {
        if (element == null) {
            return false;
        }
        ListNode current = front;
        while (current != null) {
            if (current.data.equals(element)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Returns the number of elements in the list.
     * @return current size
     */
    public int size() {
        return size;
    }

    /**
     * Returns true if the list contains no elements.
     * @return true if size == 0
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Validates that index is within [0, size - 1].
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }
    }

    /**
     * Returns a custom Iterator over the elements in this list from front to back.
     */
    @Override
    public Iterator<E> iterator() {
        return new LinkedListIterator();
    }

    /**
     * Inner Iterator class enabling enhanced for-each loops over CustomLinkedList.
     */
    private class LinkedListIterator implements Iterator<E> {
        /** Next node to visit during iteration. */
        private ListNode nextNode;

        public LinkedListIterator() {
            this.nextNode = front;
        }

        @Override
        public boolean hasNext() {
            return nextNode != null;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements in list.");
            }
            E data = nextNode.data;
            nextNode = nextNode.next;
            return data;
        }
    }
}
