package ec.edu.espe.inventory.service;

import ec.edu.espe.inventory.dto.CategoriaReporteDTO;
import ec.edu.espe.inventory.dto.EquipoCaroDTO;
import ec.edu.espe.inventory.dto.ReporteComparativoDTO;
import ec.edu.espe.inventory.entity.CategoriaHardware;
import ec.edu.espe.inventory.entity.EstadoHardware;
import ec.edu.espe.inventory.entity.HardwareEntity;
import ec.edu.espe.inventory.repository.HardwareRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class HardwareService {

    private final HardwareRepository hardwareRepository;
    private final AiService aiService;

    public HardwareService(HardwareRepository hardwareRepository, AiService aiService) {
        this.hardwareRepository = hardwareRepository;
        this.aiService = aiService;
    }

    public List<CategoriaReporteDTO> generarReporteImperativo() {
        List<HardwareEntity> equipos = hardwareRepository.findAll();
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        Map<CategoriaHardware, BigDecimal> valoresTotales = new HashMap<>();
        Map<CategoriaHardware, Integer> cantidades = new HashMap<>();
        Map<CategoriaHardware, HardwareEntity> masCaros = new HashMap<>();

        for (HardwareEntity equipo : equipos) {
            if (equipo.getEstado() == EstadoHardware.ACTIVO
                    && equipo.getFechaCompra().isAfter(fechaLimite)) {

                CategoriaHardware categoria = equipo.getCategoria();

                if (!valoresTotales.containsKey(categoria)) {
                    valoresTotales.put(categoria, BigDecimal.ZERO);
                    cantidades.put(categoria, 0);
                    masCaros.put(categoria, equipo);
                }

                BigDecimal valorActual = valoresTotales.get(categoria);
                valoresTotales.put(categoria, valorActual.add(equipo.getPrecio()));

                int cantidadActual = cantidades.get(categoria);
                cantidades.put(categoria, cantidadActual + 1);

                HardwareEntity equipoMasCaroActual = masCaros.get(categoria);
                if (equipo.getPrecio().compareTo(equipoMasCaroActual.getPrecio()) > 0) {
                    masCaros.put(categoria, equipo);
                }
            }
        }

        List<CategoriaReporteDTO> reporte = new ArrayList<>();

        for (CategoriaHardware categoria : valoresTotales.keySet()) {
            BigDecimal total = valoresTotales.get(categoria);
            int cantidad = cantidades.get(categoria);

            BigDecimal promedio = total.divide(
                    BigDecimal.valueOf(cantidad),
                    2,
                    RoundingMode.HALF_UP
            );

            reporte.add(new CategoriaReporteDTO(
                    categoria,
                    cantidad,
                    total,
                    promedio,
                    convertirAEquipoCaroDTO(masCaros.get(categoria))
            ));
        }

        reporte.sort(Comparator.comparing(r -> r.categoria().name()));
        return reporte;
    }

    public List<CategoriaReporteDTO> generarReporteFuncional() {
        List<HardwareEntity> equipos = hardwareRepository.findAll();
        LocalDate fechaLimite = LocalDate.now().minusYears(5);

        return equipos.stream()
                .filter(equipo -> equipo.getEstado() == EstadoHardware.ACTIVO)
                .filter(equipo -> equipo.getFechaCompra().isAfter(fechaLimite))
                .collect(Collectors.groupingBy(HardwareEntity::getCategoria))
                .entrySet()
                .stream()
                .map(entry -> construirReporteCategoria(entry.getKey(), entry.getValue()))
                .sorted(Comparator.comparing(r -> r.categoria().name()))
                .toList();
    }

    public ReporteComparativoDTO generarReporteComparativo() {
        List<CategoriaReporteDTO> imperativo = generarReporteImperativo();
        List<CategoriaReporteDTO> funcional = generarReporteFuncional();
        String resumenAi = aiService.generarResumenInventario(funcional);

        return new ReporteComparativoDTO(imperativo, funcional, resumenAi);
    }

    private CategoriaReporteDTO construirReporteCategoria(CategoriaHardware categoria, List<HardwareEntity> equiposCategoria) {
        BigDecimal total = equiposCategoria.stream()
                .map(HardwareEntity::getPrecio)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal promedio = total.divide(
                BigDecimal.valueOf(equiposCategoria.size()),
                2,
                RoundingMode.HALF_UP
        );

        Optional<HardwareEntity> equipoMasCaro = equiposCategoria.stream()
                .max(Comparator.comparing(HardwareEntity::getPrecio));

        return new CategoriaReporteDTO(
                categoria,
                equiposCategoria.size(),
                total,
                promedio,
                equipoMasCaro.map(this::convertirAEquipoCaroDTO).orElse(null)
        );
    }

    private EquipoCaroDTO convertirAEquipoCaroDTO(HardwareEntity equipo) {
        return new EquipoCaroDTO(
                equipo.getId(),
                equipo.getModelo(),
                equipo.getCategoria(),
                equipo.getPrecio(),
                equipo.getFechaCompra()
        );
    }
}
