# LaboratorioV - APIs REST con Spring Boot

## Descripción

Este proyecto implementa **10 APIs REST independientes** desarrolladas con **Spring Boot** y **Maven**, aplicando los conceptos de HTTP, JSON, controladores REST y operaciones CRUD utilizando listas en memoria (sin base de datos).

Cada API expone los siguientes endpoints:

| Método | Endpoint                  | Descripción                          |
|--------|----------------------------|---------------------------------------|
| GET    | `/api/{recurso}`          | Obtiene todos los registros           |
| GET    | `/api/{recurso}/{id}`     | Obtiene un registro por su ID         |
| POST   | `/api/{recurso}`          | Crea un nuevo registro                |
| PUT    | `/api/{recurso}/{id}`     | Reemplaza un registro completo        |
| PATCH  | `/api/{recurso}/{id}`     | Actualiza parcialmente un registro    |
| DELETE | `/api/{recurso}/{id}`     | Elimina un registro                   |

## APIs incluidas

1. **Productos** — `/api/productos`
2. **Estudiantes** — `/api/estudiantes`
3. **Libros** — `/api/libros`
4. **Empleados** — `/api/empleados`
5. **Peliculas** — `/api/peliculas`
6. **Cursos** — `/api/cursos`
7. **Vehiculos** — `/api/vehiculos`
8. **Tareas** — `/api/tareas`
9. **Clientes** — `/api/clientes`
10. **Pedidos** — `/api/pedidos`

Cada API arranca precargada con al menos 5 registros de ejemplo.

## Requisitos

- Java 17+
- Maven 3.9+
- Postman (para pruebas)

## Cómo ejecutar el proyecto

```bash
# Clonar el repositorio
git clone <URL-del-repositorio>
cd spring-apis-lab

# Ejecutar con Maven
mvn spring-boot:run
```

La aplicación quedará disponible en:

```
http://localhost:8080
```

## Estructura del proyecto

```
spring-apis-lab/
│
├── pom.xml
├── README.md
├── .gitignore
│
├── postman/
│   └── APIs_REST_LaboratorioV.postman_collection.json
│
└── src/main/java/com/lab/apis/
    │
    ├── ApisApplication.java
    │
    ├── controller/
    │   ├── ProductoController.java
    │   ├── EstudianteController.java
    │   ├── LibroController.java
    │   ├── EmpleadoController.java
    │   ├── PeliculaController.java
    │   ├── CursoController.java
    │   ├── VehiculoController.java
    │   ├── TareaController.java
    │   ├── ClienteController.java
    │   └── PedidoController.java
    │
    └── model/
        ├── Producto.java
        ├── Estudiante.java
        ├── Libro.java
        ├── Empleado.java
        ├── Pelicula.java
        ├── Curso.java
        ├── Vehiculo.java
        ├── Tarea.java
        ├── Cliente.java
        └── Pedido.java
```

## Ejemplo de PATCH

**Tareas** — actualizar únicamente el estado de completada:

```json
PATCH /api/tareas/1
{
    "completada": true
}
```

**Pedidos** — actualizar únicamente el estado:

```json
PATCH /api/pedidos/1
{
    "estado": "ENVIADO"
}
```

## Pruebas con Postman

Se incluye la colección `postman/APIs_REST_LaboratorioV.postman_collection.json`, organizada en 10 carpetas (una por cada API), cada una con los 6 requests correspondientes (GET todos, GET por ID, POST, PUT, PATCH, DELETE).

Para importarla:

1. Abrir Postman.
2. Clic en **Import**.
3. Seleccionar el archivo `postman/APIs_REST_LaboratorioV.postman_collection.json`.
4. Probar cada endpoint contra `http://localhost:8080`.

## Autor

Laboratorio desarrollado como parte del curso de desarrollo de APIs REST.
