# Dulce Antojo — Caso Práctico 2

**Estudiante:** Melany Zuñiga Jimenez  
**Correo:** melany03azy@gmail.com  
**Paquete base:** `cr.melany.pasteleria`  
**Proyecto:** Maven + Spring Boot · Java 21 · MySQL · Puerto 8087

## Aclaración importante: Java y HTML

Este proyecto **no está programado todo en HTML**. La arquitectura de la aplicación está implementada en clases Java:

- `domain`: entidades y asociaciones JPA.
- `repository`: interfaces de acceso a MySQL y consultas.
- `service`: interfaces e implementaciones con la lógica del negocio.
- `controller`: controladores que reciben peticiones GET/POST.
- `config`: configuración de autenticación y autorización.
- `PasteleriaApplication.java`: clase principal que inicia Spring Boot.

Los archivos `.html` están únicamente en `src/main/resources/templates` porque el enunciado exige Thymeleaf. Son las vistas que muestran formularios, tablas y páginas. No contienen la lógica principal de negocio.

## Estructura

```text
EjercicioPractico2_Pasteleria_Melany/
├── pom.xml
├── nbactions.xml
├── run.bat
├── pasteleria_ventas.sql
├── INICIAR_EN_NETBEANS.txt
└── src/
    └── main/
        ├── java/cr/melany/pasteleria/
        │   ├── PasteleriaApplication.java
        │   ├── config/
        │   ├── controller/
        │   ├── domain/
        │   ├── repository/
        │   └── service/
        └── resources/
            ├── application.properties
            ├── messages.properties
            ├── static/css/
            └── templates/
```

## Clases Java

- **domain:** CategoriaPostre, Postre, Usuario, Rol, Pedido, DetallePedido y Parametro.
- **repository:** repositorios JPA para categorías, postres, usuarios, roles, pedidos, detalles y parámetros.
- **service:** servicios de catálogo, postres, categorías, usuarios, carrito, pedidos y correo; con interfaces e implementaciones.
- **controller:** inicio, acceso, catálogo, categorías, consultas, registro, usuarios, carrito y pedidos.
- **config:** SeguridadConfig.

## Apartados

Se desarrollan A, B, C y D. Se excluye el CRUD del apartado E por indicación de la estudiante. La entidad `Parametro` se conserva para representar la tabla del SQL, pero no se implementa el CRUD del apartado E.

## Ejecutar en NetBeans

1. Tener JDK 21 y MySQL.
2. Extraer el ZIP.
3. En NetBeans seleccionar **File → Open Project**.
4. Elegir la carpeta raíz que contiene `pom.xml`, no `src` ni `templates`.
5. Esperar a que Maven descargue las dependencias.
6. Ejecutar el proyecto con **Run Project (F6)**.
7. La clase principal es `PasteleriaApplication.java`.
8. Abrir `http://localhost:8087`.

También se incluye `nbactions.xml` para asociar la acción Run de NetBeans con `spring-boot:run`.

## Base de datos

Ejecute `pasteleria_ventas.sql` en MySQL. El script elimina y recrea el usuario y la base de datos indicados; haga una copia de seguridad antes de ejecutarlo.

- Base: `pasteleria_ventas`
- Usuario: `usuario_caso_practico_02`
- Contraseña: `123456`
- Puerto de la aplicación: `8087`

Usuarios de prueba definidos por el script:

| Usuario | Contraseña | Rol |
|---|---|---|
| admin | Admin123* | ADMIN |
| cliente | Cliente123* | CLIENTE |

## Correo

Defina `MAIL_USUARIO` y `MAIL_CLAVE` como variables de entorno con credenciales SMTP de prueba. No suba contraseñas reales al repositorio.

## Limitación de verificación

Se revisó la estructura del proyecto, la presencia de la clase principal y la configuración Maven/NetBeans. En este entorno no está instalado Maven ni se dispone de una base MySQL, por lo que no se pudo ejecutar `mvn clean package` ni probar el arranque contra la base de datos. Debe realizarse esa prueba en el equipo local.
