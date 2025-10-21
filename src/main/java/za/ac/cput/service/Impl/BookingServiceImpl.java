package za.ac.cput.service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.domain.*;
import za.ac.cput.repository.BookingRepository;
import za.ac.cput.service.IBookingService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl implements IBookingService {

    private BookingRepository repository;

    @Autowired
    public BookingServiceImpl(BookingRepository repository) {
        this.repository = repository;
    }

    @Override
    public Booking create(Booking booking) {
        return repository.save(booking);
    }

    @Override
    public Booking read(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Booking update(Booking booking) {
        return repository.save(booking);
    }

    @Override
    public List<Booking> getAll() {
        return repository.findAll();
    }

    @Override
    public void delete(Long bookingId) {
        repository.deleteById(bookingId);
    }

    @Override
    public Booking createBooking(BasicUser basicUser, Car car, LocalDate startDate, LocalDate endDate) {
        Booking booking = new Booking.Builder()
                .setBasicUser(basicUser)
                .setCar(car)
                .setStartDate(startDate)
                .setEndDate(endDate)
                .setBookingStatus(BookingStatus.PENDING)
                .build();
        return repository.save(booking);
    }

    @Override
    public Booking confirmBooking(Long bookingId) {
        Booking booking = read(bookingId);
        if (booking != null) {
            booking.confirmBooking();
            return repository.save(booking);
        }
        return null;
    }

    @Override
    public Booking cancelBooking(Long bookingId) {
        Booking booking = read(bookingId);
        if (booking != null) {
            booking.cancelBooking();
            return repository.save(booking);
        }
        return null;
    }

    @Override
    public Booking completeBooking(Long bookingId) {
        Booking booking = read(bookingId);
        if (booking != null) {
            booking.completeBooking();
            return repository.save(booking);
        }
        return null;
    }

}
