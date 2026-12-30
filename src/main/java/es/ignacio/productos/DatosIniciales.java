package es.ignacio.productos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
@Configuration
public class DatosIniciales {
    @Bean
    CommandLineRunner cargar(ProductoRepository repositorio) {
        return args -> {
            if (repositorio.count() > 0) return;
            repositorio.save(new Producto("Teclado mecánico", "perifericos", new BigDecimal("49.99"), 12));
            repositorio.save(new Producto("Ratón inalámbrico", "perifericos", new BigDecimal("24.50"), 0));
            repositorio.save(new Producto("Monitor 24 pulgadas", "pantallas", new BigDecimal("129.00"), 5));
            repositorio.save(new Producto("Silla ergonómica", "mobiliario", new BigDecimal("189.95"), 3));
        };
    }
}
