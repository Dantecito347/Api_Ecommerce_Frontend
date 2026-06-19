import api from './apiClient';

export const crearPedido = (payload) =>
  api.post('/pedidos', payload).then(res => res.data);

export const listarPedidosPorCliente = (clienteId) =>
  api.get(`/pedidos/cliente/${clienteId}`).then(res => res.data);

export const cancelarPedido = (id) =>
  api.delete(`/pedidos/${id}`).then(res => res.data);
