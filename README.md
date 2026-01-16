# Favoritos de Spotify 🛒

Favoritos de Spotify nació como un reto práctico de consumo de APIs externas. 
Para este caso escogí Spotify, al proveer documentación clara que me permitió gestionar adecuadamente el uso de
la información.

Con esta aplicación, el usuario puede almacenar en base de datos local sus canciones favoritas y tener un registro no dependiente de internet.

## 🚀 Tecnologías principales

- Java 21
- Spring Boot
- Spring Security + JWT + Nimbus JOSE
- Spring Data JPA
- Hibernate
- REST API
- WebClient
- Maven
- Base de datos: PostgreSQL
- Docker

## 🔐 Seguridad y Autenticación

El módulo de autenticación sigue principios de Clean Architecture, separando claramente:

- Dominio: reglas de negocio y modelos centrales
- Aplicación: casos de uso (login, registro, validación)
- Infraestructura: implementación de JWT, repositorios y seguridad
- Entrypoints: controladores REST

## Características

- Autenticación y autorización mediante JWT
- Filtros personalizados de Spring Security
- Separación de responsabilidades entre capas
- Manejo centralizado de errores de seguridad

## 🧩 Arquitectura del proyecto
#### Enfoque híbrido

- Auth → Clean Architecture.
- Resto del dominio → Arquitectura feature‑based.

Esto permite:
- Máxima claridad en un módulo crítico como autenticación.
- Escalabilidad y organización por contexto funcional en el resto del sistema

El proyecto utiliza DTOs para:

- Mapear solo los valores requeridos para el proyecto.
- Evitar exponer entidades directamente.
- Controlar el contrato de la API.
- Facilitar validaciones y evolución del modelo.

Incluye:

- DTOs de request y response
- Conversión explícita entre entidades y DTOs.

### ⚠️ Manejo de Excepciones

- Excepciones personalizadas por dominio
- @ControllerAdvice para manejo global
- Respuestas de error claras y consistentes


### 📄 Paginación

- La API implementa paginación usando Pageable de Spring:
- Soporte para page, size y sort
- Respuestas optimizadas para listados grandes
- Compatible con frontend moderno (Angular, React, etc.)

## 🧪 Enfoque del proyecto

OsenShop está diseñado como:

- Proyecto demostrativo de backend profesional.
- Buenas prácticas en consumo de APIs externas.

Especial énfasis en:

- Arquitectura limpia
- Seguridad
- Modularidad
- Legibilidad del código

## 📌 Próximas mejoras

- Tests unitarios y de integración.
- Documentación con OpenAPI / Swagger.
- Sección de música por categorías.
- Front: mostrar errores o advertencias al usuario.
