package com.example.userservice.repository;

import com.example.userservice.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testSaveUser() {
        User user = new User("John Doe", true, "Engineering");

        User savedUser = userRepository.save(user);

        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getName()).isEqualTo("John Doe");
        assertThat(savedUser.getIsActive()).isTrue();
        assertThat(savedUser.getDepartment()).isEqualTo("Engineering");
    }

    @Test
    public void testFindUserById() {
        User user = new User("Jane Smith", true, "Marketing");
        entityManager.persist(user);
        entityManager.flush();

        Optional<User> foundUser = userRepository.findById(user.getId());

        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().getName()).isEqualTo("Jane Smith");
        assertThat(foundUser.get().getDepartment()).isEqualTo("Marketing");
    }

    @Test
    public void testFindByIsActive() {
        User activeUser = new User("Active User", true, "Sales");
        User inactiveUser = new User("Inactive User", false, "Sales");
        entityManager.persist(activeUser);
        entityManager.persist(inactiveUser);
        entityManager.flush();

        List<User> activeUsers = userRepository.findByIsActive(true);

        assertThat(activeUsers).hasSize(1);
        assertThat(activeUsers.get(0).getName()).isEqualTo("Active User");
    }

    @Test
    public void testFindByDepartment() {
        User user1 = new User("User 1", true, "Engineering");
        User user2 = new User("User 2", true, "Engineering");
        User user3 = new User("User 3", true, "Marketing");
        entityManager.persist(user1);
        entityManager.persist(user2);
        entityManager.persist(user3);
        entityManager.flush();

        List<User> engineeringUsers = userRepository.findByDepartment("Engineering");

        assertThat(engineeringUsers).hasSize(2);
        assertThat(engineeringUsers).extracting(User::getName)
                .containsExactlyInAnyOrder("User 1", "User 2");
    }

    @Test
    public void testDeleteUser() {
        User user = new User("To Delete", true, "HR");
        entityManager.persist(user);
        entityManager.flush();

        Long userId = user.getId();
        userRepository.deleteById(userId);

        Optional<User> deletedUser = userRepository.findById(userId);
        assertThat(deletedUser).isEmpty();
    }
}
