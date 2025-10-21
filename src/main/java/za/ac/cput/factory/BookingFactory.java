package za.ac.cput.factory;

import za.ac.cput.domain.Booking;
import za.ac.cput.domain.BookingStatus;
import za.ac.cput.domain.BasicUser;
import za.ac.cput.domain.Car;
import za.ac.cput.util.Helper;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BookingFactory {

    public static Booking getBooking( LocalDate startDate, LocalDate endDate,
                                     BigDecimal totalPrice, BookingStatus bookingStatus,
                                     BasicUser basicUser, Car car) {
        if (startDate == null || endDate == null || !Helper.isValidBookingDates(startDate, endDate) ||
                basicUser == null || car == null) {
            return null;
        }

        // Auto calculate total price: days * pricePerDay of the car
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
        BigDecimal calculatedTotalPrice = totalPrice.multiply(BigDecimal.valueOf(daysBetween));

        // Create Booking instance using Builder
        return new Booking.Builder()
                .setStartDate(startDate)
                .setEndDate(endDate)
                .setTotalPrice(calculatedTotalPrice)
                .setBookingStatus(bookingStatus)
                .setBasicUser(basicUser)
                .setCar(car)
                .build();
    }
}
