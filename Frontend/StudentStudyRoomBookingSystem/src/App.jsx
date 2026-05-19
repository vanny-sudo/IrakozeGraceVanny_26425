import { BrowserRouter, Routes, Route, useNavigate, useLocation } from 'react-router-dom';
import RoomList    from './components/RoomList';
import BookingForm from './components/BookingForm';
import BookingList from './components/BookingList';

function Navbar() {
  const navigate = useNavigate();
  const { pathname } = useLocation();

  const navBtn = (label, path) => (
    <button
      onClick={() => navigate(path)}
      style={{
        ...styles.navBtn,
        background: pathname === path ? '#fff' : 'transparent',
        color:      pathname === path ? '#1a1a2e' : '#fff',
        fontWeight: pathname === path ? '700' : '400',
      }}
    >
      {label}
    </button>
  );

  return (
    <header style={styles.navbar}>
      <span style={styles.brand}>Student Study Room Booking System</span>
      <nav style={styles.navLinks}>
        {navBtn('Rooms',        '/')}
        {navBtn('New Booking',  '/bookings/new')}
        {navBtn('All Bookings', '/bookings')}
      </nav>
    </header>
  );
}

export default function App() {
  return (
    <BrowserRouter>
      <Navbar />
      <Routes>
        <Route path="/"             element={<RoomList />} />
        <Route path="/bookings/new" element={<BookingForm />} />
        <Route path="/bookings"     element={<BookingList />} />
      </Routes>
    </BrowserRouter>
  );
}

const styles = {
  navbar:   { display: 'flex', alignItems: 'center', justifyContent: 'space-between', background: '#1a1a2e', padding: '0.85rem 2rem', position: 'sticky', top: 0, zIndex: 100 },
  brand:    { color: '#fff', fontSize: '1.05rem', fontWeight: '700' },
  navLinks: { display: 'flex', gap: '0.5rem' },
  navBtn:   { border: 'none', borderRadius: '5px', padding: '0.4rem 1rem', cursor: 'pointer', fontSize: '0.9rem', transition: 'all 0.2s' },
};
