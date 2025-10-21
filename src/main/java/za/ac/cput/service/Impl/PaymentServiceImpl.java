package za.ac.cput.service.Impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.*;
import za.ac.cput.repository.PaymentRepository;
import za.ac.cput.service.IPaymentService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentServiceImpl implements IPaymentService {

    private final PaymentRepository repository;

    @Autowired
    public PaymentServiceImpl(PaymentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Payment create(Payment payment) {
        return repository.save(payment);
    }

    @Override
    public Payment read(Long paymentId) {
        return repository.findById(paymentId).orElse(null);
    }

    @Override
    public Payment update(Payment payment) {
        return repository.save(payment);
    }

    @Override
    public List<Payment> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long paymentId) {
        repository.deleteById(paymentId);
    }
    @Override
    public Payment createPayment(Booking booking, BigDecimal amount, LocalDate paymentDate, PaymentStatus paymentStatus, BasicUser user,
                                 RentalProviderAccountDetails recipientAccount){
        Payment newPayment = new Payment.Builder()
                .setBooking(booking)
                .setAmount(amount)
                .setPaymentDate(paymentDate)
                .setStatus(paymentStatus)
                .setBasicUser(user)
                .setRecipientAccount(recipientAccount)// attach account
                .build();
        return repository.save(newPayment);
    }

    @Override
    public List<Payment> findByBooking(Booking booking) {
        return repository.findByBooking(booking);
    }

    @Override
    public List<Payment> findByUser(BasicUser user) {
        return repository.findByUser(user);
    }
}
