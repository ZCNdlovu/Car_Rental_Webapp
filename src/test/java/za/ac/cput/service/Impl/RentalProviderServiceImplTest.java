package za.ac.cput.service.Impl;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.*;
import za.ac.cput.service.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class RentalProviderServiceImplTest {

    @Autowired
    private IRentalProviderService service;

    private static RentalProviderAccountDetails account;
    private static BusinessUser businessUser;

    @BeforeAll
    static void setUp(@Autowired IRentalProviderService service) {
        // Mock BusinessUser (owner)
        businessUser = new BusinessUser.Builder()
                .setBusinessName("AutoRentals SA")
                .setEmail("contact@autorentals.co.za")
                .setUsername("autorentals")
                .setPassword("secure123")
                .setUserType(UserType.BUSINESS)
                .build();

        // Create RentalProviderAccountDetails linked to BusinessUser
        account = new RentalProviderAccountDetails.Builder()
                .setBankName("Standard Bank")
                .setAccountHolder("AutoRentals SA")
                .setAccountNumber("1234567890")
                .setAccountType("Business Current")
                .setBusinessUser(businessUser)
                .build();

        account = service.create(account);
        assertNotNull(account);
    }

    @Test
    @Order(1)
    void create() {
        assertNotNull(account);
        assertNotNull(account.getRentalId());
        assertEquals("Standard Bank", account.getBankName());
        System.out.println("Created Account: " + account);
    }

    @Test
    @Order(2)
    void read() {
        RentalProviderAccountDetails readAccount = service.read(account.getRentalId());
        assertNotNull(readAccount);
        assertEquals(account.getRentalId(), readAccount.getRentalId());
    }

    @Test
    @Order(3)
    void update() {
        RentalProviderAccountDetails updated = new RentalProviderAccountDetails.Builder()
                .copy(account)
                .setBankName("ABSA") // change bank name
                .build();

        RentalProviderAccountDetails result = service.update(updated);
        assertNotNull(result);
        assertEquals("ABSA", result.getBankName());

        account = result;
    }

    @Test
    @Order(4)
    void getAll() {
        List<RentalProviderAccountDetails> accounts = service.getAll();
        assertNotNull(accounts);
        assertFalse(accounts.isEmpty());
        System.out.println("Total Accounts: " + accounts.size());
    }

//    @Test
//    @Order(5)
//    void findByOwner() {
//        Optional<RentalProviderAccountDetails> found = service.findByOwner(businessUser.getBusinessUserId());
//        assertTrue(found.isPresent(), "findByOwner should return an account");
//        assertEquals(account.getRentalId(), found.get().getRentalId());
//    }

    @Test
    @Order(5)
    void delete() {
        service.delete(account.getRentalId());
        RentalProviderAccountDetails deleted = service.read(account.getRentalId());
        assertNull(deleted);
    }
}