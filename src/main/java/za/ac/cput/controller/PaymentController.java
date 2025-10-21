package za.ac.cput.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.*;
import za.ac.cput.service.*;
import za.ac.cput.service.Impl.*;



import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "http://localhost:5173")
public class PaymentController {

    @Autowired private PaymentServiceImpl paymentService;
    @Autowired private BookingServiceImpl bookingService;
    @Autowired private BasicUserServiceImpl basicUserService;
    @Autowired private RentalProviderServiceImpl rentalProviderService;

    // === 1. Create Payment ===
    @PostMapping("/make")
    public ResponseEntity<?> makePayment(@RequestParam Long bookingId,
                                         @RequestParam Long userId,
                                         @RequestParam BigDecimal amount,
                                         @RequestParam Long recipientAccountId) {
        try {
            // Validate booking
            Booking booking = bookingService.read(bookingId);
            if (booking == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Booking not found with ID: " + bookingId);
            }

            // Validate user
            BasicUser user = basicUserService.read(userId);
            if (user == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("User not found with ID: " + userId);
            }

            // Validate recipient account (ProUser or BusinessUser)
            RentalProviderAccountDetails recipientAccount = rentalProviderService.read(recipientAccountId);
            if (recipientAccount == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Recipient account not found with ID: " + recipientAccountId);
            }

            // Create payment (status = SUCCESS for now, can be PENDING if waiting for bank confirm)
            Payment payment = paymentService.createPayment(
                    booking,
                    amount,
                    LocalDate.now(),
                    PaymentStatus.SUCCESS,
                    user,
                    recipientAccount
            );

            // Update booking status from PENDING → CONFIRMED
            if (booking.getBookingStatus() == BookingStatus.PENDING) {
                booking.confirmBooking();
                bookingService.update(booking);
            }

            return ResponseEntity.ok(payment);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error processing payment: " + e.getMessage());
        }
    }

    // === 2. Get Payment by ID ===
    @GetMapping("/read/{id}")
    public ResponseEntity<?> getPayment(@PathVariable Long id) {
        Payment payment = paymentService.read(id);
        if (payment == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Payment not found with ID: " + id);
        }
        return ResponseEntity.ok(payment);
    }

    // === 3. Get All Payments ===
    @GetMapping("/all")
    public ResponseEntity<List<Payment>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAll());
    }

    // === 4. Find Payments by Booking ===
    @GetMapping("/byBooking/{bookingId}")
    public ResponseEntity<?> getPaymentsByBooking(@PathVariable Long bookingId) {
        Booking booking = bookingService.read(bookingId);
        if (booking == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking not found");
        }
        return ResponseEntity.ok(paymentService.findByBooking(booking));
    }

    // === 5. Find Payments by User ===
    @GetMapping("/byUser/{userId}")
    public ResponseEntity<?> getPaymentsByUser(@PathVariable Long userId) {
        BasicUser user = basicUserService.read(userId);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }
        return ResponseEntity.ok(paymentService.findByUser(user));
    }

    // === 6. Delete Payment ===
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePayment(@PathVariable Long id) {
        paymentService.delete(id);
        return ResponseEntity.ok("Payment deleted successfully.");
    }
}
