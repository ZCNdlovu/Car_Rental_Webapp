package za.ac.cput.service.Impl;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.*;
import za.ac.cput.factory.*;
import za.ac.cput.service.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class PaymentServiceImplTest {

    @Autowired
    private IPaymentService service;

    private static Payment payment, payment2;

    private static BasicUser user;
    private static Booking booking;

    @BeforeAll
    static void setUp(@Autowired IPaymentService paymentService,
     @Autowired IRentalProviderService rentalService,
     @Autowired IBookingService bookingService,

                      @Autowired IBasicUserService userService,

                      @Autowired ICarService carService,

                      @Autowired IProUserService proService,
                      @Autowired IBusinessUserService businessService) {

       ProUser proUser = proService.create(
               ProUserFactory.getProUser(
                       "Zinhle2",
                       "Ndlovu2",
                       "1997-9-5",
                       "zinhla2@gmail.com",
                       "9709051150087",
                       "zinhle222",
                       "0737656628",
                       "@zinhle2",
                       UserType.PRO

                       )
       );
        BusinessUser businessUser = businessService.create(
                BusinessUserFactory.getBusinessUser(
                "Elihle2",
                        "Zungu2",
                        "2001-8-28",
                        "elihle2@drivenow.com",
                        "0108281150087",
                        "elihlenow",
                        "0743902727",
                        "selihle123",UserType.BUSINESS,
                        "Elihle Now Rentals",
                "ElihleZ2014"
                )
);
        Car car = carService.create(
                CarFactory.getCar(
                        "BMW",
                        "X5",
                        "SUV",
                        BigDecimal.valueOf(1000),
                        5,
                        450.0f,
                        1.6f,
                        "Atomatic",
                        "Reliable SUV",
                        "Durban",
                        true,
                        proUser,
                        businessUser
                )
        );
        // Mock BasicUser
        user = userService.create(
               BasicUserFactory.getBasicUser(
                "Ziyanda",
                "Thusi",
                "2001-7-19",
                "ziyanda@test.com",
                "0107101150087",
                "zioh",
                       "0732345678",
                "zyanda123",
                       UserType.BASIC
                )
);
        // Mock Booking
        booking = bookingService.create(
               BookingFactory.getBooking(
                LocalDate.now(),
                LocalDate.now().plusDays(20),
                BigDecimal.valueOf(1500.00),
                BookingStatus.CONFIRMED,
                       user,
                car

       )
                );
        RentalProviderAccountDetails accountDetails = rentalService.create(
                RentalProviderFactory.getRentalProvider(
                        "Capitec",
                        "zinhle222",
                        "2464567890",
                        "Business Current",
                        proUser,
                        null  // Attach to BusinessUser
                )
        );


       RentalProviderAccountDetails accountDetails1 = rentalService.create(
               RentalProviderFactory.getRentalProvider(
                "Capitec",
                "Elihle Now Rentals",
                "1234567890",
                "Business Current",
                null,
                businessUser  // Attach to BusinessUser
       )
);
        payment2 = paymentService.create(
                PaymentFactory.createPayment(
                        booking,
                        BigDecimal.valueOf(1000.00),
                        PaymentStatus.SUCCESS,
                        LocalDate.now(),
                        user,
                        accountDetails
                )
        );


        payment = paymentService.create(
                PaymentFactory.createPayment(
                booking,
                BigDecimal.valueOf(15000.00),
                PaymentStatus.SUCCESS,
                        LocalDate.now(),
                user,
                accountDetails1
                )
        );
        payment = paymentService.create(payment);
        payment2 = paymentService.create(payment2);
    }

    @Test
    @Order(1)
    void create() {
        Payment saved = service.create(payment);
        Payment added = service.create(payment2);
        assertNotNull(saved);
        assertNotNull(added);
        assertNotNull(saved.getPaymentId());
        assertNotNull(added.getPaymentId());
        assertEquals(BigDecimal.valueOf(1500.00), saved.getAmount());
        assertEquals(BigDecimal.valueOf(1000.00), added.getAmount());
        System.out.println("Created Payment: " + saved);
        System.out.println("Created Payment2: " + added);
    }

    @Test
    @Order(2)
    void read() {
        Payment created = service.create(payment);
        Payment create = service.create(payment2);
        Payment readPayment = service.read(created.getPaymentId());
        Payment readPayment2 = service.read(create.getPaymentId());
        assertNotNull(readPayment);
        assertNotNull(readPayment2);
        assertEquals(payment.getPaymentId(), readPayment.getPaymentId());
        assertEquals(payment2.getPaymentId(), readPayment2.getPaymentId());
    }

    @Test
    @Order(3)
    void update() {
        // Create an updated Payment with new amount and status
        Payment updated = new Payment.Builder()
                .copy(payment)
                .setAmount(BigDecimal.valueOf(20000.00)) // updated amount
                .setPaymentDate(LocalDate.now().plusDays(1)) // updated payment date
                .build();

        Payment result = service.update(updated);

        assertNotNull(result);
        assertEquals(payment.getPaymentId(), result.getPaymentId()); // ID must remain the same
        assertEquals(BigDecimal.valueOf(20000.00), result.getAmount()); // verify updated amount


        // refresh static reference so other tests use the latest object
        payment = result;

        System.out.println("Updated Payment: " + result);

        Payment update = new Payment.Builder()
                .copy(payment2)
                .setAmount(BigDecimal.valueOf(15000.00)) // updated amount
                .setPaymentDate(LocalDate.now().plusDays(2)) // updated payment date
                .build();

        Payment feedback = service.update(update);

        assertNotNull(feedback);
        assertEquals(payment2.getPaymentId(), feedback.getPaymentId()); // ID must remain the same
        assertEquals(BigDecimal.valueOf(15000.00), feedback.getAmount()); // verify updated amount


        // refresh static reference so other tests use the latest object
        payment2 = feedback;

        System.out.println("Updated Payment: " + feedback);
    }

    @Test
    @Order(4)
    void getAll() {
        List<Payment> payments = service.getAll();
        assertNotNull(payments);
        assertFalse(payments.isEmpty());
        System.out.println("Total Payments: " + payments.size());
    }

    @Test
    @Order(5)
    void findByBooking() {
        List<Payment> bookingPayments = service.findByBooking(booking);
        assertNotNull(bookingPayments);
        assertFalse(bookingPayments.isEmpty());
        assertEquals(payment.getPaymentId(), bookingPayments.get(0).getPaymentId());
    }

    @Test
    @Order(6)
    void findByUser() {
        List<Payment> userPayments = service.findByUser(user);
        assertNotNull(userPayments);
        assertFalse(userPayments.isEmpty());
        assertEquals(payment.getPaymentId(), userPayments.get(0).getPaymentId());
    }

    @Test
    @Order(7)
    void delete() {
        service.delete(payment.getPaymentId());
        Payment deleted = service.read(payment.getPaymentId());
        assertNull(deleted);
    }
}
