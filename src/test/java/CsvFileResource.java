import com.qatraning2.LoginService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CsvFileResource {

    @ParameterizedTest
    @DisplayName("Login test")
    @CsvFileSource(resources = "/testData.csv", numLinesToSkip = 1)
    void testLoginFromFile(String username, String password, String expected) {
        // numLinesToSkip = 1 → ilk sətir (header) keçilir
        LoginService service = new LoginService();
        if (expected.equals("Xəta")) {
            assertThrows(IllegalArgumentException.class, () ->
                    service.login(username, password));
        } else {
            assertEquals(expected, service.login(username, password));
        }
    }
}
