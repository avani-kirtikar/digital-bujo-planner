package bujo.model;

import java.util.Objects;

/**
 * Represents a daily habit or personal task in the Digital BuJo,
 * tracking category, daily completion status, and current streak count.
 * 
 * @author Avani
 */
public class Habit {

    /** Name of the habit or personal task (e.g., "Drink 64oz Water"). */
    private String name;
    /** Category tag (e.g., "Wellness", "Personal", "Mindfulness"). */
    private String category;
    /** Whether the habit has been checked off for today. */
    private boolean completedToday;
    /** Number of consecutive days this habit has been completed. */
    private int streakCount;

    /**
     * Constructs a new Habit starting with 0 streak and incomplete status.
     *
     * @param name     name of the habit (cannot be null or blank)
     * @param category category label (defaults to "General" if null or blank)
     * @throws IllegalArgumentException if name is null or blank
     */
    public Habit(String name, String category) {
        setName(name);
        setCategory(category);
        this.completedToday = false;
        this.streakCount = 0;
    }

    /**
     * Constructs a Habit with saved state (used when loading from a CSV file).
     *
     * @param name           name of the habit
     * @param category       category label
     * @param completedToday whether completed today
     * @param streakCount    current streak count (must be >= 0)
     * @throws IllegalArgumentException if name is invalid or streakCount < 0
     */
    public Habit(String name, String category, boolean completedToday, int streakCount) {
        setName(name);
        setCategory(category);
        if (streakCount < 0) {
            throw new IllegalArgumentException("Streak count cannot be negative.");
        }
        this.completedToday = completedToday;
        this.streakCount = streakCount;
    }

    /**
     * Returns the habit name.
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the habit name.
     *
     * @param name the name to set
     * @throws IllegalArgumentException if null or blank
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Habit name cannot be null or empty.");
        }
        this.name = name.trim();
    }

    /**
     * Returns the habit category.
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the habit category, defaulting to "General" if blank.
     * @param category the category to set
     */
    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            this.category = "General";
        } else {
            this.category = category.trim();
        }
    }

    /**
     * Returns whether the habit is completed today.
     * @return true if completed today
     */
    public boolean isCompletedToday() {
        return completedToday;
    }

    /**
     * Returns the current streak count.
     * @return the streakCount
     */
    public int getStreakCount() {
        return streakCount;
    }

    /**
     * Checks off the habit for today and increments the streak if it wasn't already checked.
     */
    public void markComplete() {
        if (!completedToday) {
            completedToday = true;
            streakCount++;
        }
    }

    /**
     * Unchecks the habit for today and decrements the streak if greater than 0.
     */
    public void undoComplete() {
        if (completedToday) {
            completedToday = false;
            if (streakCount > 0) {
                streakCount--;
            }
        }
    }

    /**
     * Resets daily completion status for a brand-new day.
     * If the habit was NOT completed yesterday, resets streakCount to 0.
     */
    public void startNewDay() {
        if (!completedToday) {
            streakCount = 0;
        }
        completedToday = false;
    }

    @Override
    public String toString() {
        return "HABIT," + name + "," + category + "," + completedToday + "," + streakCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(category, completedToday, name, streakCount);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Habit other = (Habit) obj;
        return Objects.equals(category, other.category) && completedToday == other.completedToday
                && Objects.equals(name, other.name) && streakCount == other.streakCount;
    }
}
