# Mapa Colaborativo de Sitios Turísticos - Grupo 5

##  Descripción
Aplicación colaborativa donde los usuarios pueden compartir, calificar y descubrir sitios turísticos en un mapa interactivo.

##  Tecnologías
- **Base de Datos:** PostgreSQL  
- **Backend:** Spring Boot (Java, SQL nativo, JWT)  
- **Frontend:** Vue.js (no requerido en esta entrega)  
- **Herramientas:** Axios, GitHub, Postman  

---

##  Base de Datos
Ubicación: `/base_datos/script_base_datos.sql`  
Incluye:
- Tablas normalizadas
- Triggers
- Funciones almacenadas
- Vista materializada
- Índices
- Datos de prueba

Consultas requeridas → `/base_datos/consultas_requeridas.sql`

---

## Backend
- Proyecto Spring Boot con endpoints REST.
- Conexión directa a PostgreSQL usando `JdbcTemplate`.
- Implementación de JWT para autenticación.

---

## Instrucciones de ejecución
1. Crear base de datos `mapa_turistico` en PostgreSQL.  
2. Ejecutar `base_datos/script_base_datos.sql`.  
3. En `backend/src/main/resources/application.properties`, configurar usuario y contraseña de PostgreSQL.  
4. Ejecutar el backend con:
   ```bash
   mvn spring-boot:run
5. Probar la API con Postman:
   - POST /auth/register
   - POST /auth/login → copiar el token JWT
   - En las demás rutas protegidas, usar Authorization: Bearer <token>
Al correr el proyecto, estará disponible en:
http://localhost:8080
