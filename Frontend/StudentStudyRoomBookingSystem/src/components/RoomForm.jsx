import { useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { createRoom, getRoomById, updateRoom } from '../api/roomApi';

const emptyForm = { name: '', capacity: '', location: '', available: true };

export default function RoomForm() {
  const [form, setForm] = useState(emptyForm);
  const { id } = useParams();
  const navigate = useNavigate();

  useEffect(() => {
    if (id) getRoomById(id).then((res) => setForm(res.data));
  }, [id]);

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    setForm((prev) => ({ ...prev, [name]: type === 'checkbox' ? checked : value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    const payload = { ...form, capacity: Number(form.capacity) };
    if (id) await updateRoom(id, payload);
    else await createRoom(payload);
    navigate('/');
  };

  return (
    <div style={{ padding: '2rem' }}>
      <h2>{id ? 'Edit Room' : 'Add Room'}</h2>
      <form onSubmit={handleSubmit} style={{ display: 'flex', flexDirection: 'column', gap: '0.8rem', maxWidth: '400px' }}>
        <input name="name" placeholder="Room Name (e.g. Library Room A)" value={form.name} onChange={handleChange} required />
        <input name="capacity" type="number" placeholder="Capacity" value={form.capacity} onChange={handleChange} required />
        <input name="location" placeholder="Location (e.g. Block B, Floor 2)" value={form.location} onChange={handleChange} required />
        <label>
          <input name="available" type="checkbox" checked={form.available} onChange={handleChange} />
          {' '}Available for booking
        </label>
        <div>
          <button type="submit">{id ? 'Update' : 'Create'}</button>{' '}
          <button type="button" onClick={() => navigate('/')}>Cancel</button>
        </div>
      </form>
    </div>
  );
}
