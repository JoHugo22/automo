package ec.edu.espe.inventory.config;

import ec.edu.espe.inventory.service.DataSeederService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final DataSeederService dataSeederService;

    public DataInitializer(DataSeederService dataSeederService) {
        this.dataSeederService = dataSeederService;
    }

    @Override
    public void run(String... args) {
        dataSeederService.generarDatosIniciales();
        System.out.println("Se generaron 10.000 registros de hardware para ESPE-Tech.");
    }
}
