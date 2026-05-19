package auca.ac.rw.StudentStudyRoomBookingSystem.repository;

import auca.ac.rw.StudentStudyRoomBookingSystem.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {
}
