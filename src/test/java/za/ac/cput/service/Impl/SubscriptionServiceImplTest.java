package za.ac.cput.service.Impl;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.*;
import za.ac.cput.service.*;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SubscriptionServiceImplTest {

    @Autowired
    private ISubscriptionService service;

    private static Subscription subscription;
    private static ProUser proUser;
    private static BusinessUser businessUser;

    @BeforeAll
    static void setUp(@Autowired ISubscriptionService service) {
        // Create dummy ProUser
        proUser = new ProUser.Builder()
                .setFirstName("Alice")
                .setLastName("Smith")
                .setEmail("alice.smith@pro.com")
                .setUsername("alicepro")
                .setPassword("secure123")
                .setPhoneNumber("0711111111")
                .setUserType(UserType.PRO)
                .build();

        // Create dummy BusinessUser
        businessUser = new BusinessUser.Builder()
                .setBusinessName("Tech Solutions")
                .setEmail("contact@techsolutions.com")
                .setPhoneNumber("0722222222")
                .setUserType(UserType.BUSINESS)
                .build();

        // Create subscription for ProUser
        subscription = new Subscription.Builder()
                .setPaymentDate(LocalDate.now())
                .setNextDueDate(LocalDate.now().plusMonths(1))
                .setStatus(SubscriptionStatus.ACTIVE)
                .setProUser(proUser)
                .build();

        subscription = service.create(subscription);
        assertNotNull(subscription);
    }

    @Test
    @Order(1)
    void create() {
        assertNotNull(subscription);
        assertNotNull(subscription.getSubscriptionId());
        assertEquals(SubscriptionStatus.ACTIVE, subscription.getStatus());
        System.out.println("✅ Created Subscription: " + subscription);
    }

    @Test
    @Order(2)
    void read() {
        Subscription readSub = service.read(subscription.getSubscriptionId());
        assertNotNull(readSub);
        assertEquals(subscription.getSubscriptionId(), readSub.getSubscriptionId());
    }

    @Test
    @Order(3)
    void update() {
        Subscription updated = new Subscription.Builder()
                .copy(subscription)
                .setStatus(SubscriptionStatus.EXPIRED)
                .build();

        Subscription result = service.update(updated);
        assertNotNull(result);
        assertEquals(SubscriptionStatus.EXPIRED, result.getStatus());

        subscription = result; // update reference
    }

    @Test
    @Order(4)
    void getAll() {
        List<Subscription> subs = service.getAll();
        assertNotNull(subs);
        assertFalse(subs.isEmpty());
        System.out.println("📦 Total Subscriptions: " + subs.size());
    }

//    @Test
//    @Order(5)
//    void findByProUser() {
//        List<Subscription> activeSubs = service.findByProUser(proUser.getProUserId());
//        assertNotNull(activeSubs);
//        // This may be empty if your repository query logic requires persistence of ProUser first
//        System.out.println("🔍 Active ProUser Subs: " + activeSubs.size());
//    }

//    @Test
//    @Order(6)
//    void findByBusinessUser() {
//        List<Subscription> activeSubs = service.findByBusinessUser(businessUser.getBusinessUserId());
//        assertNotNull(activeSubs);
//        System.out.println("🔍 Active BusinessUser Subs: " + activeSubs.size());
//    }
//
//    @Test
//    @Order(7)
//    void isSubscriptionActive() {
//        boolean isActive = service.isSubscriptionActive(subscription.getSubscriptionId());
//        assertTrue(isActive, "Subscription should be active");
//    }

    @Test
    @Order(5)
    void delete() {
        service.delete(subscription.getSubscriptionId());
        Subscription deleted = service.read(subscription.getSubscriptionId());
        assertNull(deleted);
    }
}