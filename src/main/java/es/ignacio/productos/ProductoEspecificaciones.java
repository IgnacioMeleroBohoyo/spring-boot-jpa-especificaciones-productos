package es.ignacio.productos;
import org.springframework.data.jpa.domain.Specification;
import java.math.BigDecimal;
/** Cada filtro es una Specification reutilizable; los que no se piden devuelven null y no filtran. */
public final class ProductoEspecificaciones {
    private ProductoEspecificaciones() {}
    public static Specification<Producto> categoria(String categoria) {
        return categoria == null || categoria.isBlank() ? null
            : (raiz, consulta, cb) -> cb.equal(cb.lower(raiz.get("categoria")), categoria.toLowerCase());
    }
    public static Specification<Producto> precioMaximo(BigDecimal precioMax) {
        return precioMax == null ? null
            : (raiz, consulta, cb) -> cb.lessThanOrEqualTo(raiz.get("precio"), precioMax);
    }
    public static Specification<Producto> soloEnStock(boolean soloEnStock) {
        return !soloEnStock ? null
            : (raiz, consulta, cb) -> cb.greaterThan(raiz.get("stock"), 0);
    }
    public static Specification<Producto> nombreContiene(String texto) {
        return texto == null || texto.isBlank() ? null
            : (raiz, consulta, cb) -> cb.like(cb.lower(raiz.get("nombre")), "%" + texto.toLowerCase() + "%");
    }
}
