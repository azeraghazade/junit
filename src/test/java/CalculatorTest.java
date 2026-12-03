import com.qatraning2.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Nested
@DisplayName("Calculator test senariler")
public class CalculatorTest {
    Calculator calculator = new Calculator();

    @Nested
    @DisplayName("Add tests")
    class AddTests {
        @Test
        void sumTest(){
            int result = calculator.sum(5, 2);
            assertEquals(7,result);
        }

        @Test
        void invalidSumTest(){
            int result = calculator.sum(5, 1);
            assertNotEquals(6,result);
        }
    }

    @Nested
    @DisplayName("Multiply tests")
    class MultiplyTests {
        @Test
        void multiplyTest(){
            int result = calculator.multiply(5, 2);
            //boolean result = a >10;
            assertTrue(result>9);
        }
        @Test
        void invalidMultiplyTest(){
            int result = calculator.multiply(5, 2);
            //boolean result = a >10;
            assertFalse(result>11);
        }
    }

}
