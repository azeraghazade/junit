import com.qatraning2.LoginService;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MethodSourceTest {

    static Stream<String> validEmails() {
        return Stream.of(
                "ka@gmail.com",
                "test@mail.a",
                "admin@company.org"
        );
    }

    @ParameterizedTest
    @MethodSource("validEmails")
    public void validEmail(String email) {
        assertTrue(email.contains("@"));
    }

    static Stream<Arguments> loginData() {
        return Stream.of(
                Arguments.of("Admin", "Admin123", "Success login"),
                Arguments.of("user1", "pass1", "Invalid username or password"),
                Arguments.of("admin", "wrong", "Invalid username or password"),
                Arguments.of("wrong", "admin123", "Invalid username or password"),
                Arguments.of("","Admin123","Invalid username")
        );
    }

    @ParameterizedTest
    @MethodSource("loginData")
    public void loginData(String username, String password, String expected) {
        LoginService service = new LoginService();
        String result = service.login(username, password);
        assertEquals(expected, result);
    }

}
