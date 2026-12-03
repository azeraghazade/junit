import com.qatraning2.LoginService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CsvSourceTest {

    @ParameterizedTest
    @DisplayName("Login ssenariləri")
    @CsvSource({
            "Admin,    Admin123,  Success",     // düzgün login
            "user1,    pass1,     Invalid username or password",     // başqa düzgün login
            "admin,    wrong,     Invalid username or password",       // səhv password
            "wrong,    admin123,  Invalid username or password",       // səhv username
            "unknown,  unknown,   Invalid username or password",
            " gvhv, Admin123, Invalid username"// hər ikisi səhv
    })
    void testLogin(String username, String password, String expected) {
        LoginService service = new LoginService();
        String result = service.login(username, password);
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @DisplayName("Email validation")
    @CsvSource({
            "kamran@gmail.com,  true",
            "te@mail.az,      true",
            "invalid-email,     false",
            "azer@gmail.c,        false",
            "user@,             true"
    })
    void testEmailValidation(String email, boolean expected) {
        LoginService service = new LoginService();
        assertEquals(expected, service.checkEmail(email));
    }
}
