import React, { useEffect, useState } from 'react';
import { eliminarDetalle } from '../api/DetallePedidoService';
import api from '../api/apiClient';

export default function DetallePedidoList({ pedidoId }) {
  const [items, setItems] = useState([]);

  useEffect(() => {
    if (pedidoId) {
      api.get(`/detalle-pedido/pedido/${pedidoId}`)
        .then(res => setItems(res.data))
        .catch(console.error);
    }
  }, [pedidoId]);

  const handleDelete = async (id) => {
    await eliminarDetalle(id);
    setItems(items.filter(d => d.id !== id));
  };

  return (
    <div>
      <h2>Detalles del Pedido {pedidoId}</h2>
      <ul>
        {items.map(d => (
          <li key={d.id}>
            Producto: {d.productoNombre} - Cantidad: {d.cantidad} - Subtotal: {d.subtotal}
            <button onClick={() => handleDelete(d.id)}>Eliminar</button>
          </li>
        ))}
      </ul>
    </div>
  );
}

