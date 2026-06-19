import React, { useState } from 'react';
import { crearProducto } from '../api/ProductoService';

export default function ProductoForm({ onCreated }) {
  const [nombre, setNombre] = useState('');
  const [precio, setPrecio] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    const nuevo = await crearProducto({ nombre, precio });
    setNombre('');
    setPrecio('');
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
        type="number"
        value={precio}
        onChange={(e) => setPrecio(e.target.value)}
        placeholder="Precio"
      />
      <button type="submit">Crear Producto</button>
    </form>
  );
}
