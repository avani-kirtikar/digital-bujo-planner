package bujo.model;

/**
 * Custom checked exception thrown when two schedule items overlap in time on the same date.
 * 
 * @author Avani
 */
public class ConflictException extends Exception {

    /** Required version ID for Serializable classes in Java. */
    private static final long serialVersionUID = 1L;

    /**
     * Constructs a ConflictException with a custom error message.
     *
     * @param message description of the scheduling conflict
     */
    public ConflictException(String message) {
        super(message);
    }

    /**
     * Constructs a ConflictException with a default error message.
     */
    public ConflictException() {
        this("Schedule conflict.");
    }
}
