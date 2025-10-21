package za.ac.cput.factory;

import za.ac.cput.domain.*;
import za.ac.cput.domain.PaymentStatus;
import za.ac.cput.domain.RentalProviderAccountDetails;
import za.ac.cput.util.Helper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PaymentFactory {

    // Creating a payment instance for a booking
    public static Payment createPayment(Booking booking, BigDecimal amount,PaymentStatus paymentStatus,  LocalDate paymentDate, BasicUser user,
                                        RentalProviderAccountDetails recipientAccount) {
        if (booking == null || amount == null || recipientAccount == null|| paymentDate == null || user == null) {
            return null; // Return null if required fields are missing
        }

        // Automatically calculate the payment date


        // Create Payment instance using Builder
        return new Payment.Builder()
                .setBooking(booking)
                .setAmount(amount)
                .setPaymentDate(paymentDate)
                .setStatus(paymentStatus)// Default status is PENDING
                .setBasicUser(user)
                .setRecipientAccount(recipientAccount)
                .build();
    }

    // Helper method to update the status of a payment
    public static Payment updatePaymentStatus(Payment payment, PaymentStatus status) {
        if (payment == null || status == null) {
            return null;
        }

        return new Payment.Builder()
                .setPaymentId(payment.getPaymentId())
                .setBooking(payment.getBooking())
                .setAmount(payment.getAmount())
                .setPaymentDate(payment.getPaymentDate())
                .setStatus(payment.getStatus())  // Update the status
                .setBasicUser(payment.getUser())
                .setRecipientAccount(payment.getRecipientAccount())
                .build();
    }
}
