import com.qatraning2.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class UserTest {
    User user = new User();
    @Test
    public void userTest(){
        assertNotNull(user.age);
    }
}
