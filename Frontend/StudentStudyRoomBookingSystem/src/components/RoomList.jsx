import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getAllRooms, createRoom } from '../api/roomApi';
const emptyForm = { name: '', capacity: '', location: '', available: true };

export default function RoomList() {
  const [rooms, setRooms]   = useState([]);
  const [form, setForm]     = useState(emptyForm);
  const [success, setSuccess] = useState('');
  const [error, setError]   = useState('');
  const navigate = useNavigate();

  const fetchRooms = () => getAllRooms().then((res) => setRooms(res.data));

  useEffect(() => { fetchRooms(); }, []);

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    setForm((prev) => ({ ...prev, [name]: type === 'checkbox' ? checked : value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');
    try {
      await createRoom({ ...form, capacity: Number(form.capacity) });
      setSuccess('Room added successfully!');
      setForm(emptyForm);
      fetchRooms();
    } catch (err) {
      const msg = err.response?.data?.message
        || err.response?.data
        || err.message
        || 'Failed to add room.';
      setError(`Error: ${msg}`);
    }
  };

  return (
    <div style={{ padding: '2rem', maxWidth: '900px', margin: '0 auto' }}>

      {/* ── Add Room Form ── */}
      <div style={styles.card}>
        <h2 style={styles.cardTitle}>Add New Room</h2>
        {success && <p style={styles.success}>{success}</p>}
        {error   && <p style={styles.error}>{error}</p>}
        <form onSubmit={handleSubmit} style={styles.form}>
          <input
            style={styles.input}
            name="name"
            placeholder="Room Name (e.g. Library Room A)"
            value={form.name}
            onChange={handleChange}
            required
          />
          <input
            style={styles.input}
            name="capacity"
            type="number"
            placeholder="Capacity"
            value={form.capacity}
            onChange={handleChange}
            required
          />
          <input
            style={styles.input}
            name="location"
            placeholder="Location (e.g. Block B, Floor 2)"
            value={form.location}
            onChange={handleChange}
            required
          />
          <label style={styles.checkLabel}>
            <input
              name="available"
              type="checkbox"
              checked={form.available}
              onChange={handleChange}
            />
            &nbsp; Available for booking
          </label>
          <button type="submit" style={styles.btnPrimary}>Add Room</button>
        </form>
      </div>

      {/* ── Rooms Table ── */}
      <div style={styles.card}>
        <h2 style={styles.cardTitle}>All Study Rooms</h2>
        <table style={styles.table}>
          <thead>
            <tr style={styles.thead}>
              <th style={styles.th}>Name</th>
              <th style={styles.th}>Capacity</th>
              <th style={styles.th}>Location</th>
              <th style={styles.th}>Available</th>
              <th style={styles.th}>Action</th>
            </tr>
          </thead>
          <tbody>
            {rooms.length === 0 ? (
              <tr><td colSpan={5} style={styles.empty}>No rooms found.</td></tr>
            ) : (
              rooms.map((room) => (
                <tr key={room.id} style={styles.tr}>
                  <td style={styles.td}>{room.name}</td>
                  <td style={styles.td}>{room.capacity}</td>
                  <td style={styles.td}>{room.location}</td>
                  <td style={styles.td}>
                    <span style={room.available ? styles.badgeYes : styles.badgeNo}>
                      {room.available ? 'Yes' : 'No'}
                    </span>
                  </td>
                  <td style={styles.td}>
                    <button
                      style={room.available ? styles.btnPrimary : styles.btnDisabled}
                      disabled={!room.available}
                      onClick={() =>
                        navigate(`/bookings/new?roomId=${room.id}&roomName=${encodeURIComponent(room.name)}`)
                      }
                    >
                      Book
                    </button>
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}

const styles = {
  card:       { background: '#fff', borderRadius: '10px', padding: '1.5rem 2rem', marginBottom: '1.5rem', boxShadow: '0 2px 10px rgba(0,0,0,0.08)' },
  cardTitle:  { fontSize: '1.1rem', fontWeight: '700', marginBottom: '1rem', color: '#1a1a2e' },
  form:       { display: 'flex', flexWrap: 'wrap', gap: '0.7rem', alignItems: 'center' },
  input:      { padding: '0.5rem 0.8rem', border: '1px solid #ccc', borderRadius: '5px', fontSize: '0.9rem', minWidth: '180px', flex: '1' },
  checkLabel: { fontSize: '0.9rem', display: 'flex', alignItems: 'center', gap: '4px' },
  table:      { width: '100%', borderCollapse: 'collapse', fontSize: '0.92rem' },
  thead:      { background: '#1a1a2e', color: '#fff' },
  th:         { padding: '0.7rem 1rem', textAlign: 'left', fontWeight: '600' },
  td:         { padding: '0.65rem 1rem', borderBottom: '1px solid #eee' },
  tr:         {},
  empty:      { textAlign: 'center', padding: '1.5rem', color: '#888' },
  badgeYes:   { color: '#1a7a4a', fontWeight: '600' },
  badgeNo:    { color: '#c0392b', fontWeight: '600' },
  btnPrimary: { background: '#1a1a2e', color: '#fff', border: 'none', borderRadius: '5px', padding: '0.45rem 1rem', cursor: 'pointer', fontSize: '0.88rem' },
  btnDisabled:{ background: '#ccc', color: '#888', border: 'none', borderRadius: '5px', padding: '0.45rem 1rem', cursor: 'not-allowed', fontSize: '0.88rem' },
  success:    { background: '#d4edda', color: '#155724', border: '1px solid #c3e6cb', borderRadius: '5px', padding: '0.5rem 1rem', marginBottom: '0.8rem' },
  error:      { background: '#fdecea', color: '#c0392b', border: '1px solid #f5c6cb', borderRadius: '5px', padding: '0.5rem 1rem', marginBottom: '0.8rem' },
};
