import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.ValueSources;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValueSourceTest {

    // String deyerler

    @ParameterizedTest
    @DisplayName("Valid email check")
    @ValueSource(strings= {"azer@gmail.com","ayazgmail.com","aakbaryasamalli@gmail.com"})
    void testEmailContainsAt(String email) {
        assertTrue(email.contains("@"));
    }

    @ParameterizedTest
    @DisplayName("Yaş müsbət olmalıdır")
    @ValueSource(ints = {1, -18, 25, 65, 100})
    void testPositiveAge(int age) {
        assertTrue(age > 0);
    }

    @ParameterizedTest
    @NullSource          // null ötürür
    @EmptySource         // boş string ötürür
    @ValueSource(strings = {"   ", "\t", "\n"})
    void testBlankStrings(String input) {
        assertTrue(input != null && input.trim().isEmpty());
    }


}
