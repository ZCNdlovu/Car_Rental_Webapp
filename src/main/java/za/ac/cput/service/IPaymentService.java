package za.ac.cput.service;

import za.ac.cput.domain.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface IPaymentService extends IService<Payment, Long> {
    void delete(Long paymentId);
    List<Payment> findByBooking(Booking bookingId);
    List<Payment> findByUser(BasicUser basicUserId);
    Payment createPayment(Booking booking, BigDecimal amount, LocalDate paymentDate, PaymentStatus paymentStatus, BasicUser user,
                          RentalProviderAccountDetails recipientAccount);

}
