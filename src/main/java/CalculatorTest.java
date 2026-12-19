
public class CalculatorTest {

    static void check(String testName, boolean condition) {

        if (!condition) {
            throw new RuntimeException(testName + " FAILED!");
        }

        System.out.println(testName + " PASSED!");
    }

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        check("Addition", calc.add(2, 3) == 5);

        check("Subtraction", calc.subtract(10, 3) == 7);

        check("Multiplication", calc.multiply(4, 5) == 20);

        check("Division", calc.divide(10, 2) == 5.0);

        boolean exceptionCaught = false;

        try {
            calc.divide(10, 0);
        } catch (IllegalArgumentException e) {
            exceptionCaught = true;
        }

        check("Division by zero", exceptionCaught);

        System.out.println("All tests passed successfully!");
    }
}
