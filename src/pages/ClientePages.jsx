import React, { useState } from 'react';
import ClienteForm from '../components/ClienteForm';
import ClienteList from '../components/ClienteList';

export default function ClientesPage() {
  const [refresh, setRefresh] = useState(false);

  return (
    <div>
      <h1>Gestión de Clientes</h1>
      <ClienteForm onCreated={() => setRefresh(!refresh)} />
      <ClienteList key={refresh} />
    </div>
  );
}
