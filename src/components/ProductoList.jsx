import React, { useEffect, useState } from 'react';
import { listarProductos, eliminarProducto } from '../api/ProductoService';

export default function ProductoList() {
  const [items, setItems] = useState([]);

  useEffect(() => {
    listarProductos().then(setItems).catch(console.error);
  }, []);

  const handleDelete = async (id) => {
    await eliminarProducto(id);
    setItems(items.filter(i => i.id !== id));
  };

  return (
    <div>
      <h2>Productos</h2>
      <ul>
        {items.map(p => (
          <li key={p.id}>
            {p.nombre} - ${p.precio}
            <button onClick={() => handleDelete(p.id)}>Eliminar</button>
          </li>
        ))}
      </ul>
    </div>
  );
}
