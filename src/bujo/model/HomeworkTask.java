package bujo.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a homework assignment or academic deadline in the Digital BuJo.
 * Implements Comparable so tasks automatically sort by due date, then priority.
 * 
 * @author Avani
 */
public class HomeworkTask implements Comparable<HomeworkTask> {

    /** High priority level (1 = highest urgency). */
    public static final int PRIORITY_HIGH = 1;
    /** Medium priority level. */
    public static final int PRIORITY_MEDIUM = 2;
    /** Low priority level. */
    public static final int PRIORITY_LOW = 3;

    /** Course code for the assignment (e.g., "CSC 216", "MA 242"). */
    private String courseCode;
    /** Name or description of the assignment. */
    private String assignmentName;
    /** Date the assignment is due. */
    private LocalDate dueDate;
    /** Priority level (1 = High, 2 = Medium, 3 = Low). */
    private int priority;
    /** Whether the assignment has been completed. */
    private boolean completed;

    /**
     * Constructs a new incomplete HomeworkTask.
     *
     * @param courseCode     course identifier (cannot be null or empty)
     * @param assignmentName assignment title (cannot be null or empty)
     * @param dueDate        due date (cannot be null)
     * @param priority       1 (High), 2 (Medium), or 3 (Low)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public HomeworkTask(String courseCode, String assignmentName, LocalDate dueDate, int priority) {
        setCourseCode(courseCode);
        setAssignmentName(assignmentName);
        setDueDate(dueDate);
        setPriority(priority);
        this.completed = false;
    }

    /**
     * Returns the course code.
     * @return the courseCode
     */
    public String getCourseCode() {
        return courseCode;
    }

    /**
     * Sets the course code.
     *
     * @param courseCode the course code to set
     * @throws IllegalArgumentException if null or blank
     */
    public void setCourseCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Course code cannot be null or empty.");
        }
        this.courseCode = courseCode.trim().toUpperCase();
    }

    /**
     * Returns the assignment name.
     * @return the assignmentName
     */
    public String getAssignmentName() {
        return assignmentName;
    }

    /**
     * Sets the assignment name.
     *
     * @param assignmentName the name to set
     * @throws IllegalArgumentException if null or blank
     */
    public void setAssignmentName(String assignmentName) {
        if (assignmentName == null || assignmentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Assignment name cannot be null or empty.");
        }
        this.assignmentName = assignmentName.trim();
    }

    /**
     * Returns the due date.
     * @return the dueDate
     */
    public LocalDate getDueDate() {
        return dueDate;
    }

    /**
     * Sets the due date.
     *
     * @param dueDate the dueDate to set
     * @throws IllegalArgumentException if null
     */
    public void setDueDate(LocalDate dueDate) {
        if (dueDate == null) {
            throw new IllegalArgumentException("Due date cannot be null.");
        }
        this.dueDate = dueDate;
    }

    /**
     * Returns the numeric priority (1 = High, 2 = Medium, 3 = Low).
     * @return the priority
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Sets the priority level.
     *
     * @param priority must be 1, 2, or 3
     * @throws IllegalArgumentException if priority is outside 1..3
     */
    public void setPriority(int priority) {
        if (priority < PRIORITY_HIGH || priority > PRIORITY_LOW) {
            throw new IllegalArgumentException("Priority must be 1 (High), 2 (Medium), or 3 (Low).");
        }
        this.priority = priority;
    }

    /**
     * Returns whether the homework task is finished.
     * @return true if completed, false otherwise
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Marks the homework task as completed or incomplete.
     * @param completed completion status
     */
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    /**
     * Returns a human-readable label for the priority level.
     * @return "HIGH", "MEDIUM", or "LOW"
     */
    public String getPriorityLabel() {
        if (priority == PRIORITY_HIGH) {
            return "HIGH";
        } else if (priority == PRIORITY_MEDIUM) {
            return "MEDIUM";
        }
        return "LOW";
    }

    /**
     * Compares this HomeworkTask with another to determine chronological sorting order:
     * 1. Earlier due date comes first.
     * 2. If due dates match, higher priority (smaller number: 1 before 2) comes first.
     * 3. If both match, sorts alphabetically by course code, then assignment name.
     *
     * @param other the other HomeworkTask to compare against
     * @return negative if this comes before other, positive if after, 0 if equal
     */
    @Override
    public int compareTo(HomeworkTask other) {
        int dateComparison = this.dueDate.compareTo(other.dueDate);
        if (dateComparison != 0) {
            return dateComparison;
        }
        int priorityComparison = Integer.compare(this.priority, other.priority);
        if (priorityComparison != 0) {
            return priorityComparison;
        }
        int courseComparison = this.courseCode.compareTo(other.courseCode);
        if (courseComparison != 0) {
            return courseComparison;
        }
        return this.assignmentName.compareToIgnoreCase(other.assignmentName);
    }

    @Override
    public String toString() {
        return "HW," + courseCode + "," + assignmentName + "," + dueDate + "," + priority + "," + completed;
    }

    @Override
    public int hashCode() {
        return Objects.hash(assignmentName, completed, courseCode, dueDate, priority);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HomeworkTask other = (HomeworkTask) obj;
        return Objects.equals(assignmentName, other.assignmentName) && completed == other.completed
                && Objects.equals(courseCode, other.courseCode) && Objects.equals(dueDate, other.dueDate)
                && priority == other.priority;
    }
}
