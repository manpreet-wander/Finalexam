package checkstring;

/**
 * Utility class to validate if a given String contains at least one digit.
 */
public class checkstring {

    /**
     * Returns true if the input contains any Unicode digit (0-9 and other digit scripts).
     * Null and empty strings return false.
     *
      * @param input the string to check
     * @return true if any character is a digit; false otherwise
     */
    public static boolean hasDigit(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        for (int i = 0; i < input.length(); i++) {
            if (Character.isDigit(input.charAt(i))) {
                return true;
            }
        }
        return false;
    }
}
