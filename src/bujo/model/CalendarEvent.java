package bujo.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents an imported calendar event (such as a class lecture or rehearsal)
 * with an optional physical or virtual location.
 * 
 * @author Avani
 */
public class CalendarEvent extends ScheduleItem {

    /** Location of the event (e.g., "SAS Hall 2203" or "Online"). */
    private String location;

    /**
     * Constructs a CalendarEvent with validated fields.
     *
     * @param title     event title
     * @param date      calendar date
     * @param startTime start time in HHMM format
     * @param endTime   end time in HHMM format
     * @param location  event location (defaults to "TBD" if null or blank)
     */
    public CalendarEvent(String title, LocalDate date, int startTime, int endTime, String location) {
        super(title, date, startTime, endTime);
        setLocation(location);
    }

    /**
     * Returns the event location.
     * @return the location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Sets the event location. If null or blank, defaults to "TBD".
     *
     * @param location the location to set
     */
    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            this.location = "TBD";
        } else {
            this.location = location.trim();
        }
    }

    /**
     * Returns a short display array for UI tables:
     * [Type, Date, Time Window, Title, Location]
     */
    @Override
    public String[] getShortDisplayArray() {
        String timeWindow = String.format("%04d - %04d", getStartTime(), getEndTime());
        return new String[] { "Event", getDate().toString(), timeWindow, getTitle(), location };
    }

    @Override
    public String toString() {
        return "EVENT," + getTitle() + "," + getDate() + "," + getStartTime() + "," + getEndTime() + "," + location;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + Objects.hash(location);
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
        CalendarEvent other = (CalendarEvent) obj;
        return Objects.equals(location, other.location);
    }
}
