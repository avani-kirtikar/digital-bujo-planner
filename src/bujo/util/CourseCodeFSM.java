package bujo.util;

/**
 * Finite State Machine (FSM) that validates course codes character-by-character
 * without using regular expressions.
 * Valid format: 2 to 4 letters, followed by a single space, followed by 3 digits
 * (e.g., "MA 242", "CSC 216", "MUSC 131").
 * 
 * @author Avani
 */
public class CourseCodeFSM {

    /** Initial state before reading any characters. */
    private static final int STATE_START = 0;
    /** Reading the 1st through 4th department letters. */
    private static final int STATE_LETTERS = 1;
    /** Reading the single space separator. */
    private static final int STATE_SPACE = 2;
    /** Reading the 1st through 3rd course digits. */
    private static final int STATE_DIGITS = 3;

    /** Minimum allowed department letters. */
    private static final int MIN_LETTERS = 2;
    /** Maximum allowed department letters. */
    private static final int MAX_LETTERS = 4;
    /** Required number of course digits. */
    private static final int REQUIRED_DIGITS = 3;

    /**
     * Validates a course code string using a deterministic state transition loop.
     *
     * @param courseCode the string to validate
     * @return true if valid, false if null or violates the format rules
     */
    public static boolean isValidCourseCode(String courseCode) {
        if (courseCode == null || courseCode.isEmpty()) {
            return false;
        }

        int state = STATE_START;
        int letterCount = 0;
        int digitCount = 0;

        for (int i = 0; i < courseCode.length(); i++) {
            char ch = courseCode.charAt(i);

            switch (state) {
                case STATE_START:
                    if (Character.isLetter(ch)) {
                        letterCount = 1;
                        state = STATE_LETTERS;
                    } else {
                        return false;
                    }
                    break;

                case STATE_LETTERS:
                    if (Character.isLetter(ch)) {
                        letterCount++;
                        if (letterCount > MAX_LETTERS) {
                            return false;
                        }
                    } else if (ch == ' ') {
                        if (letterCount < MIN_LETTERS) {
                            return false;
                        }
                        state = STATE_SPACE;
                    } else {
                        return false;
                    }
                    break;

                case STATE_SPACE:
                    if (Character.isDigit(ch)) {
                        digitCount = 1;
                        state = STATE_DIGITS;
                    } else {
                        return false;
                    }
                    break;

                case STATE_DIGITS:
                    if (Character.isDigit(ch)) {
                        digitCount++;
                        if (digitCount > REQUIRED_DIGITS) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                    break;

                default:
                    return false;
            }
        }

        // Accepting condition: must finish in STATE_DIGITS with exact required digits
        return state == STATE_DIGITS && digitCount == REQUIRED_DIGITS;
    }
}
