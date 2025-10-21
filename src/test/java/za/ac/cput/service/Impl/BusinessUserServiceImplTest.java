package za.ac.cput.service.Impl;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.BusinessUser;
import za.ac.cput.factory.BusinessUserFactory;
import za.ac.cput.service.IBusinessUserService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BusinessUserServiceImplTest {
    @Autowired
    private BusinessUserServiceImpl service;

    private static BusinessUser businessUser;

    @BeforeAll
    static void setUp(@Autowired IBusinessUserService service) {
        businessUser = BusinessUserFactory.getBusinessUser(
                "Zama",
                "Ndlovu",
                "1991-18-05",  // ✅ use LocalDate.of, not `1985/12/5`
                "zama222.nkosi@test.com",
                "9112054567089",
                "zamand22",
                "0717478901",
                "ndlovu22",
                "Ndlovu Rentals22",
                "ZC212345"
        );
        businessUser = service.create(businessUser);// ✅ save before each test
    }

    @Test
    @Order(1)
    void create() {
        BusinessUser saved = service.create(businessUser);
        assertNotNull(saved);
        System.out.println("Created: " + saved);
    }

    @Test
    @Order(2)
    void read() {
        BusinessUser created = service.create(businessUser);
        BusinessUser read = service.read(created.getBusinessUserId());
        assertNotNull(read);
         System.out.println("Read: " + read);
    }

    @Test
    @Order(3)
    void update() {
//        BusinessUser existing = service.read(businessUser.getBusinessUserId());
//        assertNotNull(existing);
        BusinessUser updated = new BusinessUser.Builder()
                .copy(businessUser)
                .setBusinessName("Ndlovu Luxury Rentals")
                .build();

        BusinessUser result = service.update(updated);
        assertNotNull(result);
        assertEquals("Ndlovu Luxury Rentals", result.getBusinessName());
         // keep reference updated
        System.out.println("Updated: " + result);
    }

    @Test
    @Order(4)
    void getAll() {
        List<BusinessUser> all = service.getAll();
        assertNotNull(all);
        assertFalse(all.isEmpty());
        System.out.println("All BusinessUsers: " + all);
    }

    @Test
    @Order(5)
    void findByEmail() {
        Optional<BusinessUser> found = service.findByEmail("zama222.nkosi@test.com");
        assertTrue(found.isPresent(), "findByEmail should return a user");
        assertEquals(businessUser.getBusinessUserId(), found.get().getBusinessUserId());
        System.out.println("Found by Email: " + found.get());
    }

    @Test
    @Order(6)
    void findByUsername() {
        Optional<BusinessUser> found = service.findByUsername("zamand22");
        assertTrue(found.isPresent(), "findByUsername should return a user");
        assertEquals(businessUser.getBusinessUserId(), found.get().getBusinessUserId());
        System.out.println("Found by Username: " + found.get());
    }

    @Test
    @Order(7)
    void delete() {
        service.delete(businessUser.getBusinessUserId());
        BusinessUser deleted = service.read(businessUser.getBusinessUserId());
        assertNull(deleted);
        System.out.println("Deleted BusinessUser: " + businessUser.getBusinessUserId());
    }
}