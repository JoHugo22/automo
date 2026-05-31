# ESPE-Tech Inventory

## Comparativa de Paradigmas de Programacion
### Resolucion Algoritmica en Spring Boot 3.4+

Este proyecto implementa un modulo de inventario de equipos tecnologicos para el ecosistema ESPE-Tech. El sistema procesa 10.000 registros de hardware, filtra equipos activos comprados en los ultimos cinco anos, los agrupa por categoria y genera reportes analiticos de disponibilidad y valoracion economica.

## Tecnologias utilizadas

- Java 17
- Spring Boot 3.4.0
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Arquitectura del proyecto

- Capa de Persistencia: `HardwareEntity`, enums y `HardwareRepository`.
- Capa de Negocio: `HardwareService` con implementacion imperativa y funcional.
- Capa Web: `HardwareController` con endpoints REST.
- Capa AI: `AiService` para generar un resumen dinamico del inventario.

## Endpoints

```text
GET http://localhost:8080/api/hardware/reporte/imperativo
GET http://localhost:8080/api/hardware/reporte/funcional
GET http://localhost:8080/api/hardware/reporte/comparativo
```

## Comparacion de paradigmas

| Criterio | Paradigma Imperativo | Paradigma Funcional |
|---|---|---|
| Lineas de codigo | Mayor cantidad | Menor cantidad |
| Legibilidad | Clara paso a paso | Compacta y expresiva |
| Mantenimiento | Puede volverse extenso | Mas facil de modificar |
| Aprendizaje | Simple para principiantes | Requiere conocer Streams |
| Uso de acumuladores | Manual | Automatizado con Collectors |

## Conclusion

Ambos enfoques resuelven correctamente el problema planteado. El paradigma imperativo permite observar el procedimiento interno paso a paso, mientras que el paradigma funcional ofrece una solucion moderna, compacta y mas facil de mantener usando Java Streams API.

## Ejecucion

```bash
mvn spring-boot:run
```

Luego probar:

```text
http://localhost:8080/api/hardware/reporte/comparativo
```

## Autor

Sebastian Hugo Loyo Grande
