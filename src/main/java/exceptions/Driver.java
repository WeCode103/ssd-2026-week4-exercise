package exceptions;

/**
 * Demonstrates defensive execution and exception handling for menu selections.
 *
 * @author Bikranta Thapa
 */
public class Driver {

    public static void main(String[] args) {
        System.out.println("=== SSD Week 4: Exception Handling Lab ===");

        // Part 1: ArrayProcessor demo
        ArrayProcessor ap = new ArrayProcessor();
        int len = ap.getArrayLength(new String[]{"alpha", "bravo", "charlie"});
        System.out.println("Array length calculated: " + len);

        // Part 2 & 3: Menu demo with defensive try-catch-finally handling
        Menu menu = new Menu();

        int[] optionsToTest = {1, 2, 3, 4, 0, -1};

        for (int opt : optionsToTest) {
            try {
                System.out.print("Attempting to display option " + opt + ": ");
                menu.displayMenuOption(opt);
            } catch (InvalidOptionException e) {
                System.err.println("CAUGHT EXPECTED ERROR: " + e.getMessage());
            } finally {
                System.out.println("  [finally] Finished processing attempt for option " + opt);
            }
        }

        // Part 4: Text input demo, including exception cause chaining
        String[] textOptionsToTest = {"2", "abc"};

        for (String optStr : textOptionsToTest) {
            try {
                System.out.print("Attempting to select text option '" + optStr + "': ");
                menu.selectOption(optStr);
            } catch (InvalidOptionException e) {
                System.err.println("CAUGHT EXPECTED ERROR: " + e.getMessage());

                if (e.getCause() != null) {
                    System.err.println("  Root cause: " + e.getCause().getClass().getSimpleName());
                }
            } finally {
                System.out.println("  [finally] Finished processing text option '" + optStr + "'");
            }
        }
    }
}
