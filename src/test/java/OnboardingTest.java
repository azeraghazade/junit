import com.qatraning2.Onboarding;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Nested
@DisplayName("Onboarding test cases")
public class OnboardingTest {

    Onboarding onboarding;
    @BeforeEach
    void setup() {
         onboarding = new Onboarding();
    }
    @AfterEach
    void tearDown() {
        onboarding = null;
    }

    @Nested
    @DisplayName("check username input of onboarding")
    class checkUsernameInputOfOnboarding {



        @ParameterizedTest
        @Tag("smoke")
        @DisplayName("Valid  username")
        @CsvFileSource(resources = "/usernames.csv", numLinesToSkip = 1)
        void checkUsernameInputOfOnboarding(String username, String expected) {
            String result = onboarding.setUsername(username);
            assertEquals(expected, result);
            String a = onboarding.getUsername();
            assertEquals(username, a);

        }
    }
    @Nested
    @DisplayName("check age input of onboarding")
    class checkAgeInputOfOnboarding {
        @ParameterizedTest
        @Tag("smoke")
        @DisplayName("Valid age")
        @CsvFileSource(resources = "/ages.csv")
        void checkAgeInputOfOnboarding(int age) {

        }
    }

}
