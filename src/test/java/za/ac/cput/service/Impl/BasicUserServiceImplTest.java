package za.ac.cput.service.Impl;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.BasicUser;
import za.ac.cput.domain.UserType;
import za.ac.cput.factory.BasicUserFactory;
import za.ac.cput.service.IBasicUserService;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BasicUserServiceImplTest {

    @Autowired
    private IBasicUserService service;

    private static BasicUser basicUser;

    @BeforeAll
    static void setUp(@Autowired IBasicUserService service) {
        // Create a BasicUser for testing
        basicUser = BasicUserFactory.getBasicUser(
                "Zama",
                "Ndlovu",
                "1991-18-05",  // ✅ use LocalDate.of, not `1985/12/5`
                "zama222.nkosi@test.com",
                "9112054567089",
                "zamand22",
                "0717478901",
                "ndlovu22",
                UserType.BASIC
        );
        basicUser = service.create(basicUser);
    }

    @Test
    @Order(1)
    void create() {
        BasicUser saved = service.create(basicUser);
        assertNotNull(saved);
        System.out.println("Created: " + saved);

    }

    @Test
    @Order(2)
    void read() {

        BasicUser created = service.create(basicUser);
        BasicUser readUser = service.read(created.getBasicUserId());
        assertNotNull(readUser);
        assertEquals(basicUser.getBasicUserId(), readUser.getBasicUserId());
    }

    @Test
    @Order(3)
    void update() {
        BasicUser updated = new BasicUser.Builder()
                .copy(basicUser)
                .setFirstName("Johnny")
                .build();

        BasicUser result = service.update(updated);
        assertNotNull(result);
        assertEquals("Johnny", result.getFirstName());
        basicUser = result;
    }

    @Test
    @Order(4)
    void getAll() {
        List<BasicUser> allUsers = service.getAll();
        assertNotNull(allUsers);
        assertFalse(allUsers.isEmpty());
        System.out.println("Total BasicUsers: " + allUsers.size());
    }

    @Test
    @Order(5)
    void findByUsername() {
        Optional<BasicUser> found = service.findByUsername("zamand22");
        assertTrue(found.isPresent(), "findByUsername should return a user");
                BasicUser foundUsername = found.get();
        assertEquals(basicUser.getBasicUserId(), foundUsername.getBasicUserId());
    }


    @Test
    @Order(6)
    void delete() {
        service.delete(basicUser.getBasicUserId());
        BasicUser deleted = service.read(basicUser.getBasicUserId());
        assertNull(deleted);
    }
}