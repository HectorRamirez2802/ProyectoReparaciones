# Reparaciones

Sistema de escritorio en **Java (Swing)** para la gestión de una empresa de reparación de dispositivos (celulares, laptops, etc.), con conexión a **MySQL** mediante JDBC.

> 🎓 **Nota:** Este proyecto fue elaborado como práctica académica. Es un **prototipo/demo**, por lo que le faltan validaciones, seguridad y funcionalidades propias de un sistema en producción.

## 🎮 Características

- Dos roles de usuario: **Cliente** y **Técnico**, seleccionables desde la pantalla de inicio.
- Registro e inicio de sesión tanto para clientes como para técnicos.
- **Clientes** pueden:
  - Registrar un nuevo trabajo (reparación), indicando modelo, características y descripción del problema.
  - Consultar sus trabajos solicitados y cancelarlos.
  - Eliminar su cuenta.
- **Técnicos** pueden:
  - Buscar trabajos disponibles y tomarlos.
  - Ver sus trabajos pendientes, renunciar a un trabajo tomado, o marcarlo como solucionado (indicando la solución y el costo final).
  - Solicitar su renuncia (elimina su cuenta de técnico).
- Cálculo automático de la fecha estimada de entrega (5 días hábiles después del registro, saltando fines de semana).

## 🗂️ Estructura del proyecto

```
Reparaciones/
├── src/
│   ├── reparaciones/
│   │   ├── Inicio.java              # Ventana inicial (selecciona modo Cliente/Técnico)
│   │   ├── Login.java                # Inicio de sesión
│   │   ├── Registro.java             # Registro de nuevos usuarios
│   │   ├── InterfazCliente.java      # Menú principal del cliente
│   │   ├── InterfazTecnico.java      # Menú principal del técnico
│   │   ├── EncargarTrabajo.java      # Formulario para registrar un nuevo trabajo
│   │   ├── TrabajosSolicitados.java  # Lista y cancelación de trabajos del cliente
│   │   ├── BuscarTrabajos.java       # Lista de trabajos disponibles para tomar
│   │   ├── TrabajosPendientes.java   # Trabajos tomados por el técnico
│   │   ├── SolucionarTrabajo.java    # Formulario para marcar un trabajo como resuelto
│   │   ├── Cliente.java              # Modelo de datos del cliente
│   │   ├── Tecnico.java              # Modelo de datos del técnico
│   │   ├── Trabajo.java              # Modelo de datos de un trabajo/reparación
│   │   ├── ClienteDAO.java           # Acceso a datos (BD) de clientes
│   │   ├── TecnicoDAO.java           # Acceso a datos (BD) de técnicos
│   │   └── TrabajoDAO.java           # Acceso a datos (BD) de trabajos
│   └── assets/                       # Imágenes de fondo usadas en las ventanas
├── database/
│   └── reparaciones.sql              # Estructura de la BD + datos de ejemplo (ficticios)
├── nbproject/                        # Configuración del proyecto en NetBeans
├── build.xml                          # Script de compilación (Ant)
└── manifest.mf                        # Manifiesto de la aplicación
```

## 🧩 Tecnologías utilizadas

- **Java** con `javax.swing` (interfaz gráfica, generada con el editor visual de NetBeans)
- **MySQL** (vía **XAMPP** o similar)
- **JDBC** (`com.mysql.cj.jdbc.Driver`) para la conexión a la base de datos
- Patrón **DAO** (Data Access Object) para separar la lógica de acceso a datos de las interfaces

## 🗄️ Base de datos

La base de datos se llama `reparaciones` (ver las clases `*DAO.java`). Su estructura completa está en `database/reparaciones.sql`, e incluye estas tablas:

**`cliente`**
| Campo | Descripción |
|---|---|
| `ClienteID` | ID del cliente (autoincremental, PK) |
| `Nombre` | Nombre completo |
| `Correo` | Correo (usado para login) |
| `Password` | Contraseña (texto plano, ver sección de pendientes) |
| `Telefono` | Teléfono |

**`tecnico`**
| Campo | Descripción |
|---|---|
| `TecnicoID` | ID del técnico (autoincremental, PK) |
| `Nombre` | Nombre completo |
| `Correo` | Correo (usado para login) |
| `Password` | Contraseña (texto plano) |
| `Telefono` | Teléfono |

**`trabajo`**
| Campo | Descripción |
|---|---|
| `TrabajoID` | ID del trabajo (autoincremental, PK) |
| `ClienteID` | Cliente que solicitó el trabajo |
| `TecnicoID` | Técnico asignado (`NULL` si nadie lo ha tomado) |
| `Descripcion` | Descripción del problema |
| `Modelo` | Modelo del dispositivo |
| `Caracteristicas` | Características del dispositivo |
| `Presupuesto` | Costo (inicial y luego actualizado al solucionar el trabajo) |
| `Solucion` | Solución aplicada (`'Pendiente'` mientras no se resuelva) |
| `Fecha_Recibido` | Fecha en que se registró el trabajo |
| `Fecha_Entregado` | Fecha estimada de entrega |

> 🔒 **Nota:** el `database/reparaciones.sql` incluido en el repo trae solo estructura + datos de ejemplo **ficticios** para pruebas (cliente demo: `cliente1@example.com` / `demo1234`, técnico demo: `tecnico1@example.com` / `demo5678`). El dump original con datos reales de usuarios **no se sube al repositorio** para proteger su información.

## ▶️ Cómo ejecutarlo localmente

1. Instalar **XAMPP** (o cualquier servidor MySQL local) y **NetBeans IDE** (el proyecto usa componentes de diseño visual de NetBeans, como `org.netbeans.lib.awtextra.AbsoluteLayout`).
2. Descargar el **conector JDBC de MySQL** (`mysql-connector-j`) y agregarlo a las librerías del proyecto en NetBeans, si no está ya incluido.
3. Iniciar MySQL desde el panel de XAMPP.
4. Crear la base de datos `reparaciones` en phpMyAdmin e importar el archivo `database/reparaciones.sql` incluido en este repositorio. Esto crea las tablas `cliente`, `tecnico` y `trabajo`, con un cliente y un técnico de prueba ya cargados.
5. Verificar en `ClienteDAO.java`, `TecnicoDAO.java` y `TrabajoDAO.java` que la URL de conexión coincida con tu configuración local:
   ```java
   String jdbcUrl = "jdbc:mysql://localhost:3306/reparaciones";
   String user = "root";
   String password = "";
   ```
6. Abrir el proyecto en NetBeans (`File > Open Project`) y ejecutar la clase `Inicio.java` (contiene el método `main`).

## 🐞 Pendientes / bugs conocidos

- `Login.java` carga la imagen de fondo con una ruta de archivo directa (`src/assets/fondo4.jpg`), mientras que el resto de las ventanas (`InterfazTecnico`, `InterfazCliente`, `Registro`, `Inicio`) la cargan como recurso del classpath (`getClass().getResource("/assets/...")`). Esto puede provocar que la imagen de la pantalla de Login no se muestre si el programa se ejecuta fuera del directorio raíz del proyecto en NetBeans (por ejemplo, al correr el `.jar` exportado desde otra ubicación).
- Las contraseñas se guardan y comparan en texto plano (sin hash). Para un entorno real se recomendaría usar `password_hash()`/equivalente en Java (por ejemplo, `BCrypt`).
- Cada clase DAO (`ClienteDAO`, `TecnicoDAO`, `TrabajoDAO`) abre su propia conexión JDBC por separado; en un proyecto más grande convendría centralizar la conexión en una sola clase reutilizable.

## 📄 Licencia

Proyecto de uso educativo, desarrollado como parte de una materia universitaria. 
