package auca.ac.rw.StudentStudyRoomBookingSystem.service;

import auca.ac.rw.StudentStudyRoomBookingSystem.model.Booking;
import auca.ac.rw.StudentStudyRoomBookingSystem.model.Room;
import auca.ac.rw.StudentStudyRoomBookingSystem.repository.BookingRepository;
import auca.ac.rw.StudentStudyRoomBookingSystem.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public List<Booking> getAll() {
        return bookingRepository.findAll();
    }

    public Booking create(Booking booking) {
        Room room = roomRepository.findById(booking.getRoom().getId())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        if (!room.getAvailable()) {
            throw new RuntimeException("Room is not available for booking");
        }

        room.setAvailable(false);
        roomRepository.save(room);

        booking.setRoom(room);
        booking.setReleased(false);
        return bookingRepository.save(booking);
    }

    public Booking release(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + bookingId));

        booking.setReleased(true);

        Room room = booking.getRoom();
        room.setAvailable(true);
        roomRepository.save(room);

        return bookingRepository.save(booking);
    }

    public void delete(UUID id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + id));

        Room room = booking.getRoom();
        room.setAvailable(true);
        roomRepository.save(room);

        bookingRepository.deleteById(id);
    }
}
