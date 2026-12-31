
package com.codewithkanye;

import com.codewithkanye.model.AppUser;
import com.codewithkanye.repository.UserRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void shouldSaveAndFindUserByUsername() {

        AppUser user = new AppUser();

        String username = "albert_" + UUID.randomUUID();

        user.setUsername(username);
        user.setEmail(username + "@example.com");
        user.setPassword(passwordEncoder.encode("Albert@123"));

        AppUser savedUser = userRepository.save(user);

        assertNotNull(savedUser.getId());

        var foundUser = userRepository.findByUsername(username);

        assertTrue(foundUser.isPresent());
        assertEquals(username, foundUser.get().getUsername());
        assertEquals("USER", foundUser.get().getRole());

        assertTrue(
            passwordEncoder.matches(
                "Albert@123",
                foundUser.get().getPassword()
            )
        );
    }
}
