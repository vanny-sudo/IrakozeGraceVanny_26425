package auca.ac.rw.StudentStudyRoomBookingSystem.service;

import auca.ac.rw.StudentStudyRoomBookingSystem.model.Room;
import auca.ac.rw.StudentStudyRoomBookingSystem.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;

    public List<Room> getAll() {
        return roomRepository.findAll();
    }

    public Room getById(UUID id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found: " + id));
    }

    public Room create(Room room) {
        return roomRepository.save(room);
    }

    public Room update(UUID id, Room updated) {
        Room room = getById(id);
        room.setName(updated.getName());
        room.setCapacity(updated.getCapacity());
        room.setLocation(updated.getLocation());
        room.setAvailable(updated.getAvailable());
        return roomRepository.save(room);
    }

    public void delete(UUID id) {
        roomRepository.deleteById(id);
    }
}
