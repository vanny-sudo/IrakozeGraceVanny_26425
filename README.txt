         STUDENT STUDY ROOM BOOKING SYSTEM

PROJECT 

This system allows students to book study rooms in a university settings.
It consists of two separate projects:

  1. BACKEND  — Spring Boot REST API 
  2. FRONTEND — React.js app composed of Vite, Axios and React Router DOM


FinalExam 

For BACKEND
  StudentStudyRoomBookingSystem/
    StudentStudyRoomBookingSystem/        Spring Boot Backend

For FRONTEND
  Frontend/
  StudentStudyRoomBookingSystem/             React js


STEP 1 — SET UP THE DATABASE (PostgreSQL)

1.  I have Created the database:

   CREATE DATABASE student_room_booking;

2.- Username : postgres
   - Password : admin

   Changed these two lines in Application Properties:
     spring.datasource.username=postgres
     spring.datasource.password=admin

3. The tables (rooms, bookings) are created AUTOMATICALLY by Spring Boot
   on first run.

ROOMS
INSERT INTO rooms (id, name, capacity, location, available) VALUES
  (gen_random_uuid(), 'Library Room A',       10, 'Library Building, Floor 1',    true),
  (gen_random_uuid(), 'Library Room B',        8, 'Library Building, Floor 1',    true),
  (gen_random_uuid(), 'Science Lab Room 1',   20, 'Science Block, Floor 2',       true),
  (gen_random_uuid(), 'ICT Lab Room 3',       15, 'ICT Block, Floor 1',           true),
  (gen_random_uuid(), 'Quiet Study Room',      6, 'Main Block, Floor 3',          true),
  (gen_random_uuid(), 'Group Study Hall',     30, 'Student Centre, Ground Floor', true);

SELECT id, name, capacity, location, available 
FROM rooms;

SELECT column_name 
FROM information_schema.columns 
WHERE table_name = 'bookings';


INSERT INTO bookings (id, student_name, studentid, room_id, booking_date, released)
SELECT gen_random_uuid(), 'Alice Uwimana', 'STU2024001', id, '2025-07-15', false
FROM rooms WHERE name = 'Library Room A';

INSERT INTO bookings (id, student_name, studentid, room_id, booking_date, released)
SELECT gen_random_uuid(), 'Bob Nkurunziza', 'STU2024002', id, '2025-07-16', false
FROM rooms WHERE name = 'Library Room B';

INSERT INTO bookings (id, student_name, studentid, room_id, booking_date, released)
SELECT gen_random_uuid(), 'Claire Mukamana', 'STU2024003', id, '2025-07-17', true
FROM rooms WHERE name = 'Science Lab Room 1';


SELECT 
  b.id,
  b.student_name,
  b.student_id,
  r.name AS room_name,
  b.booking_date,
  b.released
FROM bookings b
JOIN rooms r ON b.room_id = r.id;


UPDATE rooms 
SET available = false
WHERE id IN (
  SELECT room_id FROM bookings WHERE released = false
);


SELECT * FROM rooms WHERE available = true;

SELECT * FROM bookings WHERE released = false;

UPDATE bookings SET released = true WHERE id = '26425';
UPDATE rooms SET available = true 
WHERE id = (SELECT room_id FROM bookings WHERE id = '26425');

DELETE FROM bookings;

UPDATE rooms SET available = true;

DELETE FROM bookings;
DELETE FROM rooms;

SELECT id, student_name, studentid, released FROM bookings;

-- Release a booking (use the UUID from the id column, NOT the studentid)
UPDATE bookings SET released = true 
WHERE id = '5797e435-633b-4936-a1dd-6caab9bb76c0';

-- Also make the room available again
UPDATE rooms SET available = true 
WHERE id = (
  SELECT room_id FROM bookings 
  WHERE id = '5797e435-633b-4936-a1dd-6caab9bb76c0'
);



