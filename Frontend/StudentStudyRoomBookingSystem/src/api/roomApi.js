import axios from 'axios';

const BASE_URL = '/api/rooms';

export const getAllRooms  = ()     => axios.get(BASE_URL);
export const getRoomById = (id)   => axios.get(`${BASE_URL}/${id}`);
export const createRoom  = (room) => axios.post(BASE_URL, room);
