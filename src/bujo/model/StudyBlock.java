package bujo.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a personal study session blocked out in the Digital BuJo
 * for a specific course and focus topic.
 * 
 * @author Avani
 */
public class StudyBlock extends ScheduleItem {

    /** Course tag associated with this study session (e.g., "CSC 216"). */
    private String courseCode;
    /** Specific topic or goal for the study block (e.g., "JUnit Testing"). */
    private String focusTopic;

    /**
     * Constructs a StudyBlock with validated fields.
     *
     * @param title      display title for the study block
     * @param date       calendar date
     * @param startTime  start time in HHMM format
     * @param endTime    end time in HHMM format
     * @param courseCode course code (cannot be null or empty)
     * @param focusTopic study topic or goal (cannot be null or empty)
     * @throws IllegalArgumentException if any field is invalid
     */
    public StudyBlock(String title, LocalDate date, int startTime, int endTime,
            String courseCode, String focusTopic) {
        super(title, date, startTime, endTime);
        setCourseCode(courseCode);
        setFocusTopic(focusTopic);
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
     * Returns the focus topic.
     * @return the focusTopic
     */
    public String getFocusTopic() {
        return focusTopic;
    }

    /**
     * Sets the focus topic.
     *
     * @param focusTopic the topic to set
     * @throws IllegalArgumentException if null or blank
     */
    public void setFocusTopic(String focusTopic) {
        if (focusTopic == null || focusTopic.trim().isEmpty()) {
            throw new IllegalArgumentException("Focus topic cannot be null or empty.");
        }
        this.focusTopic = focusTopic.trim();
    }

    /**
     * Returns a short display array for UI tables:
     * [Type, Date, Time Window, Course + Title, Focus Topic]
     */
    @Override
    public String[] getShortDisplayArray() {
        String timeWindow = String.format("%04d - %04d", getStartTime(), getEndTime());
        return new String[] { "Study", getDate().toString(), timeWindow, courseCode + ": " + getTitle(), focusTopic };
    }

    @Override
    public String toString() {
        return "STUDY," + getTitle() + "," + getDate() + "," + getStartTime() + "," + getEndTime()
                + "," + courseCode + "," + focusTopic;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + Objects.hash(courseCode, focusTopic);
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        StudyBlock other = (StudyBlock) obj;
        return Objects.equals(courseCode, other.courseCode) && Objects.equals(focusTopic, other.focusTopic);
    }
}
