package auca.ac.rw.StudentStudyRoomBookingSystem.repository;

import auca.ac.rw.StudentStudyRoomBookingSystem.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface RoomRepository extends JpaRepository<Room, UUID> {
}
