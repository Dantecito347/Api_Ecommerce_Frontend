import React, { useState } from 'react';
import { crearCliente } from '../api/ClienteService';

export default function ClienteForm({ onCreated }) {
  const [nombre, setNombre] = useState('');
  const [email, setEmail] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    const nuevo = await crearCliente({ nombre, email });
    setNombre('');
    setEmail('');
    if (onCreated) onCreated(nuevo);
  };

  return (
    <form onSubmit={handleSubmit}>
      <input
        type="text"
        value={nombre}
        onChange={(e) => setNombre(e.target.value)}
        placeholder="Nombre"
      />
      <input
        type="email"
        value={email}
        onChange={(e) => setEmail(e.target.value)}
        placeholder="Email"
      />
      <button type="submit">Crear Cliente</button>
    </form>
  );
}
