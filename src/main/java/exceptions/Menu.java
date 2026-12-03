package exceptions;

/**
 * Handles menu selection and validates user-supplied options.
 *
 * @author Bikranta Thapa
 * @see InvalidOptionException
 */
public class Menu {

    /**
     * Displays a selected menu option after validating its allowed range.
     *
     * @param opt the option selected
     * @throws InvalidOptionException if the option is outside the valid range 1..3
     */
    public void displayMenuOption(int opt) throws InvalidOptionException {
        if (opt < 1 || opt > 3) {
            throw new InvalidOptionException("The option must be between 1 and 3");
        }

        System.out.println("Menu option " + opt + " selected");
    }

    /**
     * Parses and displays an option supplied as text.
     *
     * @param optStr the string representation of the option
     * @throws InvalidOptionException if the input is null, blank, non-numeric,
     *                                or outside the valid range 1..3
     */
    public void selectOption(String optStr) throws InvalidOptionException {
        if (optStr == null || optStr.trim().isEmpty()) {
            throw new InvalidOptionException("Menu option cannot be empty or null");
        }

        try {
            int opt = Integer.parseInt(optStr.trim());
            displayMenuOption(opt);
        } catch (NumberFormatException e) {
            throw new InvalidOptionException("Menu option must be a valid integer: " + optStr, e);
        }
    }
}
