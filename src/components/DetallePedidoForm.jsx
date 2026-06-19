import React, { useState } from 'react';
import { agregarDetalle } from '../api/DetallePedidoService';

export default function DetallePedidoForm({ onCreated }) {
  const [pedidoId, setPedidoId] = useState('');
  const [productoId, setProductoId] = useState('');
  const [cantidad, setCantidad] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    const nuevo = await agregarDetalle({ pedidoId, productoId, cantidad });
    setPedidoId('');
    setProductoId('');
    setCantidad('');
    if (onCreated) onCreated(nuevo);
  };

  return (
    <form onSubmit={handleSubmit}>
      <input
        type="text"
        value={pedidoId}
        onChange={(e) => setPedidoId(e.target.value)}
        placeholder="ID Pedido"
      />
      <input
        type="text"
        value={productoId}
        onChange={(e) => setProductoId(e.target.value)}
        placeholder="ID Producto"
      />
      <input
        type="number"
        value={cantidad}
        onChange={(e) => setCantidad(e.target.value)}
        placeholder="Cantidad"
      />
      <button type="submit">Agregar Detalle</button>
    </form>
  );
}
