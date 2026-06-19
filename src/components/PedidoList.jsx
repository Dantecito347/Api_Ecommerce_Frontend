import React, { useEffect, useState } from 'react';
import { listarPedidosPorCliente, cancelarPedido } from '../api/PedidoService';

export default function PedidoList({ clienteId }) {
  const [items, setItems] = useState([]);

  useEffect(() => {
    if (clienteId) {
      listarPedidosPorCliente(clienteId).then(setItems).catch(console.error);
    }
  }, [clienteId]);

  const handleCancel = async (id) => {
    await cancelarPedido(id);
    setItems(items.filter(p => p.id !== id));
  };

  return (
    <div>
      <h2>Pedidos del Cliente {clienteId}</h2>
      <ul>
        {items.map(p => (
          <li key={p.id}>
            Pedido #{p.id} - Fecha: {p.fecha}
            <button onClick={() => handleCancel(p.id)}>Cancelar</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
