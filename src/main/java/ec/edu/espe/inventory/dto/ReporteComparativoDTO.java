package ec.edu.espe.inventory.dto;

import java.util.List;

public record ReporteComparativoDTO(
        List<CategoriaReporteDTO> reporteImperativo,
        List<CategoriaReporteDTO> reporteFuncional,
        String resumenAi
) {
}
