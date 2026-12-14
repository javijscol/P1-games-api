# Games API — Gestión de Plataformas y Videojuegos

Autor/a: Tu Nombre y Apellidos — 2º DAW DWES Proyecto 1

## Tema

API REST desarrollada con Spring Boot para gestionar plataformas de videojuegos (recurso principal) y su catálogo de videojuegos asociados (recurso secundario). Cada videojuego pertenece a una única plataforma identificada mediante su `platformId`, almacenándose todos los datos en memoria sin base de datos.

## Cómo arrancarla

./mvnw spring-boot:run (en PowerShell: .\mvnw.cmd spring-boot:run)

La API queda escuchando en http://localhost:8080. Al arrancar se cargan automáticamente 5 plataformas y 8 videojuegos de ejemplo.

## Endpoints

| Método | Ruta | Qué hace | Respuestas |
|---|---|---|---|
| GET | `/api/v1/platforms` | Lista todas las plataformas | 200 |
| GET | `/api/v1/platforms/{id}` | Obtiene una plataforma por su id | 200, 404 |
| POST | `/api/v1/platforms` | Crea una nueva plataforma | 201 + Location, 409 |
| PUT | `/api/v1/platforms/{id}` | Reemplaza los datos de una plataforma | 200, 404, 409 |
| DELETE | `/api/v1/platforms/{id}` | Elimina una plataforma sin juegos | 204, 404, 409 |
| GET | `/api/v1/platforms/{id}/games` | Lista los videojuegos de una plataforma | 200, 404 |
| GET | `/api/v1/games` | Lista videojuegos (filtros opcionales `?genre=` y `?platformId=`) | 200 |
| GET | `/api/v1/games/{id}` | Obtiene un videojuego por su id | 200, 404 |
| POST | `/api/v1/games` | Crea un videojuego asociado a una plataforma | 201 + Location, 400, 404 |
| DELETE | `/api/v1/games/{id}` | Elimina un videojuego por su id | 204, 404 |
| PUT | `/api/v1/games/{id}` | Actualiza los datos de un videojuego (Ampliación) | 200, 400, 404 |
| GET | `/api/v1/platforms/{id}/stats` | Resumen estadístico de juegos de una plataforma (Ampliación) | 200, 404 |

## Reglas de negocio

* **404 Not Found:** Cuando se consulta, modifica o elimina una plataforma o videojuego cuyo `id` no existe, o al crear/actualizar un videojuego indicando un `platformId` inexistente.
* **409 Conflict:** Al crear o modificar una plataforma con un `name` que ya pertenece a otra plataforma (ignorando mayúsculas/minúsculas), y al intentar eliminar una plataforma que todavía tiene videojuegos asociados.
* **400 Bad Request:** Al crear o actualizar un videojuego con un precio negativo (`price < 0`) o con una fecha de lanzamiento (`releaseDate`) posterior a la fecha actual.

## Ampliaciones hechas

* **PUT del recurso secundario (`PUT /api/v1/games/{id}`):** Permite actualizar un videojuego existente aplicando las mismas validaciones de negocio (404 y 400).
* **Dos filtros opcionales combinados (`GET /api/v1/games?genre=...&platformId=...`):** Permite filtrar el catálogo de juegos por género, por plataforma o por ambos criterios simultáneamente.
* **Endpoint de estadísticas con Streams (`GET /api/v1/platforms/{id}/stats`):** Calcula el total de videojuegos, precio medio, precio máximo y distribución por género de una plataforma mediante Java Streams.

## Decisiones

* Se ha incluido el campo `platformName` en `GameResponse` mediante `GameMapper` para enriquecer la respuesta JSON sin contaminar el modelo interno `Game`.
* En `SampleData`, la 5ª plataforma (*Google Stadia*) se inicializa sin videojuegos asociados para facilitar la comprobación directa del borrado con código `204 No Content`.