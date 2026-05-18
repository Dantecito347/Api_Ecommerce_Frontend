# API_2_Gestion_Pedidos: API REST completa desarrollada con **Spring Boot y Java 21** para la gestión integral de clientes, productos, pedidos y detalles de pedido. Incluye autenticación segura mediante **JWT**, persistencia con **Spring Data JPA** y base de datos **H2**.

Proyecto ideal para demostrar buenas prácticas de desarrollo backend: arquitectura por capas, DTOs, mapeo con MapStruct, seguridad, documentación OpenAPI y pruebas automatizadas.

## 🚀 Características Principales

- **Autenticación y Autorización** con JWT
- **CRUD completo** para Clientes, Productos, Pedidos y Detalles
- **Relaciones** entre entidades (Pedido ↔ DetallePedido ↔ Producto)
- **Validaciones** con Bean Validation
- **Documentación interactiva** con Springdoc OpenAPI (Swagger UI)
- **Mapeo automático** entidad ↔ DTO con MapStruct
- **Pruebas unitarias e de integración** con JUnit 5 + Mockito

## 🛠️ Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 4.0.6**
- Spring Web, Spring Data JPA, Spring Security
- H2 Database (en memoria)
- JJWT (JSON Web Tokens)
- MapStruct
- Springdoc OpenAPI
- Maven
- JUnit 5 + Mockito

## Estructura del Proyecto
src/main/java/com/programacionIV/gestionpedidosapi/
├── controller/          # Controladores REST
├── service/             # Lógica de negocio
├── repository/          # Repositorios JPA
├── entity/              # Entidades de persistencia
├── dto/                 # Request y Response DTOs
├── security/            # Configuración JWT y filtros
├── mapper/              # Mappers de MapStruct
└── exception/           # Manejo de excepciones
text### Entidades Principales
- `Cliente`
- `Producto`
- `Pedido`
- `DetallePedido`
- `Usuario` (autenticación)
