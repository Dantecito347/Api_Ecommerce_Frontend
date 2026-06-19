import React from 'react';
import ClientePages from './pages/ClientePages';
import ProductoPages from './pages/ProductoPages';
import PedidoPages from './pages/PedidoPages';
import DetallePedidoPages from './pages/DetallePedidoPages';

function App() {
  return (
    <div>
      <h1>E-Commerce</h1>
      <ClientePages />
      <hr />
      <ProductoPages />
      <hr />
      <PedidoPages />
      <hr />
      <DetallePedidoPages />   
      </div>
  );
}

export default App;



