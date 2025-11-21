-- Creación de la base de datos Mapa Turístico Colaborativo
CREATE TABLE usuarios (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    biografia TEXT,
    fecha_creacion TIMESTAMP DEFAULT NOW()
);

CREATE TABLE sitios_turisticos (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT,
    tipo VARCHAR(50) CHECK (tipo IN ('Parque','Museo','Restaurante','Teatro','Otro')),
    latitud DECIMAL(9,6),
    longitud DECIMAL(9,6),
    region VARCHAR(100),
    calificacion_promedio DECIMAL(3,2) DEFAULT 0.00
);

CREATE TABLE reseñas (
    id SERIAL PRIMARY KEY,
    contenido TEXT NOT NULL,
    calificacion INT CHECK (calificacion BETWEEN 1 AND 5),
    fecha TIMESTAMP DEFAULT NOW(),
    usuario_id INT REFERENCES usuarios(id) ON DELETE CASCADE,
    sitio_id INT REFERENCES sitios_turisticos(id) ON DELETE CASCADE
);

CREATE TABLE fotografias (
    id SERIAL PRIMARY KEY,
    url TEXT NOT NULL,
    fecha TIMESTAMP DEFAULT NOW(),
    usuario_id INT REFERENCES usuarios(id) ON DELETE CASCADE,
    sitio_id INT REFERENCES sitios_turisticos(id) ON DELETE CASCADE
);

CREATE TABLE listas_personalizadas (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    descripcion TEXT,
    fecha TIMESTAMP DEFAULT NOW(),
    usuario_id INT REFERENCES usuarios(id) ON DELETE CASCADE
);

CREATE TABLE lista_sitios (
    lista_id INT REFERENCES listas_personalizadas(id) ON DELETE CASCADE,
    sitio_id INT REFERENCES sitios_turisticos(id) ON DELETE CASCADE,
    PRIMARY KEY (lista_id, sitio_id)
);


CREATE INDEX idx_sitios_region ON sitios_turisticos(region);
CREATE INDEX idx_sitios_tipo ON sitios_turisticos(tipo);
CREATE INDEX idx_reseñas_fecha ON reseñas(fecha);
CREATE INDEX idx_fotografias_fecha ON fotografias(fecha);


CREATE OR REPLACE FUNCTION actualizar_calificacion_promedio()
RETURNS TRIGGER AS $$
BEGIN
    UPDATE sitios_turisticos
    SET calificacion_promedio = (
        SELECT ROUND(AVG(calificacion)::numeric, 2)
        FROM reseñas WHERE sitio_id = NEW.sitio_id
    )
    WHERE id = NEW.sitio_id;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_actualizar_calificacion
AFTER INSERT OR UPDATE ON reseñas
FOR EACH ROW
EXECUTE FUNCTION actualizar_calificacion_promedio();

-- Función: Buscar sitios cercanos (radio en metros)
CREATE OR REPLACE FUNCTION buscar_sitios_cercanos(lat DECIMAL, lon DECIMAL, distancia INT)
RETURNS TABLE(
    id INT,
    nombre VARCHAR,
    tipo VARCHAR,
    distancia_metros DECIMAL
)
AS $$
BEGIN
    RETURN QUERY
    SELECT s.id, s.nombre, s.tipo,
           (111000 * SQRT(POWER(s.latitud - lat, 2) + POWER(s.longitud - lon, 2))) AS distancia_metros
    FROM sitios_turisticos s
    WHERE (111000 * SQRT(POWER(s.latitud - lat, 2) + POWER(s.longitud - lon, 2))) <= distancia;
END;
$$ LANGUAGE plpgsql;

-- Función: Perfil del usuario
CREATE OR REPLACE FUNCTION perfil_usuario(uid INT)
RETURNS TABLE(
    total_reseñas INT,
    total_fotos INT,
    total_listas INT
)
AS $$
BEGIN
    RETURN QUERY
    SELECT 
      (SELECT COUNT(*) FROM reseñas WHERE usuario_id = uid),
      (SELECT COUNT(*) FROM fotografias WHERE usuario_id = uid),
      (SELECT COUNT(*) FROM listas_personalizadas WHERE usuario_id = uid);
END;
$$ LANGUAGE plpgsql;

-- Vista materializada: resumen de contribuciones
CREATE MATERIALIZED VIEW resumen_contribuciones_usuario AS
SELECT 
    u.id AS usuario_id,
    u.nombre,
    COUNT(DISTINCT r.id) AS total_reseñas,
    COUNT(DISTINCT f.id) AS total_fotos,
    COUNT(DISTINCT l.id) AS total_listas
FROM usuarios u
LEFT JOIN reseñas r ON r.usuario_id = u.id
LEFT JOIN fotografias f ON f.usuario_id = u.id
LEFT JOIN listas_personalizadas l ON l.usuario_id = u.id
GROUP BY u.id, u.nombre;

CREATE UNIQUE INDEX idx_resumen_usuario ON resumen_contribuciones_usuario(usuario_id);

-- Datos iniciales
INSERT INTO usuarios (nombre,email,password_hash,biografia)
VALUES ('Benoit','benoit@example.com','hash123','Estudiante IMT');

INSERT INTO sitios_turisticos (nombre,descripcion,tipo,latitud,longitud,region)
VALUES ('Museo Nacional','Museo histórico','Museo',-33.44,-70.65,'Santiago'),
       ('Parque Central','Parque principal de la ciudad','Parque',-33.45,-70.64,'Santiago'),
       ('Teatro Principal','Obras clásicas','Teatro',-33.46,-70.66,'Santiago');
