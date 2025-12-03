import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test suite for syntax fundamentals module.
 * Tests basic Java syntax, operators, control flow, and methods.
 */
public class SyntaxFundamentalsTest {

    @Test
    public void testVariableDeclaration() {
        // Test primitive types
        int intValue = 42;
        long longValue = 1000L;
        float floatValue = 3.14f;
        double doubleValue = 2.71828;
        boolean boolValue = true;
        char charValue = 'A';

        assertEquals(42, intValue);
        assertEquals(1000L, longValue);
        assertEquals(3.14f, floatValue, 0.01);
        assertEquals(2.71828, doubleValue, 0.00001);
        assertTrue(boolValue);
        assertEquals('A', charValue);
    }

    @Test
    public void testArithmeticOperators() {
        int a = 10;
        int b = 3;

        assertEquals(13, a + b);
        assertEquals(7, a - b);
        assertEquals(30, a * b);
        assertEquals(3, a / b);
        assertEquals(1, a % b);
    }

    @Test
    public void testComparisonOperators() {
        int a = 10;
        int b = 20;

        assertTrue(a < b);
        assertFalse(a > b);
        assertTrue(a <= b);
        assertFalse(a >= b);
        assertTrue(a != b);
        assertFalse(a == b);
    }

    @Test
    public void testLogicalOperators() {
        assertTrue(true && true);
        assertFalse(true && false);
        assertTrue(true || false);
        assertFalse(false || false);
        assertTrue(!false);
        assertFalse(!true);
    }

    @Test
    public void testIfElseControl() {
        int value = 15;
        String result;

        if (value < 10) {
            result = "small";
        } else if (value < 20) {
            result = "medium";
        } else {
            result = "large";
        }

        assertEquals("medium", result);
    }

    @Test
    public void testSwitchStatement() {
        int day = 3;
        String dayName;

        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            default:
                dayName = "Unknown";
        }

        assertEquals("Wednesday", dayName);
    }

    @Test
    public void testForLoop() {
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        assertEquals(55, sum);
    }

    @Test
    public void testWhileLoop() {
        int count = 0;
        int i = 0;
        while (i < 5) {
            count++;
            i++;
        }
        assertEquals(5, count);
    }

    @Test
    public void testDoWhileLoop() {
        int count = 0;
        int i = 0;
        do {
            count++;
            i++;
        } while (i < 5);
        assertEquals(5, count);
    }

    @Test
    public void testEnhancedForLoop() {
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        assertEquals(15, sum);
    }

    @Test
    public void testMethodCalling() {
        int result = add(5, 3);
        assertEquals(8, result);
    }

    @Test
    public void testMethodOverloading() {
        assertEquals(8, add(5, 3));
        assertEquals(8.0, add(5.0, 3.0), 0.01);
    }

    @Test
    public void testStringOperations() {
        String str1 = "Hello";
        String str2 = "World";
        String concatenated = str1 + " " + str2;

        assertEquals("Hello World", concatenated);
        assertEquals(5, str1.length());
        assertTrue(str1.startsWith("He"));
        assertTrue(str1.endsWith("lo"));
    }

    @Test
    public void testArrayOperations() {
        int[] arr = {10, 20, 30, 40, 50};

        assertEquals(5, arr.length);
        assertEquals(10, arr[0]);
        assertEquals(50, arr[4]);
    }

    @Test
    public void testTernaryOperator() {
        int a = 10;
        String result = (a > 5) ? "greater" : "lesser";
        assertEquals("greater", result);
    }

    // Helper methods
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }
}
