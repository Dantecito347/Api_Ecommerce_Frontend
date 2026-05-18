# Descripción del proyecto

## Nombre del proyecto
trabajos-api-2

## Tipo de proyecto
API REST desarrollada con Spring Boot y Java 21.

## Propósito general
Una aplicación backend para gestionar clientes, productos, pedidos y detalles de pedido con autenticación JWT y persistencia en base de datos H2.

## Tecnologías principales
- Java 21
- Spring Boot 4.0.6
- Spring Web / Spring MVC
- Spring Data JPA
- Spring Security
- H2 Database
- JSON Web Tokens (JWT) con `jjwt`
- MapStruct para mapeo DTO/entidad
- Springdoc OpenAPI UI
- JUnit 5 y Mockito para pruebas

## Estructura de paquetes
- `controller`: endpoints REST para la aplicación
- `service`: lógica de negocio y operaciones entre controladores y repositorios
- `repository`: interfaces JPA para acceso a datos
- `entity`: clases de persistencia que representan tablas de base de datos
- `dto`: objetos de transferencia de datos (request y response)
- `security`: configuración de seguridad, filtros JWT y utilidades

## Componentes clave
- `TrabajosApi2Application.java`: clase principal que arranca la aplicación Spring Boot.
- `application.properties`: configuración simple con nombre de aplicación.
- `pom.xml`: dependencias de Spring Boot, H2, seguridad, validación, JJWT, MapStruct, OpenAPI y pruebas.
- `HELP.md`: referencia de documentación y notas sobre el POM.

## Entidades principales
- `Cliente`: datos de clientes
- `Producto`: datos de productos
- `Pedido`: cabecera de pedidos
- `DetallePedido`: detalles de cada pedido
- `Usuario`: probablemente usado para autenticación

## Controladores esperados
- `AuthController`: autenticación y generación de tokens JWT
- `ClienteController`: operaciones CRUD para clientes
- `ProductoController`: operaciones CRUD para productos
- `PedidoController`: operaciones CRUD para pedidos
- `DetallePedidoController`: operaciones CRUD para detalles de pedido

## Seguridad
- `SecurityConfig.java`: configuración de seguridad de Spring
- `JwtFiltro.java`: filtro que valida tokens JWT en cada solicitud
- `JwtUtil.java`: utilidades para creación y verificación de JWT

## Pruebas unitarias y de integración
El proyecto contiene tests para:
- `ClienteControllerTest`
- `ClientServiceTest`
- `DetallePedidoController`
- `DetallePedidoServiceTest`
- `PedidoControllerTest`
- `PedidoServiceTest`
- `ProductoControllerTest`
- `ProductoServiceTest`
- `TrabajosApi2ApplicationTests`

## Observaciones
- El paquete Java usa `com.programacionIV.trabajos_api_2` en lugar de `com.programacionIV.trabajos-api-2` debido a restricciones de nombres de paquetes.
- El proyecto está diseñado para ejecutarse con Maven usando `mvnw`/`mvnw.cmd`.
- Se espera que la API exponga documentación Swagger/OpenAPI gracias a `springdoc-openapi-starter-webmvc-ui`.
