import com.qatraning2.LoginService;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class LoginServiceTest {

    LoginService loginService = new LoginService();

    @BeforeAll
    static void beforeAll(){
        System.out.println("DB qurasdirildi");
    }

    @AfterAll
    static void afterAll(){
        System.out.println("DB baglandi");
    }

    @BeforeEach
    void setUp() {
        System.out.println("Test basladi");
    }
    @AfterEach
    void tearDown() {
        System.out.println("Test bitdi");
    }


    @Test
    @Tag("smoke")
    @DisplayName(" Success login test")
    void assertLoginSuccess()
    {
        String result = loginService.login("Admin", "Admin123");
        assertEquals("Success login", result);
    }

    @Test
    @Tag("regression")
    @DisplayName(" invalid username test")
    void assertLoginFail()
    {
        assertEquals("Invalid username", loginService.login("", "Admin123"));
    }

    @Test
    @Tag("regression")
    @DisplayName(" Valid email test")
    void assertLoginFail2()
    {
        assertTrue(loginService.checkEmail("azer@gmail.com"));
    }

    @Test
    @Tag("prosta")
    @DisplayName(" invalid email test")
    void assertLoginFail4()
    {
        assertFalse(loginService.checkEmail("az@gmail.com"));
    }
}
