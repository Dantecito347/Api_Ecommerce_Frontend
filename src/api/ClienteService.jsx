import api from './apiClient';

export const crearCliente = (payload) =>
  api.post('/clientes', payload).then(res => res.data);

export const listarClientes = () =>
  api.get('/clientes').then(res => res.data);

export const buscarClientePorEmail = (email) =>
  api.get(`/clientes/buscar?email=${email}`).then(res => res.data);

export const actualizarCliente = (id, payload) =>
  api.put(`/clientes/${id}`, payload).then(res => res.data);

export const eliminarCliente = (id) =>
  api.delete(`/clientes/${id}`).then(res => res.data);
