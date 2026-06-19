import React, { useState } from 'react';
import DetallePedidoForm from '../components/DetallePedidoForm';
import DetallePedidoList from '../components/DetallePedidoList';

export default function DetallePedidosPage() {
  const [pedidoId, setPedidoId] = useState('');

  return (
    <div>
      <h1>Gestión de Detalles de Pedido</h1>
      <DetallePedidoForm onCreated={() => {}} />
      <input
        type="text"
        value={pedidoId}
        onChange={(e) => setPedidoId(e.target.value)}
        placeholder="ID Pedido para listar detalles"
      />
      {pedidoId && <DetallePedidoList pedidoId={pedidoId} />}
    </div>
  );
}

