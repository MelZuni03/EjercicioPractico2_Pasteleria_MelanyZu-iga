# Dulce Antojo — Caso Práctico 2

**Estudiante:** Melany Zuñiga Jimenez  
**Correo:** melany03azy@gmail.com  
**Paquete base:** `cr.melany.pasteleria`  
**Proyecto Maven:** `dulce-antojo`

## Organización del proyecto

El código de negocio está en clases Java y separado en capas. Los HTML son únicamente las vistas web, ya que el enunciado exige Spring MVC, Thymeleaf, una plantilla base y fragmentos compartidos. No se usan HTML para reemplazar entidades, repositorios, servicios ni controladores.

```text
src/main/java/cr/melany/pasteleria/
├── PasteleriaApplication.java
├── config/       SeguridadConfig.java
├── controller/   AccesoController, InicioController, CatalogoController,
│                CategoriasController, ConsultasController, RegistroController,
│                UsuariosController, CarritoController, PedidosController
├── domain/       CategoriaPostre, Postre, Usuario, Rol, Pedido,
│                DetallePedido, Parametro
├── repository/   Repositorios JPA de las entidades
└── service/      Interfaces e implementaciones de catálogo, postres,
                 categorías, usuarios, pedidos, carrito y correo

src/main/resources/
├── application.properties
├── messages.properties
├── static/css/estilos.css
└── templates/   Vistas Thymeleaf de la aplicación web
```

## Alcance

Se desarrollan A, B, C y D. Se excluye E (CRUD de parámetros), según la indicación de la estudiante. La entidad y repositorio `Parametro` se conservan para representar el esquema SQL original, sin interfaz ni CRUD. IVA y envío se configuran externamente.

## Base de datos local

Ejecute `pasteleria_ventas.sql` en MySQL. Base: `pasteleria_ventas`; usuario: `usuario_caso_practico_02`; clave: `123456`; aplicación: puerto `8087`.

**Advertencia:** el script original ejecuta `DROP USER` y `DROP DATABASE`. Respaldar cualquier base previa antes de ejecutarlo.

## Ver las clases en NetBeans

En la pestaña **Projects**, expanda **Source Packages** y luego `cr.melany.pasteleria`. Allí están las clases `.java` separadas por paquete. La carpeta **Other Sources / Resources** contiene `templates`, que son las páginas HTML requeridas por Thymeleaf.

## Ejecutar

Requisitos: JDK 21, Maven y MySQL.

```bash
mvn clean spring-boot:run
```

Abrir `http://localhost:8087`.

## Usuarios iniciales

| Usuario | Contraseña | Rol |
|---|---|---|
| admin | Admin123* | ADMIN |
| cliente | Cliente123* | CLIENTE |

## Correo

Configurar `MAIL_USUARIO`, `MAIL_CLAVE` y `APP_BASE_URL` como variables de entorno. No subir credenciales SMTP a GitHub. La activación requiere un SMTP real o de pruebas.
