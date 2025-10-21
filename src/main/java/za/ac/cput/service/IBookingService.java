package za.ac.cput.service;

import za.ac.cput.domain.*;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IBookingService extends IService<Booking, Long> {


    void delete(Long bookingId);

    Booking createBooking(BasicUser basicUser, Car car, LocalDate startDate, LocalDate endDate);

    Booking confirmBooking(Long bookingId);

    Booking cancelBooking(Long bookingId);

    Booking completeBooking(Long bookingId);




}
