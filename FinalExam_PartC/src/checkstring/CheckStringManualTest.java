package checkstring;

public class CheckStringManualTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // Each test: expected, actual, description
        test(false, CheckString.hasDigit("Sheridan"), "letters only → false");
        test(true,  CheckString.hasDigit("prog2"),     "contains one ASCII digit → true");
        test(true,  CheckString.hasDigit("2025"),      "digits only → true");
        test(false, CheckString.hasDigit(""),          "empty string → false");
        test(false, CheckString.hasDigit(null),        "null input → false");
        test(true,  CheckString.hasDigit("1abc"),      "digit at start → true");
        test(true,  CheckString.hasDigit("abc3"),      "digit at end → true");
        test(false, CheckString.hasDigit(" + - * / "), "symbols/whitespace no digits → false");
        test(true,  CheckString.hasDigit("A\u0661B"),  "unicode digit (Arabic-Indic 1) → true");
        test(false, CheckString.hasDigit("hello🙂world"), "emoji and letters, no digits → false");

        // Long string with a single digit in the middle
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) sb.append('a');
        sb.append('5');
        for (int i = 0; i < 1000; i++) sb.append('b');
        test(true, CheckString.hasDigit(sb.toString()), "very long string with one digit → true");

        System.out.println();
        System.out.println("Summary: passed=" + passed + ", failed=" + failed);
        if (failed == 0) {
            System.out.println("ALL TESTS PASSED ✅");
        } else {
            System.out.println("SOME TESTS FAILED ❌");
        }
    }

    private static void test(boolean expected, boolean actual, String description) {
        if (expected == actual) {
            passed++;
            System.out.println("[PASS] " + description + " (expected=" + expected + ", actual=" + actual + ")");
        } else {
            failed++;
            System.out.println("[FAIL] " + description + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }
}
