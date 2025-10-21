package za.ac.cput.service.Impl;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.domain.*;
import za.ac.cput.factory.*;
import za.ac.cput.service.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BookingServiceImplTest {

    @Autowired
    private IBookingService bookingUserService;

 private static Booking booking;
    @BeforeAll
     static void setUp( @Autowired IBookingService bookingService,

    @Autowired IBasicUserService userService,

    @Autowired ICarService carService,

    @Autowired IProUserService proService,
    @Autowired IBusinessUserService businessService) {

        // Create a test user
       BasicUser basicUser = userService.create(
                BasicUserFactory.getBasicUser(
                "Asanda",
                "Ndlovu",
                "1998-01-01",
                "asanda@gmail.com",
                "9801011234088",
                "asandar",
                "0732345678", "asand1234",
                        UserType.BASIC
                )
        );
       ProUser proUser = proService.create(
                ProUserFactory.getProUser(
                "Michaels ",
                "Smith",
                "1990-3-20",
                "michaels@test.com",
                "9003201234089",
                "mikelsmith22",
                "0823456789",
                "propass22",
                        UserType.PRO
                )
        );
       BusinessUser businessUser = businessService.create(
                BusinessUserFactory.getBusinessUser(
                        "Zamandlovu",
                        "Ndlovu",
                        "1992-18-05",
                        "zamand222@gmail.com",
                        "9212054567089",
                        "Zamandl222",
                        "0717458901",
                        "Zndlovu2222",UserType.BUSINESS,
                        "Ndlovu Zama2222",
                        "ZCNdl212345"
                )
        );
        // Create a test car
       Car car = carService.create(
                CarFactory.getCar(
                "Toyota",
                "Corolla",
                "Sedan",
                BigDecimal.valueOf(500),
                5,
                450.0f,
                1.6f,
                "Manual",
                "Reliable sedan",
                "Cape Town",
                true,
                        proUser,
                        businessUser
                        )
       );

        // Create a booking (Pending by default)
        booking = bookingService.create(
                BookingFactory.getBooking(
                LocalDate.now(),
                LocalDate.now().plusDays(3),
                        BigDecimal.valueOf(2000.00),
                        BookingStatus.PENDING,
                basicUser,
                car
                )
        );
     booking = bookingService.create(booking);
    }

    @Test
    @Order(1)
    void create() {
        Booking saved = bookingUserService.create(booking);
        assertNotNull(saved);
        assertNotNull(saved.getBookingId());
        assertEquals(BookingStatus.PENDING, saved.getBookingStatus());
        System.out.println("Created: " + saved);
        System.out.println("Created Booking: " + saved);

    }

    @Test
    @Order(2)
    void read() {
        Booking created = bookingUserService.create(booking);
        Booking readBooking = bookingUserService.read(created.getBookingId());
        assertNotNull(readBooking);
        assertEquals(booking.getBookingId(), readBooking.getBookingId());
    }

    @Test
    @Order(3)
    void update() {
        Booking updated = new Booking.Builder()
                .copy(booking)
                .setEndDate(LocalDate.now().plusDays(5))
                .build();

        Booking result = bookingUserService.update(updated);
        assertNotNull(result);
        assertEquals(LocalDate.now().plusDays(5), result.getEndDate());

        booking = result;
    }

    @Test
    @Order(4)
    void getAll() {
        List<Booking> bookings = bookingUserService.getAll();
        assertNotNull(bookings);
        assertFalse(bookings.isEmpty());
        System.out.println("Total bookings: " + bookings.size());
    }

    @Test
    @Order(5)
    void confirmBooking() {
        Booking confirmed = bookingUserService.confirmBooking(booking.getBookingId());
        assertNotNull(confirmed);
        assertEquals(BookingStatus.CONFIRMED, confirmed.getBookingStatus());
        booking = confirmed;
    }

    @Test
    @Order(6)
    void cancelBooking() {
        Booking cancelled = bookingUserService.cancelBooking(booking.getBookingId());
        assertNotNull(cancelled);
        assertEquals(BookingStatus.CANCELLED, cancelled.getBookingStatus());
        booking = cancelled;
    }

    @Test
    @Order(7)
    void completeBooking() {
        // Reset booking to CONFIRMED so it can be completed
        booking = bookingUserService.confirmBooking(booking.getBookingId());

        Booking completed = bookingUserService.completeBooking(booking.getBookingId());
        assertNotNull(completed);
        assertEquals(BookingStatus.COMPLETED, completed.getBookingStatus());
        booking = completed;
    }



    @Test
    @Order(8)
    void delete() {
        bookingUserService.delete(booking.getBookingId());
        Booking deleted = bookingUserService.read(booking.getBookingId());
        assertNull(deleted);
    }
}