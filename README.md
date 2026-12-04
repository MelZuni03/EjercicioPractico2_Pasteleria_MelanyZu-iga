# Dulce Antojo — Caso Práctico 2

**Estudiante:** Melany Zuñiga Jimenez  
**Correo:** melany03azy@gmail.com  
**Paquete base:** `cr.melany.pasteleria`  
**Repositorio sugerido:** `EjercicioPractico2_Pasteleria_Melany`

Aplicación web Spring Boot para la pastelería artesanal Dulce Antojo. Implementa A, B, C y D. El apartado E (Constantes y parámetros) se excluye por indicación de la estudiante.

## Tecnologías
Java 21, Spring Boot 4.0.6, Spring Web, Spring Data JPA, Thymeleaf, Spring Security, Validation, Spring Mail, MySQL y Bootstrap 5.

## Base de datos
1. Iniciar MySQL local.
2. Ejecutar `pasteleria_ventas.sql` en MySQL Workbench.
3. El script crea `pasteleria_ventas`, el usuario `usuario_caso_practico_02` y las tablas/datos iniciales.

**Advertencia:** el script ejecuta `DROP DATABASE` y `DROP USER`. Elimina la base/usuario previos con esos nombres; usar solo en entorno de práctica.

Base `pasteleria_ventas`; usuario `usuario_caso_practico_02`; clave `123456`; aplicación puerto `8087`.

## Ejecutar
Requiere JDK 21, Maven 3.9+ y MySQL 8.
```bash
mvn clean spring-boot:run
```
Abrir `http://localhost:8087`.

## Usuarios iniciales
| Usuario | Clave | Rol |
|---|---|---|
| admin | Admin123* | ADMIN |
| cliente | Cliente123* | CLIENTE |

## Correo de activación
Configurar variables de entorno. Windows PowerShell:
```powershell
$env:MAIL_USUARIO="tu_correo@gmail.com"
$env:MAIL_CLAVE="tu_contraseña_de_aplicacion"
$env:APP_BASE_URL="http://localhost:8087"
mvn spring-boot:run
```
No subir credenciales reales a GitHub. La activación necesita SMTP configurado y acceso a internet.

## Exclusión del apartado E
No se implementa entidad ni CRUD de `Parametro`. Para conservar el resumen de D, el impuesto y el envío se configuran externamente con `PASTELERIA_IVA` y `PASTELERIA_ENVIO` (valores predeterminados 13 y 1500); no están codificados como constantes Java.

## Funcionalidades
- CRUD de postres y categorías; asociación desplegable y confirmación modal de eliminación.
- Consultas derivada, JPQL y SQL nativa de ventas.
- Login desde MySQL con BCrypt, roles ADMIN/CLIENTE, logout y acceso denegado.
- Registro con validaciones, token y correo de activación.
- Administración de usuarios: edición de correo/rol, activar/desactivar y eliminar.
- Carrito en sesión con validación de existencias; pedidos transaccionales, precio histórico y descuento de inventario.
- Historial de pedidos por cliente; inicio promocional, fragmentos, Bootstrap y messages.properties.

## Verificación antes de entregar
Probar la conexión MySQL, ambos inicios de sesión, correo real de activación, CRUD, consultas, carrito y pedido. Agregar al README la captura real del correo de activación recibido.
