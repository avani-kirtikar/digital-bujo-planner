package bujo.model;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a planned workout routine for a specific day of the week,
 * containing an ordered list of Exercise movements and completion tracking.
 * 
 * @author Avani
 */
public class WorkoutSession {

    /** Day of the week this workout is scheduled (MONDAY through SUNDAY). */
    private DayOfWeek dayOfWeek;
    /** Title or focus of the workout (e.g., "Upper Body Push" or "Pilates & Mobility"). */
    private String sessionTitle;
    /** Ordered list of exercises in this workout session. */
    private List<Exercise> exercises;
    /** Whether this workout has been completed for the week. */
    private boolean completed;

    /**
     * Constructs an empty WorkoutSession for a given day and focus title.
     *
     * @param dayOfWeek    day of the week (cannot be null)
     * @param sessionTitle workout focus title (cannot be null or blank)
     * @throws IllegalArgumentException if dayOfWeek or sessionTitle is invalid
     */
    public WorkoutSession(DayOfWeek dayOfWeek, String sessionTitle) {
        setDayOfWeek(dayOfWeek);
        setSessionTitle(sessionTitle);
        this.exercises = new ArrayList<>();
        this.completed = false;
    }

    /**
     * Returns the scheduled DayOfWeek.
     * @return the dayOfWeek
     */
    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    /**
     * Sets the day of the week.
     * @param dayOfWeek the day to set
     * @throws IllegalArgumentException if null
     */
    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        if (dayOfWeek == null) {
            throw new IllegalArgumentException("Day of week cannot be null.");
        }
        this.dayOfWeek = dayOfWeek;
    }

    /**
     * Returns the workout session title.
     * @return the sessionTitle
     */
    public String getSessionTitle() {
        return sessionTitle;
    }

    /**
     * Sets the workout session title.
     * @param sessionTitle the title to set
     * @throws IllegalArgumentException if null or blank
     */
    public void setSessionTitle(String sessionTitle) {
        if (sessionTitle == null || sessionTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Session title cannot be null or empty.");
        }
        this.sessionTitle = sessionTitle.trim();
    }

    /**
     * Adds an Exercise to the end of this workout routine.
     *
     * @param exercise the Exercise to add
     * @throws IllegalArgumentException if exercise is null
     */
    public void addExercise(Exercise exercise) {
        if (exercise == null) {
            throw new IllegalArgumentException("Cannot add null exercise.");
        }
        exercises.add(exercise);
    }

    /**
     * Removes an Exercise at the specified index.
     *
     * @param index 0-based index of the exercise to remove
     * @return the removed Exercise
     * @throws IndexOutOfBoundsException if index is out of range
     */
    public Exercise removeExercise(int index) {
        return exercises.remove(index);
    }

    /**
     * Returns a defensive copy of the exercises list so external code
     * cannot bypass validation rules.
     *
     * @return a new List containing the exercises in order
     */
    public List<Exercise> getExercises() {
        return new ArrayList<>(exercises);
    }

    /**
     * Returns the total number of exercises in this workout.
     * @return exercise count
     */
    public int getExerciseCount() {
        return exercises.size();
    }

    /**
     * Calculates total logged minutes across all exercises in this session.
     * @return total duration in minutes
     */
    public int getTotalDurationMinutes() {
        int total = 0;
        for (Exercise ex : exercises) {
            total += ex.getDurationMinutes();
        }
        return total;
    }

    /**
     * Returns whether this workout session is marked completed.
     * @return true if completed
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Sets completion status for this workout session.
     * @param completed true if completed, false otherwise
     */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return "WORKOUT," + dayOfWeek + "," + sessionTitle + "," + completed + "," + exercises.size();
    }

    @Override
    public int hashCode() {
        return Objects.hash(completed, dayOfWeek, exercises, sessionTitle);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        WorkoutSession other = (WorkoutSession) obj;
        return completed == other.completed && dayOfWeek == other.dayOfWeek
                && Objects.equals(exercises, other.exercises)
                && Objects.equals(sessionTitle, other.sessionTitle);
    }
}
