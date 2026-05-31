package ec.edu.espe.inventory.controller;

import ec.edu.espe.inventory.dto.CategoriaReporteDTO;
import ec.edu.espe.inventory.dto.ReporteComparativoDTO;
import ec.edu.espe.inventory.service.HardwareService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/hardware")
public class HardwareController {

    private final HardwareService hardwareService;

    public HardwareController(HardwareService hardwareService) {
        this.hardwareService = hardwareService;
    }

    @GetMapping("/reporte/imperativo")
    public List<CategoriaReporteDTO> reporteImperativo() {
        return hardwareService.generarReporteImperativo();
    }

    @GetMapping("/reporte/funcional")
    public List<CategoriaReporteDTO> reporteFuncional() {
        return hardwareService.generarReporteFuncional();
    }

    @GetMapping("/reporte/comparativo")
    public ReporteComparativoDTO reporteComparativo() {
        return hardwareService.generarReporteComparativo();
    }
}
