package es.ignacio.productos;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
@Service
public class ProductoService {
    private final ProductoRepository repositorio;
    public ProductoService(ProductoRepository repositorio) { this.repositorio = repositorio; }
    public record ProductoDto(Long id, String nombre, String categoria, BigDecimal precio, int stock) {
        static ProductoDto de(Producto p) {
            return new ProductoDto(p.getId(), p.getNombre(), p.getCategoria(), p.getPrecio(), p.getStock());
        }
    }
    /** Combina solo los filtros presentes con AND, sin escribir una consulta por cada combinación. */
    public List<ProductoDto> buscar(String categoria, BigDecimal precioMax, boolean soloEnStock, String nombre) {
        Specification<Producto> spec = Specification
            .where(ProductoEspecificaciones.categoria(categoria))
            .and(ProductoEspecificaciones.precioMaximo(precioMax))
            .and(ProductoEspecificaciones.soloEnStock(soloEnStock))
            .and(ProductoEspecificaciones.nombreContiene(nombre));
        return repositorio.findAll(spec, Sort.by("precio")).stream().map(ProductoDto::de).toList();
    }
}
