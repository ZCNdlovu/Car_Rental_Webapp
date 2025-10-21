package za.ac.cput.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.domain.BasicUser;
import za.ac.cput.domain.Booking;
import za.ac.cput.domain.Car;
import za.ac.cput.service.IBasicUserService;
import za.ac.cput.service.IBookingService;
import za.ac.cput.service.ICarService;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/booking")
public class BookingController {

    private final IBookingService bookingService;
    private final IBasicUserService userService;
    private final ICarService carService;

    @Autowired
    public BookingController(IBookingService bookingService,
                             IBasicUserService userService,
                             ICarService carService) {
        this.bookingService = bookingService;
        this.userService = userService;
        this.carService = carService;
    }

    // ==== CRUD ====

    @PostMapping("/create")
    public ResponseEntity<Booking> create(@RequestBody Booking booking) {
        Booking created = bookingService.create(booking);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/read/{id}")
    public ResponseEntity<Booking> read(@PathVariable Long id) {
        Booking booking = bookingService.read(id);
        return booking != null
                ? ResponseEntity.ok(booking)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("/update")
    public ResponseEntity<Booking> update(@RequestBody Booking booking) {
        Booking updated = bookingService.update(booking);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Booking>> getAll() {
        return ResponseEntity.ok(bookingService.getAll());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookingService.delete(id);
        return ResponseEntity.ok().build();
    }

    // ==== Booking workflow ====

    @PostMapping("/createBooking")
    public ResponseEntity<?> createBooking(@RequestParam Long userId,
                                           @RequestParam Long carId,
                                           @RequestParam String startDate,
                                           @RequestParam String endDate) {
        BasicUser user = userService.read(userId);
        Car car = carService.read(carId);

        if (user == null || car == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid User ID or Car ID.");
        }

        Booking booking = bookingService.createBooking(
                user, car,
                LocalDate.parse(startDate),
                LocalDate.parse(endDate)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }

    @PutMapping("/confirm/{id}")
    public ResponseEntity<?> confirmBooking(@PathVariable Long id) {
        Booking booking = bookingService.confirmBooking(id);
        return booking != null
                ? ResponseEntity.ok(booking)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking not found");
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id) {
        Booking booking = bookingService.cancelBooking(id);
        return booking != null
                ? ResponseEntity.ok(booking)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking not found");
    }

    @PutMapping("/complete/{id}")
    public ResponseEntity<?> completeBooking(@PathVariable Long id) {
        Booking booking = bookingService.completeBooking(id);
        return booking != null
                ? ResponseEntity.ok(booking)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking not found");
    }
}

