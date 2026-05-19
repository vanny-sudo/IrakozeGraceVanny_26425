package auca.ac.rw.StudentStudyRoomBookingSystem.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "student_name")
    private String studentName;

    @Column(name = "studentid")
    private String studentID;

    @ManyToOne
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Column(name = "booking_date")
    private String bookingDate;

    private Boolean released = false;
}
