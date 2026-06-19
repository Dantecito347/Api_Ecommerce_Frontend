import React, { useState } from 'react';
import ProductoForm from '../components/ProductoForm';
import ProductoList from '../components/ProductoList';

export default function ProductosPage() {
  const [refresh, setRefresh] = useState(false);

  return (
    <div>
      <h1>Gestión de Productos</h1>
      <ProductoForm onCreated={() => setRefresh(!refresh)} />
      <ProductoList key={refresh} />
    </div>
  );
}
