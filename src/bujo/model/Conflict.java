package bujo.model;

/**
 * Defines behavior for schedule items that can check for time conflicts with another item.
 * 
 * @author Avani
 */
public interface Conflict {

    /**
     * Checks if this schedule item overlaps in date and time with another ScheduleItem.
     *
     * @param other the other schedule item to compare against
     * @throws ConflictException if the two items occur on the same date and their times overlap
     */
    void checkConflict(ScheduleItem other) throws ConflictException;
}
