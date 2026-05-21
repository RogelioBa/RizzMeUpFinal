# RizzMeUpFinal 💘

Proyecto final integrado de **RizzMeUp**, una aplicación de citas universitaria desarrollada en Java con MongoDB.

## Estructura del Repositorio

```
RizzMeUpFinal/
├── RizzMeUp_Rogelio/          # Módulo de gestión de reportes y administración
│   └── src/main/java/
│       ├── datos/             # DAOs (MongoDB)
│       ├── negocio/           # BOs, DTOs, Mappers, Subsistemas
│       └── presentacion/      # Formularios Swing (bandeja, detalle, reportes)
│
└── ProyectoRizzMeUp/          # Proyecto principal del equipo
    ├── DTO/                   # DTOs compartidos
    ├── infraestructura/       # Cliente/Servidor TCP, ActualizarPersonas
    ├── persistencia/          # AccesoDatos, DAOs, MongoConexion
    ├── Negocio/               # Lógica de negocio general
    ├── negocios_*/            # Submódulos por funcionalidad
    ├── Presentacion/          # Vistas principales
    └── RizzMeUp-master/       # Presentación principal (Login, Registro, Swipe, Match)
```

## Tecnologías

- **Java 17+** con Swing (GUI)
- **MongoDB** (base de datos NoSQL)
- **Maven** (gestión de dependencias)
- **TCP Sockets** (comunicación cliente-servidor)
- **Gson** (serialización JSON)

## Configuración

1. Asegúrate de tener **MongoDB** corriendo en `localhost:27017`
2. La base de datos se llama `rizzmeup`
3. Ejecuta `InsertarAdmin.java` para crear el usuario administrador:
   - **Correo:** `admin@rizzmeup.com`
   - **Contraseña:** `admin123`

## Módulos Principales

| Módulo | Descripción |
|--------|-------------|
| `RizzMeUp_Rogelio` | Gestión de reportes y sanciones de usuarios |
| `infraestructura` | Servidor TCP y cliente para comunicación en tiempo real |
| `persistencia` | Acceso a MongoDB |
| `RizzMeUp-master` | Login, registro, exploración de perfiles y matches |

## Autores

- Rogelio (módulo de reportes y administración)
- Equipo RizzMeUp (funcionalidades principales)
