package ec.edu.espe.inventory.service;

import ec.edu.espe.inventory.entity.CategoriaHardware;
import ec.edu.espe.inventory.entity.EstadoHardware;
import ec.edu.espe.inventory.entity.HardwareEntity;
import ec.edu.espe.inventory.repository.HardwareRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class DataSeederService {

    private final HardwareRepository hardwareRepository;
    private final Random random = new Random();

    public DataSeederService(HardwareRepository hardwareRepository) {
        this.hardwareRepository = hardwareRepository;
    }

    public void generarDatosIniciales() {
        if (hardwareRepository.count() > 0) {
            return;
        }

        CategoriaHardware[] categorias = CategoriaHardware.values();
        EstadoHardware[] estados = EstadoHardware.values();
        List<HardwareEntity> registros = new ArrayList<>();

        for (int i = 1; i <= 10000; i++) {
            CategoriaHardware categoria = categorias[random.nextInt(categorias.length)];
            EstadoHardware estado = estados[random.nextInt(estados.length)];
            BigDecimal precio = BigDecimal.valueOf(400 + random.nextInt(9600));

            LocalDate fechaCompra = LocalDate.now()
                    .minusYears(random.nextInt(9))
                    .minusMonths(random.nextInt(12))
                    .minusDays(random.nextInt(28));

            HardwareEntity hardware = new HardwareEntity(
                    "Modelo-" + i,
                    categoria,
                    precio,
                    fechaCompra,
                    estado
            );

            registros.add(hardware);
        }

        hardwareRepository.saveAll(registros);
    }
}
