# Ventas DAO

Aplicación de escritorio en Java (Swing) para el mantenimiento de clientes de una
base de datos `ventas`, desarrollada como proyecto de curso aplicando el patrón
**DAO + DAO Factory**.

## Características

- **CRUD de clientes** desde una interfaz gráfica Swing: agregar, actualizar,
  eliminar (con ventana de confirmación mostrando los datos antes de borrar) y
  buscar por código, nombre o apellido.
- **Patrón DAO + DAO Factory**: la interfaz `ClienteDAO` desacopla la lógica de
  negocio de la implementación JDBC (`ClienteDAOImpl`); `DAOFactory` centraliza
  la creación del DAO.
- **Stored Procedures** en MySQL para las operaciones de escritura (`agregar`,
  `actualizar`, `eliminar`), invocados mediante `CallableStatement`.
- **`PreparedStatement`** para las consultas (listar todos, buscar por código,
  nombre o apellido).
- Tabla (`JTable`) que se refresca automáticamente tras cada operación.

## Tecnologías

Java, Swing, JDBC, MySQL (probado con MySQL/MariaDB vía XAMPP), patrón DAO.

## Estructura

```
src/ventas/
├── modelo/        Cliente
├── dao/           ClienteDAO (interfaz) + impl/ClienteDAOImpl + fabrica/DAOFactory
├── conexion/       ConexionBD
├── vista/         VentanaPrincipal + ventanas de Agregar/Eliminar/Actualizar/Buscar
└── app/           Main
ventas.sql          Script de creación de la base de datos, tabla y stored procedures
```

## Cómo ejecutar

1. Ten un servidor MySQL corriendo (por ejemplo con XAMPP).
2. Ejecuta el script `ventas.sql` (por phpMyAdmin o `mysql -u root < ventas.sql`)
   para crear la base de datos `ventas`, la tabla `clientes` y los stored procedures.
3. Ajusta `resources/db.properties` si tu usuario/contraseña de MySQL son distintos
   al valor por defecto de XAMPP (`root` sin contraseña).
4. Abre el proyecto en IntelliJ IDEA y corre `src/ventas/app/Main.java`.
