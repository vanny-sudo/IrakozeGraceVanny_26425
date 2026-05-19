import { useEffect, useState } from 'react';
import { useNavigate, useSearchParams } from 'react-router-dom';
import { getAllRooms } from '../api/roomApi';
import { createBooking } from '../api/bookingApi';

const emptyForm = { studentName: '', studentID: '', roomId: '', bookingDate: '' };

export default function BookingForm() {
  const [searchParams] = useSearchParams();
  const [rooms, setRooms]     = useState([]);
  const [form, setForm]       = useState({ ...emptyForm, roomId: searchParams.get('roomId') || '' });
  const [success, setSuccess] = useState('');
  const [error, setError]     = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    getAllRooms().then((res) => setRooms(res.data));
  }, []);

  const handleChange = (e) =>
    setForm((prev) => ({ ...prev, [e.target.name]: e.target.value }));

  const handleSubmit = async (e) => {
    e.preventDefault();
    setSuccess('');
    setError('');
    try {
      await createBooking({
        studentName: form.studentName,
        studentID:   form.studentID,
        bookingDate: form.bookingDate,
        room: { id: form.roomId },
      });
      setSuccess('Booking confirmed successfully!');
      setForm(emptyForm);
    } catch (err) {
      setError(err.response?.data?.message || 'Room is not available or an error occurred.');
    }
  };

  return (
    <div style={{ padding: '2rem', maxWidth: '900px', margin: '0 auto' }}>
      <div style={styles.card}>
        <h2 style={styles.cardTitle}>Book a Study Room</h2>

        {success && <p style={styles.success}>{success}</p>}
        {error   && <p style={styles.error}>{error}</p>}

        <form onSubmit={handleSubmit} style={styles.form}>
          <div style={styles.field}>
            <label style={styles.label}>Full Name</label>
            <input
              style={styles.input}
              name="studentName"
              placeholder="e.g: vanny grace"
              value={form.studentName}
              onChange={handleChange}
              required
            />
          </div>

          <div style={styles.field}>
            <label style={styles.label}>Student ID</label>
            <input
              style={styles.input}
              name="studentID"
              placeholder=""
              value={form.studentID}
              onChange={handleChange}
              required
            />
          </div>

          <div style={styles.field}>
            <label style={styles.label}>Room</label>
            <select
              style={styles.input}
              name="roomId"
              value={form.roomId}
              onChange={handleChange}
              required
            >
              <option value="">-- Select a Room --</option>
              {rooms.filter((r) => r.available).map((r) => (
                <option key={r.id} value={r.id}>
                  {r.name} — {r.location} (Capacity: {r.capacity})
                </option>
              ))}
            </select>
          </div>

          <div style={styles.field}>
            <label style={styles.label}>Booking Date</label>
            <input
              style={styles.input}
              name="bookingDate"
              type="date"
              value={form.bookingDate}
              onChange={handleChange}
              required
            />
          </div>

          <div style={styles.actions}>
            <button type="submit" style={styles.btnPrimary}>Confirm Booking</button>
            <button type="button" style={styles.btnSecondary} onClick={() => navigate('/bookings')}>
              View All Bookings
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}

const styles = {
  card:        { background: '#fff', borderRadius: '10px', padding: '1.5rem 2rem', boxShadow: '0 2px 10px rgba(0,0,0,0.08)' },
  cardTitle:   { fontSize: '1.1rem', fontWeight: '700', marginBottom: '1.2rem', color: '#1a1a2e' },
  form:        { display: 'flex', flexDirection: 'column', gap: '1rem', maxWidth: '460px' },
  field:       { display: 'flex', flexDirection: 'column', gap: '0.3rem' },
  label:       { fontSize: '0.88rem', fontWeight: '600', color: '#444' },
  input:       { padding: '0.55rem 0.8rem', border: '1px solid #ccc', borderRadius: '5px', fontSize: '0.92rem' },
  actions:     { display: 'flex', gap: '0.8rem', marginTop: '0.4rem' },
  btnPrimary:  { background: '#1a1a2e', color: '#fff', border: 'none', borderRadius: '5px', padding: '0.5rem 1.2rem', cursor: 'pointer', fontSize: '0.9rem' },
  btnSecondary:{ background: '#e0e0e0', color: '#333', border: 'none', borderRadius: '5px', padding: '0.5rem 1.2rem', cursor: 'pointer', fontSize: '0.9rem' },
  success:     { background: '#d4edda', color: '#155724', border: '1px solid #c3e6cb', borderRadius: '5px', padding: '0.6rem 1rem', marginBottom: '0.5rem' },
  error:       { background: '#fdecea', color: '#c0392b', border: '1px solid #f5c6cb', borderRadius: '5px', padding: '0.6rem 1rem', marginBottom: '0.5rem' },
};
