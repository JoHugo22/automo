package ec.edu.espe.inventory.service;

import ec.edu.espe.inventory.dto.CategoriaReporteDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AiService {

    public String generarResumenInventario(List<CategoriaReporteDTO> reporte) {
        int totalEquipos = reporte.stream()
                .mapToInt(CategoriaReporteDTO::cantidadEquipos)
                .sum();

        BigDecimal valorTotal = reporte.stream()
                .map(CategoriaReporteDTO::valorTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        String categoriaPrincipal = reporte.stream()
                .max((a, b) -> a.valorTotal().compareTo(b.valorTotal()))
                .map(r -> r.categoria().name())
                .orElse("SIN_DATOS");

        return "Resumen de Inventario ESPE-Tech: se analizaron " + totalEquipos
                + " equipos activos comprados en los ultimos 5 anos. "
                + "El valor total disponible es de $" + valorTotal
                + ". La categoria con mayor valoracion economica es " + categoriaPrincipal
                + ". Se recomienda priorizar mantenimiento preventivo, renovacion tecnologica y control patrimonial.";
    }
}
