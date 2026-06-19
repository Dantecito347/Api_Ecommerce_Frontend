import api from './apiClient';

export const crearProducto = (payload) =>
  api.post('/productos', payload).then(res => res.data);

export const listarProductos = () =>
  api.get('/productos').then(res => res.data);

export const buscarProductoPorNombre = (nombre) =>
  api.get(`/productos/buscar?nombre=${nombre}`).then(res => res.data);

export const actualizarProducto = (id, payload) =>
  api.put(`/productos/${id}`, payload).then(res => res.data);

export const eliminarProducto = (id) =>
  api.delete(`/productos/${id}`).then(res => res.data);
