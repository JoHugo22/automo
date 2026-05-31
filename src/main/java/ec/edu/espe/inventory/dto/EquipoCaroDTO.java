package ec.edu.espe.inventory.dto;

import ec.edu.espe.inventory.entity.CategoriaHardware;
import java.math.BigDecimal;
import java.time.LocalDate;

public record EquipoCaroDTO(
        Long id,
        String modelo,
        CategoriaHardware categoria,
        BigDecimal precio,
        LocalDate fechaCompra
) {
}
