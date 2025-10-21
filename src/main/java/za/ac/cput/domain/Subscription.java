package za.ac.cput.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "subscription")
public class Subscription {

    public static final BigDecimal FIXED_AMOUNT = BigDecimal.valueOf(300.00);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long subscriptionId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount = FIXED_AMOUNT; // always R300

    @Column(nullable = false)
    private LocalDate paymentDate;

    @Column(nullable = false)
    private LocalDate nextDueDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubscriptionStatus status = SubscriptionStatus.PENDING;

    // ✅ Either ProUser or BusinessUser
    @ManyToOne
    @JoinColumn(name = "pro_user_id")
    private ProUser proUser;

    @ManyToOne
    @JoinColumn(name = "business_user_id")
    private BusinessUser businessUser;
    // ✅ Helper methods
    public boolean isExpired() {
        return nextDueDate.isBefore(LocalDate.now());
    }

    public boolean isActive() {
        return status == SubscriptionStatus.ACTIVE && !isExpired();
    }

    // ===== Constructors =====
    protected Subscription() {}

    private Subscription(Builder builder) {
        this.subscriptionId = builder.subscriptionId;
        this.amount = FIXED_AMOUNT; // enforce fixed R300
        this.paymentDate = builder.paymentDate;
        this.nextDueDate = builder.nextDueDate;
        this.status = builder.status != null ? builder.status : SubscriptionStatus.PENDING;
        this.proUser = builder.proUser;
        this.businessUser = builder.businessUser;
    }

    // ===== Getters =====
    public Long getSubscriptionId() { return subscriptionId; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public LocalDate getNextDueDate() { return nextDueDate; }
    public SubscriptionStatus getStatus() { return status; }
    public ProUser getProUser() { return proUser; }
    public BusinessUser getBusinessUser() { return businessUser; }

    // ===== Status Methods =====
    public void activate() { this.status = SubscriptionStatus.ACTIVE; }
    public void expire() { this.status = SubscriptionStatus.EXPIRED; }
    public void cancel() { this.status = SubscriptionStatus.CANCELLED; }

    @Override
    public String toString() {
        return "Subscription{" +
                "subscriptionId=" + subscriptionId +
                ", amount=" + amount +
                ", paymentDate=" + paymentDate +
                ", nextDueDate=" + nextDueDate +
                ", status=" + status +
                ", proUserId=" + (proUser != null ? proUser.getProUserId() : "null") +
                ", businessUserId=" + (businessUser != null ? businessUser.getBusinessUserId() : "null") +
                '}';
    }

    // ===== Builder =====
    public static class Builder {
        private Long subscriptionId;
        private LocalDate paymentDate;
        private LocalDate nextDueDate;
        private SubscriptionStatus status;
        private ProUser proUser;
        private BusinessUser businessUser;

        public Builder setSubscriptionId(Long subscriptionId) { this.subscriptionId = subscriptionId; return this; }
        public Builder setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; return this; }
        public Builder setNextDueDate(LocalDate nextDueDate) { this.nextDueDate = nextDueDate; return this; }
        public Builder setStatus(SubscriptionStatus status) { this.status = status; return this; }
        public Builder setProUser(ProUser proUser) { this.proUser = proUser; return this; }
        public Builder setBusinessUser(BusinessUser businessUser) { this.businessUser = businessUser; return this; }

        public Builder copy(Subscription subscription){
            this.subscriptionId = subscription.subscriptionId;
            this.paymentDate = subscription.paymentDate;
            this.nextDueDate = subscription.nextDueDate;
            this.status = subscription.status;
            this.proUser = subscription.proUser;
            this.businessUser = subscription.businessUser;
            return this;
        }
        public Subscription build() {
            if (proUser == null && businessUser == null) {
                throw new IllegalArgumentException("Subscription must belong to either a ProUser or BusinessUser.");
            }
            return new Subscription(this);
        }
    }
}
