# Documentación de la Base de Datos - Mapa Colaborativo

## Tablas principales
- **usuarios**: datos de los usuarios.
- **sitios_turisticos**: información de los lugares.
- **reseñas**: comentarios con calificación (1–5).
- **fotografias**: URLs de fotos subidas.
- **listas_personalizadas**: listas de sitios guardados por el usuario.
- **lista_sitios**: relación muchos-a-muchos entre listas y sitios.

## Triggers
- **trg_actualizar_calificacion**: actualiza automáticamente la calificación promedio de un sitio cada vez que se agrega o edita una reseña.

## Funciones almacenadas
- `buscar_sitios_cercanos(lat, lon, distancia)` → devuelve sitios a una distancia máxima.
- `perfil_usuario(uid)` → muestra la cantidad de reseñas, fotos y listas de un usuario.

## Vista materializada
- `resumen_contribuciones_usuario`: almacena totales por usuario para consultas rápidas.

## Índices
- Búsqueda rápida por región y tipo en `sitios_turisticos`.
- Índices temporales por fecha en `reseñas` y `fotografias`.

## Propósito
Optimizar consultas y mantener los datos consistentes con lógica automatizada (triggers y funciones PL/pgSQL).
