package ec.edu.espe.inventory.dto;

import ec.edu.espe.inventory.entity.CategoriaHardware;
import java.math.BigDecimal;

public record CategoriaReporteDTO(
        CategoriaHardware categoria,
        int cantidadEquipos,
        BigDecimal valorTotal,
        BigDecimal promedioPrecio,
        EquipoCaroDTO equipoMasCaro
) {
}
