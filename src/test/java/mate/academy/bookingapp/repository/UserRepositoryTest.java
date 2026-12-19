package mate.academy.bookingapp.repository;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;
import mate.academy.bookingapp.model.User;
import mate.academy.bookingapp.repository.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserRepositoryTest {

    private static final String EMAIL = "john.doe@example.com";
    private static final String NON_EXISTING_EMAIL = "nonexisting@example.com";

    @Autowired
    private UserRepository userRepository;

    @Test
    @Sql(scripts = {"classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void findByEmail_Existing_ReturnsUser() {
        Optional<User> user = userRepository.findByEmail(EMAIL);
        assertTrue(user.isPresent());
        assertNotNull(user.get().getRoles());
    }

    @Test
    @Sql(scripts = {"classpath:database/user/delete-all-users.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void findByEmail_NonExisting_ReturnsEmpty() {
        Optional<User> user = userRepository.findByEmail(NON_EXISTING_EMAIL);
        assertTrue(user.isEmpty());
    }

    @Test
    @Sql(scripts = {"classpath:database/user/delete-all-users.sql",
            "classpath:database/user/insert-one-user.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void existsByEmail_Existing_ReturnsTrue() {
        assertTrue(userRepository.existsByEmail(EMAIL));
    }

    @Test
    @Sql(scripts = {"classpath:database/user/delete-all-users.sql"},
            executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    public void existsByEmail_NonExisting_ReturnsFalse() {
        assertFalse(userRepository.existsByEmail(NON_EXISTING_EMAIL));
    }
}
