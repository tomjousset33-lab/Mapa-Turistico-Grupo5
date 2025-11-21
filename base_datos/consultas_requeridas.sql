-- 1. Calificación promedio y conteo por tipo de sitio
SELECT 
    tipo, 
    ROUND(AVG(calificacion_promedio), 2) as promedio_calificacion, 
    COUNT(r.id) as total_resenas
FROM sitios_turisticos s
LEFT JOIN reseñas r ON s.id = r.sitio_id
GROUP BY s.tipo;

-- 2. Top 5 usuarios más activos en últimos 6 meses
WITH reseñas_recientes AS (
  SELECT usuario_id, COUNT(*) AS total
  FROM reseñas
  WHERE fecha > NOW() - INTERVAL '6 months'
  GROUP BY usuario_id
)
SELECT u.nombre, r.total
FROM reseñas_recientes r
JOIN usuarios u ON u.id = r.usuario_id
ORDER BY r.total DESC
LIMIT 5;

-- 3. Restaurantes a menos de 100 m de un Teatro
SELECT r.nombre AS restaurante, t.nombre AS teatro,
       (111000 * SQRT(POWER(r.latitud - t.latitud,2) + POWER(r.longitud - t.longitud,2))) AS distancia
FROM sitios_turisticos r
JOIN sitios_turisticos t ON t.tipo='Teatro'
WHERE r.tipo='Restaurante'
AND (111000 * SQRT(POWER(r.latitud - t.latitud,2) + POWER(r.longitud - t.longitud,2))) < 100;

-- 4. Sitios con valoración inusual
SELECT nombre, calificacion_promedio
FROM sitios_turisticos s
JOIN (
  SELECT sitio_id, COUNT(*) AS total
  FROM reseñas GROUP BY sitio_id
) r ON s.id=r.sitio_id
WHERE s.calificacion_promedio > 4.5 AND r.total < 10;

-- 5. Popularidad por región
SELECT region, COUNT(r.id) AS total_reseñas
FROM sitios_turisticos s
LEFT JOIN reseñas r ON r.sitio_id=s.id
GROUP BY region
ORDER BY total_reseñas DESC;

-- 6. Trigger ya implementado

-- 7. Sitios sin contribuciones en 3 meses
SELECT s.nombre, s.tipo, MAX(GREATEST(COALESCE(r.fecha, '1900-01-01'), COALESCE(f.fecha, '1900-01-01'))) AS ultima_fecha
FROM sitios_turisticos s
LEFT JOIN reseñas r ON r.sitio_id=s.id
LEFT JOIN fotografias f ON f.sitio_id=s.id
GROUP BY s.id, s.nombre, s.tipo
HAVING MAX(GREATEST(COALESCE(r.fecha, '1900-01-01'), COALESCE(f.fecha, '1900-01-01'))) < NOW() - INTERVAL '3 months';

-- 8. Reseñas más largas de usuarios con promedio > 4.0
WITH promedio_usuario AS (
  SELECT usuario_id, AVG(calificacion) AS prom FROM reseñas GROUP BY usuario_id
)
SELECT u.nombre, s.nombre AS sitio, r.contenido
FROM reseñas r
JOIN usuarios u ON u.id=r.usuario_id
JOIN sitios_turisticos s ON s.id=r.sitio_id
JOIN promedio_usuario p ON p.usuario_id=u.id
WHERE p.prom > 4.0
ORDER BY LENGTH(r.contenido) DESC
LIMIT 3;

