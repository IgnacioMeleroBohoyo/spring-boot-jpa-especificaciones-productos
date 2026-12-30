# Filtros dinámicos con JPA Specifications

Proyecto de práctica de Spring Boot para consolidar Spring Data JPA: en lugar de escribir una consulta derivada por cada combinación de filtros, cada filtro es una `Specification` reutilizable y el servicio combina solo los que llegan en la petición.

## Qué hace

- Catálogo de productos en H2 con datos de ejemplo al arrancar.
- `GET /api/productos` acepta filtros opcionales combinables: `categoria`, `precioMax`, `soloEnStock` y `nombre` (contiene, sin distinguir mayúsculas).
- Los resultados salen ordenados por precio y como DTO, no como entidad.
- Ejemplo: `GET /api/productos?categoria=perifericos&soloEnStock=true&precioMax=60`

## Qué consolida

Spring Data JPA (`JpaSpecificationExecutor`), Criteria API a través de `Specification`, DTO con `record` y tests de integración con `@SpringBootTest` sobre H2.

## Tecnologías

Java 21, Spring Boot 3.3, Spring Data JPA, H2, Maven, JUnit 5.

## Cómo ejecutarlo

```bash
mvn test
mvn spring-boot:run
```
