import api from './apiClient';

export const agregarDetalle = (payload) =>
  api.post('/detalle-pedido', payload).then(res => res.data);

export const eliminarDetalle = (id) =>
  api.delete(`/detalle-pedido/${id}`).then(res => res.data);
