import axios from 'axios';

const BASE_URL = '/api/bookings';

export const getAllBookings  = ()        => axios.get(BASE_URL);
export const createBooking  = (booking) => axios.post(BASE_URL, booking);
export const releaseBooking = (id)      => axios.put(`${BASE_URL}/release/${id}`);
export const cancelBooking  = (id)      => axios.delete(`${BASE_URL}/${id}`);
