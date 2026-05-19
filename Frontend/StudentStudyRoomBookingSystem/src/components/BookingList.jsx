import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getAllBookings, releaseBooking, cancelBooking } from '../api/bookingApi';

export default function BookingList() {
  const [bookings, setBookings] = useState([]);
  const [message, setMessage]  = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    getAllBookings().then((res) => setBookings(res.data));
  }, []);

  const handleRelease = async (id) => {
    try {
      const res = await releaseBooking(id);
      setBookings((prev) => prev.map((b) => (b.id === id ? res.data : b)));
      setMessage('Booking released — room is now available.');
    } catch {
      setMessage('Failed to release booking.');
    }
  };

  const handleCancel = async (id) => {
    try {
      await cancelBooking(id);
      setBookings((prev) => prev.filter((b) => b.id !== id));
      setMessage('Booking cancelled successfully.');
    } catch {
      setMessage('Failed to cancel booking.');
    }
  };

  return (
    <div style={{ padding: '2rem', maxWidth: '900px', margin: '0 auto' }}>
      <div style={styles.card}>
        <div style={styles.header}>
          <h2 style={styles.cardTitle}>All Bookings</h2>
          <button style={styles.btnPrimary} onClick={() => navigate('/bookings/new')}>
            + New Booking
          </button>
        </div>

        {message && <p style={styles.info}>{message}</p>}

        {bookings.length === 0 ? (
          <p style={styles.empty}>No bookings found.</p>
        ) : (
          <table style={styles.table}>
            <thead>
              <tr style={styles.thead}>
                <th style={styles.th}>Student Name</th>
                <th style={styles.th}>Student ID</th>
                <th style={styles.th}>Room</th>
                <th style={styles.th}>Booking Date</th>
                <th style={styles.th}>Released</th>
                <th style={styles.th}>Actions</th>
              </tr>
            </thead>
            <tbody>
              {bookings.map((b) => (
                <tr key={b.id}>
                  <td style={styles.td}>{b.studentName}</td>
                  <td style={styles.td}>{b.studentID}</td>
                  <td style={styles.td}>{b.room?.name}</td>
                  <td style={styles.td}>{b.bookingDate}</td>
                  <td style={styles.td}>
                    <span style={b.released ? styles.badgeYes : styles.badgeNo}>
                      {b.released ? 'Yes' : 'No'}
                    </span>
                  </td>
                  <td style={{ ...styles.td, display: 'flex', gap: '0.5rem' }}>
                    {!b.released && (
                      <button style={styles.btnRelease} onClick={() => handleRelease(b.id)}>
                        Release
                      </button>
                    )}
                    <button style={styles.btnDanger} onClick={() => handleCancel(b.id)}>
                      Cancel
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </div>
  );
}

const styles = {
  card:       { background: '#fff', borderRadius: '10px', padding: '1.5rem 2rem', boxShadow: '0 2px 10px rgba(0,0,0,0.08)' },
  header:     { display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1rem' },
  cardTitle:  { fontSize: '1.1rem', fontWeight: '700', color: '#1a1a2e' },
  table:      { width: '100%', borderCollapse: 'collapse', fontSize: '0.92rem' },
  thead:      { background: '#1a1a2e', color: '#fff' },
  th:         { padding: '0.7rem 1rem', textAlign: 'left', fontWeight: '600' },
  td:         { padding: '0.65rem 1rem', borderBottom: '1px solid #eee', verticalAlign: 'middle' },
  empty:      { textAlign: 'center', padding: '2rem', color: '#888' },
  info:       { background: '#e8f4fd', color: '#1a5276', border: '1px solid #aed6f1', borderRadius: '5px', padding: '0.5rem 1rem', marginBottom: '1rem' },
  badgeYes:   { color: '#1a7a4a', fontWeight: '600' },
  badgeNo:    { color: '#c0392b', fontWeight: '600' },
  btnPrimary: { background: '#1a1a2e', color: '#fff', border: 'none', borderRadius: '5px', padding: '0.45rem 1rem', cursor: 'pointer', fontSize: '0.88rem' },
  btnRelease: { background: '#1a7a4a', color: '#fff', border: 'none', borderRadius: '5px', padding: '0.45rem 0.9rem', cursor: 'pointer', fontSize: '0.85rem' },
  btnDanger:  { background: '#c0392b', color: '#fff', border: 'none', borderRadius: '5px', padding: '0.45rem 0.9rem', cursor: 'pointer', fontSize: '0.85rem' },
};
