import React, { useState } from 'react';
import { eliminarDetalle } from '../api/DetallePedidoService';

export default function DetallePedidoList({ detalles }) {
  const [items, setItems] = useState(detalles || []);

  const handleDelete = async (id) => {
    await eliminarDetalle(id);
    setItems(items.filter(d => d.id !== id));
  };

  return (
    <div>
      <h2>Detalles del Pedido</h2>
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
