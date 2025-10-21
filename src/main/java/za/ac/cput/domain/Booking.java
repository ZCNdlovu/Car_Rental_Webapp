package za.ac.cput.domain;


import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus bookingStatus = BookingStatus.PENDING;

    @ManyToOne(optional = false)
    private BasicUser basicUser;

    @ManyToOne(optional = false)
    private Car car;

    protected Booking() {}

    private Booking(Builder builder) {
        this.bookingId = builder.bookingId;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.totalPrice = builder.totalPrice;
        this.car = builder.car;
        this.basicUser = builder.basicUser;
        this.bookingStatus = builder.bookingStatus != null ? builder.bookingStatus : BookingStatus.PENDING;

        // ✅ Auto-calculate total price
        this.totalPrice = calculateTotalPrice();
    }

    // ===== Business Logic =====
    private BigDecimal calculateTotalPrice() {
        if (startDate != null && endDate != null && car != null && car.getPricePerDay() != null) {
            long days = ChronoUnit.DAYS.between(startDate, endDate);
            if (days <= 0) {
                throw new IllegalArgumentException("End date must be after start date.");
            }
            return car.getPricePerDay().multiply(BigDecimal.valueOf(days));
        }
        return BigDecimal.ZERO;
    }

    public void confirmBooking() { this.bookingStatus = BookingStatus.CONFIRMED; }
    public void cancelBooking() { this.bookingStatus = BookingStatus.CANCELLED; }
    public void completeBooking() { this.bookingStatus = BookingStatus.COMPLETED; }

    // ===== Getters =====
    public Long getBookingId() { return bookingId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public BookingStatus getBookingStatus() { return bookingStatus; }
    public BasicUser getBasicUser() { return basicUser; }
    public Car getCar() { return car; }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", totalPrice=" + totalPrice +
                ", bookingStatus=" + bookingStatus +
                ", basicUserId=" + (basicUser != null ? basicUser.getBasicUserId() : "null") +
                ", carId=" + (car != null ? car.getCarId() : "null") +
                '}';
    }

    // ===== Builder =====
    public static class Builder {
        private Long bookingId;
        private LocalDate startDate;
        private LocalDate endDate;
        private BigDecimal totalPrice;
        private BookingStatus bookingStatus;
        private BasicUser basicUser;
        private Car car;

        public Builder setBookingId(Long bookingId) { this.bookingId = bookingId; return this; }
        public Builder setStartDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public Builder setEndDate(LocalDate endDate) { this.endDate = endDate; return this; }
        public Builder setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; return this; }
        public Builder setBookingStatus(BookingStatus bookingStatus) { this.bookingStatus = bookingStatus; return this; }
        public Builder setBasicUser(BasicUser basicUser) { this.basicUser = basicUser; return this; }
        public Builder setCar(Car car) { this.car = car; return this; }
        public Builder calculateTotalPrice() {
            if (startDate != null && endDate != null && car != null && car.getPricePerDay() != null) {
                long days = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
                if (days <= 0) days = 1; // at least 1 day
                this.totalPrice = car.getPricePerDay().multiply(BigDecimal.valueOf(days));
            }
            return this;
        }
        public Builder copy(Booking booking){
            this.bookingId = booking.bookingId;
            this.startDate = booking.startDate;
            this.endDate = booking.endDate;
            this.totalPrice = booking.totalPrice;
            this.bookingStatus = booking.bookingStatus;
            this.car = booking.car;
            this.basicUser = booking.basicUser;
            return this;
        }
        public Booking build() {
            if (startDate == null || endDate == null || car == null || basicUser == null) {
                throw new IllegalArgumentException("Booking requires startDate, endDate, car, and basicUser.");
            }
            return new Booking(this);
        }
    }
}
