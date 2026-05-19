package auca.ac.rw.StudentStudyRoomBookingSystem.controller;

import auca.ac.rw.StudentStudyRoomBookingSystem.model.Booking;
import auca.ac.rw.StudentStudyRoomBookingSystem.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    private final BookingService bookingService;

    @GetMapping
    public List<Booking> getAll() {
        return bookingService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Booking create(@RequestBody Booking booking) {
        return bookingService.create(booking);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        bookingService.delete(id);
    }

    @PutMapping("/release/{bookingId}")
    public Booking release(@PathVariable UUID bookingId) {
        return bookingService.release(bookingId);
    }
}
