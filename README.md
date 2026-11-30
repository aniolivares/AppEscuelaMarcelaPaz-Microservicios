# MPAZ PRO 3.º – Microservicios

Microservicios Spring Boot de la app Android **MPAZ PRO 3.º** (DSY1105 · Duoc UC). Guardan en MySQL (AWS RDS) los desafíos que administra el docente y los resultados de los estudiantes.

| | |
|---|---|
| Integrante | Anita Olivares |
| App Android | https://github.com/aniolivares/AppEscuelaEscritoraMarcelaPaz |
| Tecnología | Java 21 · Spring Boot 4.1.3 · Maven · Spring Data JPA · MySQL 8.4 en AWS RDS · OpenFeign · Lombok |

## Microservicios

| Microservicio | Puerto | Base de datos | Qué guarda |
|---|---|---|---|
| `ms_desafios` | 8080 | `db_desafios` | Asignaturas, estudiantes, desafíos y preguntas |
| `ms_resultados` | 8081 | `db_resultados` | Intentos, respuestas y Pokémon ganados |

`ms_resultados` consulta a `ms_desafios` con **OpenFeign** (`GET /api/desafios/{id}/pauta`) para corregir cada intento. Guarda `estudianteId` y `desafioId` como números, sin clave foránea, porque esos datos viven en la otra base de datos.

## Estructura de paquetes

```
ms_desafios / ms_resultados
├── controller   endpoints REST
├── service      reglas de negocio
├── repository   Spring Data JPA
├── model        entidades (tablas)
├── dto          datos de entrada y salida con validaciones
├── exception    GlobalExceptionHandler (400, 404, 409, 503)
├── config       datos iniciales (solo ms_desafios)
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

## Pasos para ejecutar

1. Iniciar el Learner Lab de AWS Academy y comprobar que la instancia RDS `mpaz-db` esté *Disponible*. Si la IP del PC cambió, actualizar la regla de entrada del grupo de seguridad (puerto 3306, origen "Mi IP").
2. Definir la contraseña de la base de datos como variable de entorno (una sola vez) y reiniciar VS Code:
   ```
   setx DB_PASSWORD "<contraseña de RDS>"
   ```
3. Abrir el repositorio en VS Code y ejecutar `MsDesafiosApplication` (puerto 8080).
4. Ejecutar `MsResultadosApplication` (puerto 8081).
5. Comprobar: `http://localhost:8080/api/asignaturas` debe mostrar las 4 asignaturas.

Las bases de datos `db_desafios` y `db_resultados` se crean solas (`createDatabaseIfNotExist=true`) y las tablas también (`ddl-auto=update`).