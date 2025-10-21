package za.ac.cput.service.Impl;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.ProUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.factory.ProUserFactory;
import za.ac.cput.service.IProUserService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProUserServiceImplTest {
    @Autowired
    private IProUserService service;

    private static ProUser proUser;

    @BeforeAll
    static void setUp(@Autowired IProUserService service) {
        proUser = ProUserFactory.getProUser(
                        "Michael",
                        "Smith",
                        "1990-3-20",
                "michael.smith@test.com",
                        "9003201234089",
                        "mikesmith",
                        "0823456789",
                        "propass",
                UserType.PRO

        );
        proUser = service.create(proUser);
    }

    @Test
    @Order(1)
    void create() {

        ProUser saved = service.create(proUser);
        assertNotNull(saved);
        System.out.println("Created: " + saved);
        System.out.println("Created ProUser: " + saved);
    }

    @Test
    @Order(2)
    void read() {
        ProUser created = service.create(proUser);
        ProUser read = service.read(created.getProUserId());
        assertNotNull(read);
        assertEquals(proUser.getProUserId(), read.getProUserId());
    }

    @Test
    @Order(3)
    void update() {

        ProUser updated = new ProUser.Builder()
                .copy(proUser)
                .setFirstName("Johnson")
                .build();

        ProUser result = service.update(updated);
        assertNotNull(result);
        assertEquals("Johnson", result.getFirstName());
        proUser = result;

    }

    @Test
    @Order(4)
    void getAll() {
        List<ProUser> all = service.getAll();
        assertNotNull(all);
        assertFalse(all.isEmpty());
        System.out.println("Total ProUsers: " + all.size());
    }

    @Test
    @Order(5)
    void findByUsername() {
        Optional<ProUser> found = service.findByUsername("mikesmith");
        assertTrue(found.isPresent(), "findByUsername should return a user");
        assertEquals(proUser.getProUserId(), found.get().getProUserId());
    }

    @Test
    @Order(6)
    void findByEmail() {

        Optional<ProUser> found = service.findByEmail("michael.smith@test.com");
        assertTrue(found.isPresent(), "findByEmail should return a user");
        assertEquals(proUser.getProUserId(), found.get().getProUserId());
    }

//    @Test
//    @Order(7)
//    void login() {
//        Optional<ProUser> loggedInOpt = service.login("mikesmith", "propass");
//        assertTrue(loggedInOpt.isPresent(), "Login should return a user");
//
//        ProUser loggedIn = loggedInOpt.get();
//        assertEquals(proUser.getProUserId(), loggedIn.getProUserId());
//    }

    @Test
    @Order(7)
    void delete() {
        service.delete(proUser.getProUserId());
        ProUser deleted = service.read(proUser.getProUserId());
        assertNull(deleted);
    }
}