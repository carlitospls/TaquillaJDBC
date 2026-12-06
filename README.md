# TaquillaJDBC

Simulacro de examen de recuperación de **Desarrollo Web en Entorno Servidor** (2º DAW).
Gestión de conciertos y salas con Spring Boot MVC, Thymeleaf y JDBC sobre H2.

## Tecnologías

- Java 21 · Spring Boot 4.1.2 · Maven
- Spring MVC + Thymeleaf
- JDBC (`DataSource`) + H2 en memoria
- Bean Validation · Lombok · Bootstrap 5

## Ejercicios

- [x] **1. Entradas y venta:** columna nueva validada, venta por `POST` con reglas de negocio y mensajes flash (PRG).
- [X] **2. Filtro ampliado:** artista, solo próximos, ordenación y límite con API Stream.
- [ ] **3. Estadísticas por sala:** consulta agregada (`LEFT JOIN` + `COUNT` + `COALESCE`) devuelta como DTO.

## Ejecutar

./mvnw spring-boot:run

- App: http://localhost:8080
- Consola H2: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:taquilladb`, usuario `sa`, sin contraseña)
