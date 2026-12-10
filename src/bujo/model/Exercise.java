package bujo.model;

import java.util.Objects;

/**
 * Represents a single exercise or movement within a WorkoutSession,
 * supporting strength metrics (sets, reps, weight) and duration/notes.
 * 
 * @author Avani
 */
public class Exercise {

    /** Name of the exercise (e.g., "Romanian Deadlift" or "Indoor Cycling"). */
    private String name;
    /** Number of sets (must be >= 1). */
    private int sets;
    /** Number of repetitions per set (must be >= 1). */
    private int reps;
    /** Weight in pounds (0.0 for bodyweight or cardio). */
    private double weightLbs;
    /** Duration in minutes (0 if tracked strictly by sets/reps). */
    private int durationMinutes;
    /** Optional form cues or workout notes. */
    private String notes;

    /**
     * Constructs a detailed Exercise entry.
     *
     * @param name            exercise name (cannot be null or blank)
     * @param sets            number of sets (>= 1)
     * @param reps            number of reps (>= 1)
     * @param weightLbs       weight in lbs (>= 0.0)
     * @param durationMinutes duration in minutes (>= 0)
     * @param notes           optional notes (defaults to "" if null)
     * @throws IllegalArgumentException if any numeric bound or name is invalid
     */
    public Exercise(String name, int sets, int reps, double weightLbs, int durationMinutes, String notes) {
        setName(name);
        setSets(sets);
        setReps(reps);
        setWeightLbs(weightLbs);
        setDurationMinutes(durationMinutes);
        setNotes(notes);
    }

    /**
     * Returns the exercise name.
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the exercise name.
     * @param name the name to set
     * @throws IllegalArgumentException if null or blank
     */
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Exercise name cannot be null or empty.");
        }
        this.name = name.trim();
    }

    /**
     * Returns the number of sets.
     * @return the sets
     */
    public int getSets() {
        return sets;
    }

    /**
     * Sets the number of sets.
     * @param sets must be >= 1
     * @throws IllegalArgumentException if sets < 1
     */
    public void setSets(int sets) {
        if (sets < 1) {
            throw new IllegalArgumentException("Sets must be at least 1.");
        }
        this.sets = sets;
    }

    /**
     * Returns the number of reps per set.
     * @return the reps
     */
    public int getReps() {
        return reps;
    }

    /**
     * Sets the number of reps per set.
     * @param reps must be >= 1
     * @throws IllegalArgumentException if reps < 1
     */
    public void setReps(int reps) {
        if (reps < 1) {
            throw new IllegalArgumentException("Reps must be at least 1.");
        }
        this.reps = reps;
    }

    /**
     * Returns the weight in pounds.
     * @return the weightLbs
     */
    public double getWeightLbs() {
        return weightLbs;
    }

    /**
     * Sets the weight in pounds.
     * @param weightLbs must be >= 0.0
     * @throws IllegalArgumentException if weightLbs < 0
     */
    public void setWeightLbs(double weightLbs) {
        if (weightLbs < 0.0) {
            throw new IllegalArgumentException("Weight cannot be negative.");
        }
        this.weightLbs = weightLbs;
    }

    /**
     * Returns the duration in minutes.
     * @return the durationMinutes
     */
    public int getDurationMinutes() {
        return durationMinutes;
    }

    /**
     * Sets the duration in minutes.
     * @param durationMinutes must be >= 0
     * @throws IllegalArgumentException if durationMinutes < 0
     */
    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes < 0) {
            throw new IllegalArgumentException("Duration cannot be negative.");
        }
        this.durationMinutes = durationMinutes;
    }

    /**
     * Returns optional notes for this exercise.
     * @return the notes
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Sets optional notes, trimming whitespace or defaulting to empty string.
     * @param notes the notes to set
     */
    public void setNotes(String notes) {
        if (notes == null) {
            this.notes = "";
        } else {
            this.notes = notes.trim();
        }
    }

    /**
     * Formats a clean, human-readable summary of this exercise.
     * @return formatted exercise string
     */
    public String getFormattedSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" (").append(sets).append("x").append(reps);
        if (weightLbs > 0) {
            sb.append(" @ ").append(weightLbs).append(" lbs");
        }
        if (durationMinutes > 0) {
            sb.append(", ").append(durationMinutes).append(" min");
        }
        sb.append(")");
        if (!notes.isEmpty()) {
            sb.append(" - ").append(notes);
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return "EXERCISE," + name + "," + sets + "," + reps + "," + weightLbs + "," + durationMinutes + "," + notes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(durationMinutes, name, notes, reps, sets, weightLbs);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Exercise other = (Exercise) obj;
        return durationMinutes == other.durationMinutes && Objects.equals(name, other.name)
                && Objects.equals(notes, other.notes) && reps == other.reps && sets == other.sets
                && Double.compare(weightLbs, other.weightLbs) == 0;
    }
}
