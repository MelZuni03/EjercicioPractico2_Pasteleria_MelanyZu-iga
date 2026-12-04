# Dulce Antojo — Caso Práctico 2

**Estudiante:** Melany Zuñiga Jimenez  
**Correo:** melany03azy@gmail.com  
**Paquete base:** `cr.melany.pasteleria`  
**Repositorio sugerido:** `EjercicioPractico2_Pasteleria_Melany`

Aplicación Spring Boot MVC para la pastelería artesanal Dulce Antojo. Desarrolla los apartados A, B, C y D del caso práctico. El apartado E (CRUD de parámetros y lectura de parámetros desde tabla) queda excluido por solicitud de la estudiante.

## Estructura
- `domain`: entidades JPA (CategoriaPostre, Postre, Usuario, Rol, Pedido, DetallePedido y mapeo Parametro sin CRUD).
- `repository`: interfaces Spring Data JPA y consultas derivada, JPQL y SQL nativa.
- `service`: interfaces e implementaciones de catálogo, usuarios y pedidos; lógica transaccional de pedidos.
- `controller`: controladores MVC.
- `config`: configuración de Spring Security.
- `resources/templates`: vistas Thymeleaf; `fragments.html` centraliza Header, Navbar y Footer.
- `resources/static`: CSS.

## Tecnologías
Java 21, Spring Boot 3.5.3, Spring Web, Spring Data JPA, Thymeleaf, MySQL Driver, Validation, Security, thymeleaf-extras-springsecurity6, Spring Mail y Bootstrap 5. La versión Boot 3.5.3 mantiene compatibilidad con el artefacto Spring Security 6 indicado en el enunciado; confirmar si el proyecto de clase utiliza otra versión.

## Base de datos
Ejecutar `pasteleria_ventas.sql` en MySQL Workbench. Se conserva el script original suministrado, incluyendo las tablas `ruta` y `parametro`, los registros de prueba y los usuarios. **Advertencia:** el script elimina y vuelve a crear el usuario y la base `pasteleria_ventas`; no ejecutarlo sobre una base que se deba conservar.

Conexión por defecto: host local, base `pasteleria_ventas`, usuario `usuario_caso_practico_02`, clave `123456`, puerto de aplicación `8087`. No utilizar root.

## Ejecutar
Requisitos: JDK 21, Maven 3.9+ y MySQL 8. Abrir la carpeta raíz como proyecto Maven en NetBeans o ejecutar `mvn clean spring-boot:run`. Abrir `http://localhost:8087`.

Usuarios de prueba del SQL: `admin` / `Admin123*` (ADMIN) y `cliente` / `Cliente123*` (CLIENTE).

## Correo
Definir `MAIL_USUARIO`, `MAIL_CLAVE` y opcionalmente `APP_BASE_URL` como variables de entorno. Para Gmail usar contraseña de aplicación. Nunca subir credenciales al repositorio. Si SMTP no está configurado, el registro/activación no podrá probarse end-to-end.

## Apartado E excluido
No se implementa CRUD de parámetros ni entidad de administración de parámetros. Para que el carrito del apartado D pueda calcular el resumen sin introducir el CRUD E, el porcentaje de impuesto y el costo de envío se leen de configuración externa (`PASTELERIA_IVA`, `PASTELERIA_ENVIO`), con valores predeterminados documentados en `application.properties`, no como literales Java.

## Verificación antes de entregar
1. Ejecutar el SQL en MySQL local. 2. Verificar conexión y arranque. 3. Probar consultas, CRUD de postres/categorías, login/roles, registro y activación SMTP, carrito, validación de existencias y pedidos. 4. Verificar que el repositorio GitHub sea público.
