import React, { useState } from 'react';
import PedidoForm from '../components/PedidoForm';
import PedidoList from '../components/PedidoList';

export default function PedidosPage() {
  const [refresh, setRefresh] = useState(false);
  const [clienteId, setClienteId] = useState('');

  return (
    <div>
      <h1>Gestión de Pedidos</h1>
      <PedidoForm onCreated={() => setRefresh(!refresh)} />
      <input
        type="text"
        value={clienteId}
        onChange={(e) => setClienteId(e.target.value)}
        placeholder="ID Cliente para listar pedidos"
      />
      {clienteId && <PedidoList key={refresh} clienteId={clienteId} />}
    </div>
  );
}
