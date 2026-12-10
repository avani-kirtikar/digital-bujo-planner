package bujo.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Abstract base class representing any time-blocked entry in the Digital BuJo
 * (such as an imported Google Calendar event or a planned Study Block).
 * 
 * @author Avani
 */
public abstract class ScheduleItem implements Conflict {

    /** Earliest valid time in 24-hour military format (0000 = midnight). */
    public static final int MIN_TIME = 0;
    /** Latest valid time in 24-hour military format (2359 = 11:59 PM). */
    public static final int MAX_TIME = 2359;

    /** Title or name of the scheduled item. */
    private String title;
    /** Calendar date of the item (YYYY-MM-DD). */
    private LocalDate date;
    /** Start time in 24-hour HHMM format (e.g., 930 for 9:30 AM, 1415 for 2:15 PM). */
    private int startTime;
    /** End time in 24-hour HHMM format. */
    private int endTime;

    /**
     * Constructs a ScheduleItem with validated title, date, start time, and end time.
     *
     * @param title     the item title
     * @param date      the calendar date
     * @param startTime start time in HHMM format
     * @param endTime   end time in HHMM format
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public ScheduleItem(String title, LocalDate date, int startTime, int endTime) {
        setTitle(title);
        setDate(date);
        setTime(startTime, endTime);
    }

    /**
     * Returns the item title.
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title after ensuring it is not null or blank.
     *
     * @param title the title to set
     * @throws IllegalArgumentException if title is null or empty
     */
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty.");
        }
        this.title = title.trim();
    }

    /**
     * Returns the calendar date.
     * @return the date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Sets the calendar date.
     *
     * @param date the LocalDate to set
     * @throws IllegalArgumentException if date is null
     */
    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null.");
        }
        this.date = date;
    }

    /**
     * Returns the start time in HHMM format.
     * @return the startTime
     */
    public int getStartTime() {
        return startTime;
    }

    /**
     * Returns the end time in HHMM format.
     * @return the endTime
     */
    public int getEndTime() {
        return endTime;
    }

    /**
     * Validates and sets both start and end times together.
     *
     * @param startTime start time in HHMM format
     * @param endTime   end time in HHMM format
     * @throws IllegalArgumentException if either time is invalid or endTime <= startTime
     */
    public void setTime(int startTime, int endTime) {
        if (!isValidMilitaryTime(startTime) || !isValidMilitaryTime(endTime)) {
            throw new IllegalArgumentException("Invalid military time.");
        }
        if (endTime <= startTime) {
            throw new IllegalArgumentException("End time must be after start time.");
        }
        this.startTime = startTime;
        this.endTime = endTime;
    }

    /**
     * Checks if an integer represents a valid 24-hour clock time (minutes 00-59).
     */
    private boolean isValidMilitaryTime(int time) {
        if (time < MIN_TIME || time > MAX_TIME) {
            return false;
        }
        int minutes = time % 100;
        return minutes < 60;
    }

    /**
     * Checks whether this ScheduleItem conflicts with another ScheduleItem.
     * Back-to-back items (e.g., 1000-1100 and 1100-1200) do NOT conflict.
     *
     * @param other the other item to compare against
     * @throws ConflictException if both items are on the same date and overlap in time
     */
    @Override
    public void checkConflict(ScheduleItem other) throws ConflictException {
        if (other == null) {
            return;
        }
        if (this.date.equals(other.date)) {
            // Overlap occurs if this starts before other ends AND this ends after other starts
            if (this.startTime < other.endTime && this.endTime > other.startTime) {
                throw new ConflictException("Schedule conflict with: " + other.getTitle());
            }
        }
    }

    /**
     * Abstract method forcing subclasses to provide their own short summary display array
     * (used later for UI tables).
     *
     * @return a String array summarizing the item
     */
    public abstract String[] getShortDisplayArray();

    @Override
    public int hashCode() {
        return Objects.hash(date, endTime, startTime, title);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScheduleItem other = (ScheduleItem) obj;
        return Objects.equals(date, other.date) && endTime == other.endTime
                && startTime == other.startTime && Objects.equals(title, other.title);
    }
}
