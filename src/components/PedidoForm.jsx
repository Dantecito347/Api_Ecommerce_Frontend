import React, { useState } from 'react';
import { crearPedido } from '../api/PedidoService';

export default function PedidoForm({ onCreated }) {
  const [clienteId, setClienteId] = useState('');
  const [fecha, setFecha] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    const nuevo = await crearPedido({ clienteId, fecha });
    setClienteId('');
    setFecha('');
    if (onCreated) onCreated(nuevo);
  };

  return (
    <form onSubmit={handleSubmit}>
      <input
        type="text"
        value={clienteId}
        onChange={(e) => setClienteId(e.target.value)}
        placeholder="ID Cliente"
      />
      <input
        type="date"
        value={fecha}
        onChange={(e) => setFecha(e.target.value)}
      />
      <button type="submit">Crear Pedido</button>
    </form>
  );
}
