package bujo.util;

import bujo.model.HomeworkTask;

/**
 * Custom array-backed sorted list for HomeworkTask items (no java.util.ArrayList used).
 * Automatically maintains chronological due-date order via HomeworkTask.compareTo()
 * and dynamically doubles its underlying array capacity when full.
 * 
 * @author Avani
 */
public class SortedHomeworkList {

    /** Initial capacity of the underlying array. */
    private static final int INIT_CAPACITY = 10;

    /** Raw Java array storing HomeworkTask elements. */
    private HomeworkTask[] list;
    /** Number of active elements currently stored in the list. */
    private int size;

    /**
     * Constructs an empty SortedHomeworkList with default initial capacity.
     */
    public SortedHomeworkList() {
        this.list = new HomeworkTask[INIT_CAPACITY];
        this.size = 0;
    }

    /**
     * Inserts a HomeworkTask into its exact sorted position (by due date, then priority).
     * Rejects null elements and duplicate tasks.
     *
     * @param task the HomeworkTask to add
     * @throws IllegalArgumentException if task is null or already exists in the list
     */
    public void add(HomeworkTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Cannot add null homework task.");
        }
        if (contains(task)) {
            throw new IllegalArgumentException("Duplicate homework task.");
        }

        // Grow internal array if full
        if (size == list.length) {
            growArray();
        }

        // Find the sorted insertion index using compareTo()
        int insertIdx = 0;
        while (insertIdx < size && list[insertIdx].compareTo(task) < 0) {
            insertIdx++;
        }

        // Shift existing elements one slot to the right to make room
        for (int i = size; i > insertIdx; i--) {
            list[i] = list[i - 1];
        }

        list[insertIdx] = task;
        size++;
    }

    /**
     * Removes and returns the HomeworkTask at the given index, shifting remaining items left.
     *
     * @param index 0-based index to remove
     * @return the removed HomeworkTask
     * @throws IndexOutOfBoundsException if index < 0 or index >= size
     */
    public HomeworkTask remove(int index) {
        checkIndex(index);
        HomeworkTask removed = list[index];

        // Shift elements left to close the gap
        for (int i = index; i < size - 1; i++) {
            list[i] = list[i + 1];
        }

        // Clear the trailing reference so Java's garbage collector can reclaim memory
        list[size - 1] = null;
        size--;
        return removed;
    }

    /**
     * Returns the HomeworkTask at the specified index without removing it.
     *
     * @param index 0-based index
     * @return the HomeworkTask at index
     * @throws IndexOutOfBoundsException if index < 0 or index >= size
     */
    public HomeworkTask get(int index) {
        checkIndex(index);
        return list[index];
    }

    /**
     * Checks whether the list already contains an equal HomeworkTask.
     *
     * @param task the task to search for
     * @return true if found, false otherwise
     */
    public boolean contains(HomeworkTask task) {
        if (task == null) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (list[i].equals(task)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the number of tasks currently in the list.
     * @return current size
     */
    public int size() {
        return size;
    }

    /**
     * Returns true if the list has no tasks.
     * @return true if size == 0
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Doubles the capacity of the underlying array when full.
     */
    private void growArray() {
        HomeworkTask[] expanded = new HomeworkTask[list.length * 2];
        for (int i = 0; i < size; i++) {
            expanded[i] = list[i];
        }
        list = expanded;
    }

    /**
     * Validates that an index is within [0, size - 1].
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + size);
        }
    }
}
