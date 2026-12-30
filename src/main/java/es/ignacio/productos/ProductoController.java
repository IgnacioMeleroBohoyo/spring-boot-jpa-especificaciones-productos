package es.ignacio.productos;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService servicio;
    public ProductoController(ProductoService servicio) { this.servicio = servicio; }
    @GetMapping
    public List<ProductoService.ProductoDto> buscar(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) BigDecimal precioMax,
            @RequestParam(defaultValue = "false") boolean soloEnStock,
            @RequestParam(required = false) String nombre) {
        return servicio.buscar(categoria, precioMax, soloEnStock, nombre);
    }
}
