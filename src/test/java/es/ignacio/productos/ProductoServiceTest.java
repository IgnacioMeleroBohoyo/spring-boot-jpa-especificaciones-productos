package es.ignacio.productos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;
@SpringBootTest
class ProductoServiceTest {
    @Autowired ProductoService servicio;
    @Autowired ProductoRepository repositorio;
    @BeforeEach
    void preparar() {
        repositorio.deleteAll();
        repositorio.save(new Producto("Teclado mecánico", "perifericos", new BigDecimal("49.99"), 12));
        repositorio.save(new Producto("Ratón inalámbrico", "perifericos", new BigDecimal("24.50"), 0));
        repositorio.save(new Producto("Monitor 24 pulgadas", "pantallas", new BigDecimal("129.00"), 5));
    }
    @Test
    void sinFiltrosDevuelveTodoOrdenadoPorPrecio() {
        assertThat(servicio.buscar(null, null, false, null))
            .extracting(ProductoService.ProductoDto::nombre)
            .containsExactly("Ratón inalámbrico", "Teclado mecánico", "Monitor 24 pulgadas");
    }
    @Test
    void combinaCategoriaYStock() {
        assertThat(servicio.buscar("PERIFERICOS", null, true, null))
            .extracting(ProductoService.ProductoDto::nombre)
            .containsExactly("Teclado mecánico");
    }
    @Test
    void filtraPorPrecioMaximoYNombre() {
        assertThat(servicio.buscar(null, new BigDecimal("50"), false, "teclado")).hasSize(1);
        assertThat(servicio.buscar(null, new BigDecimal("10"), false, null)).isEmpty();
    }
}
