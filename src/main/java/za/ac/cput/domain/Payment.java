package za.ac.cput.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @ManyToOne
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking; // payment is tied to a booking

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate paymentDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status = PaymentStatus.PENDING;

    @ManyToOne
    @JoinColumn(name = "basic_user_id", nullable = false)
    private BasicUser user;

    @ManyToOne
    @JoinColumn(name = "account_details_id", nullable = false)
    private RentalProviderAccountDetails recipientAccount;

    protected Payment() {}

    private Payment(Builder builder) {
        this.paymentId = builder.paymentId;
        this.booking = builder.booking;
        this.amount = builder.amount;
        this.paymentDate = builder.paymentDate != null ? builder.paymentDate : LocalDate.now();
        this.status = builder.status != null ? builder.status : PaymentStatus.PENDING;
        this.user = builder.user;
        this.recipientAccount = builder.recipientAccount;


        // ✅ Auto-set amount based on booking totalPrice
        if (booking != null) {
            this.amount = booking.getTotalPrice();
        } else {
            this.amount = BigDecimal.ZERO;
        }
    }

    // ===== Business Logic =====
    public void markSuccess() { this.status = PaymentStatus.SUCCESS; }
    public void markFailed() { this.status = PaymentStatus.FAILED; }

    // ===== Getters =====
    public Long getPaymentId() { return paymentId; }
    public Booking getBooking() { return booking; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public PaymentStatus getStatus() { return status; }
    public BasicUser getUser(){ return user; }
    public RentalProviderAccountDetails getRecipientAccount() { return recipientAccount; }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId=" + paymentId +
                ", bookingId=" + (booking != null ? booking.getBookingId() : "null") +
                ", amount=" + amount +
                ", paymentDate=" + paymentDate +
                ", status=" + status +
                ", user=" + user +
                ", recipientAccountId=" + recipientAccount +
                '}';
    }

    // ===== Builder =====
    public static class Builder {
        private Long paymentId;
        private Booking booking;
        private BigDecimal amount;
        private LocalDate paymentDate;
        private PaymentStatus status;
        private BasicUser user;
        private RentalProviderAccountDetails recipientAccount;

        public Builder setPaymentId(Long paymentId) { this.paymentId = paymentId; return this; }
        public Builder setBooking(Booking booking) { this.booking = booking; return this; }
        public Builder setAmount(BigDecimal amount) { this.amount = amount; return this; }
        public Builder setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; return this; }
        public Builder setStatus(PaymentStatus status) { this.status = status; return this; }
        public Builder setBasicUser(BasicUser user) { this.user = user; return this; }
        public Builder setRecipientAccount(RentalProviderAccountDetails recipientAccount) { this.recipientAccount = recipientAccount; return this; }

        public Builder copy (Payment payment) {
            this.paymentId = payment.paymentId;
            this.booking = payment.booking;
            this.amount = payment.amount;
            this.paymentDate = payment.paymentDate;
            this.status = payment.status;
            this.user = payment.user;
            this.recipientAccount = payment.recipientAccount;
            return this;
        }
        public Payment build() {
            if (booking == null || recipientAccount == null) {
                throw new IllegalArgumentException("Payment must be linked to a booking and a recipient account.");
            }
            return new Payment(this);
        }
    }
}
