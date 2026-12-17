# MPAZ PRO 3.º – Microservicios

Microservicios Spring Boot de la app Android **MPAZ PRO 3.º** (DSY1105 · Duoc UC). Guardan en MySQL (AWS RDS) los usuarios con sus roles, los desafíos que administra el docente y los resultados de los estudiantes.

| | |
|---|---|
| Integrante | Anita Olivares |
| App Android | https://github.com/aniolivares/AppEscuelaEscritoraMarcelaPaz |
| Tecnología | Java 21 · Spring Boot 4.1.3 · Maven · Spring Data JPA · MySQL 8.4 en AWS RDS · OpenFeign · BCrypt (spring-security-crypto) · Lombok |

## Microservicios

| Microservicio | Puerto | Base de datos | Qué guarda |
|---|---|---|---|
| `ms_desafios` | 8080 | `db_desafios` | Asignaturas, estudiantes, desafíos y preguntas |
| `ms_resultados` | 8081 | `db_resultados` | Intentos, respuestas y Pokémon ganados |
| `ms_usuarios` | 8082 | `db_usuarios` | Usuarios Docente, UTP y Administrador, con contraseña y respuesta secreta cifradas con BCrypt |

`ms_resultados` consulta a `ms_desafios` con **OpenFeign** (`GET /api/desafios/{id}/pauta`) para corregir cada intento. Guarda `estudianteId` y `desafioId` como números, sin clave foránea, porque esos datos viven en la otra base de datos.

## Estructura de paquetes

```
ms_desafios / ms_resultados / ms_usuarios
├── controller   endpoints REST
├── service      reglas de negocio
├── repository   Spring Data JPA
├── model        entidades (tablas)
├── dto          datos de entrada y salida con validaciones
├── exception    GlobalExceptionHandler (400, 401, 403, 404, 409, 503)
├── config       datos iniciales (ms_desafios y ms_usuarios) y BCrypt (ms_usuarios)
└── client       cliente Feign hacia ms_desafios (solo ms_resultados)
```

## Endpoints

### ms_desafios (puerto 8080)

| Método | Ruta | Para qué |
|---|---|---|
| GET | `/api/asignaturas` | Las 4 asignaturas (precargadas) |
| POST, GET | `/api/estudiantes` | Crear y listar estudiantes |
| GET, PUT, DELETE | `/api/estudiantes/{id}` | Ver, editar y eliminar |
| GET | `/api/estudiantes/numero/{numeroLista}` | Buscar por número de lista |
| POST, GET | `/api/desafios` (`?asignaturaId=`) | Crear y listar desafíos activos |
| GET, PUT, DELETE | `/api/desafios/{id}` | Ver, editar y desactivar |
| GET | `/api/desafios/{id}/pauta` | Preguntas con respuesta correcta (para ms_resultados) |
| POST, GET | `/api/desafios/{id}/preguntas` | Crear y listar preguntas sin respuesta correcta |
| PUT, DELETE | `/api/preguntas/{id}` | Editar y eliminar pregunta |

### ms_resultados (puerto 8081)

| Método | Ruta | Para qué |
|---|---|---|
| POST | `/api/intentos` | Registrar un intento: corrige (75 % para aprobar), controla intentos máximos y sortea un Pokémon sin repetir en el primer aprobado |
| GET | `/api/intentos` (`?estudianteId=&asignaturaId=&desafioId=`) | Listar intentos |
| GET | `/api/pokemon?estudianteId=` | Inventario del estudiante |
| PUT | `/api/pokemon/reiniciar` | Marcar como canjeados los Pokémon de una asignatura |

### ms_usuarios (puerto 8082)

| Método | Ruta | Para qué |
|---|---|---|
| POST | `/api/auth/login` | Iniciar sesión (401 si la clave es incorrecta, 403 si la cuenta no está activa) |
| POST | `/api/auth/registro` | Crear cuenta: queda como Docente inactivo hasta que el administrador la active |
| GET | `/api/auth/pregunta/{nombreUsuario}` | Pregunta secreta del usuario |
| POST | `/api/auth/recuperar` | Nueva contraseña si la respuesta secreta es correcta |
| GET | `/api/usuarios` | Listar usuarios (pendientes primero) |
| GET | `/api/usuarios/{id}` | Ver un usuario |
| PUT | `/api/usuarios/{id}/perfil` | Editar nombre y apellido |
| PUT | `/api/usuarios/{id}/password` | Cambiar contraseña con la actual |
| PUT | `/api/usuarios/{id}/admin` | Cambiar rol y activar o desactivar (siempre queda al menos un administrador activo) |
| DELETE | `/api/usuarios/{id}` | Eliminar usuario |

Al arrancar, `ms_usuarios` crea el usuario `admin` si no existe, con la contraseña de la variable de entorno `ADMIN_PASSWORD`. Ninguna contraseña queda en el código.

## Pasos para ejecutar

1. Iniciar el Learner Lab de AWS Academy y comprobar que la instancia RDS `mpaz-db` esté *Disponible*. Si la IP del PC cambió, actualizar la regla de entrada del grupo de seguridad (puerto 3306, origen "Mi IP").
2. Definir la contraseña de la base de datos como variable de entorno (una sola vez) y reiniciar VS Code:
   ```
   setx DB_PASSWORD "<contraseña de RDS>"
   setx ADMIN_PASSWORD "<contraseña del usuario admin>"
   ```
3. Abrir el repositorio en VS Code y ejecutar `MsDesafiosApplication` (puerto 8080).
4. Ejecutar `MsResultadosApplication` (puerto 8081).
5. Ejecutar `MsUsuariosApplication` (puerto 8082).
6. Comprobar: `http://localhost:8080/api/asignaturas` debe mostrar las 4 asignaturas y `http://localhost:8082/api/usuarios` debe mostrar al usuario `admin`.

Las bases de datos `db_desafios`, `db_resultados` y `db_usuarios` se crean solas (`createDatabaseIfNotExist=true`) y las tablas también (`ddl-auto=update`).