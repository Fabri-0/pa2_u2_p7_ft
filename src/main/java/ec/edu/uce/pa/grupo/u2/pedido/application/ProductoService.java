package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepository productoRepository;

    // ==================== CREATE - JPA ====================
    public void guardar(Producto producto) {
        this.productoRepository.create(producto);
    }

    // ===================== READ - JPA =====================
    public Optional<Producto> buscarPorId(Integer id) {
        return this.productoRepository.read(id);
    }

    // ==================== READ - JPQL =====================
    public Optional<Producto> buscarPorNombre(String nombre) {
        return this.productoRepository.readByName(nombre);
    }

    public List<Producto> listarTodo() {
        return this.productoRepository.readAll();
    }

    // ================ READ - NATIVE QUERY =================
    public Optional<Producto> buscarPorNombreNative(String nombre) {
        return this.productoRepository.readByNameNative(nombre);
    }

    public List<Producto> listarTodoNative() {
        return this.productoRepository.readAllNative();
    }

    // ================= READ - NAMED QUERY ================
    public Optional<Producto> buscarPorNombreNamed(String nombre) {
        return this.productoRepository.readByNameNamed(nombre);
    }

    public Optional<Producto> buscarPorStockNamed(Integer stock) {
        return this.productoRepository.readByStockNamed(stock);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    public Optional<Producto> buscarPorNombreNamedNative(String nombre) {
        return this.productoRepository.readByNameNamedNative(nombre);
    }

    public Optional<Producto> buscarPorStockNamedNative(Integer stock) {
        return this.productoRepository.readByStockNamedNative(stock);
    }

    // ==================== READ - CRITERIA ===================
    public Optional<Producto> buscarPorNombreCriteria(String nombre) {
        return this.productoRepository.readByNameCriteria(nombre);
    }

    public List<Producto> buscarTodoCriteria(String nombre, Double precioMinimo, Integer stockMinimo) {
        return this.productoRepository.readAllFiltros(nombre, precioMinimo, stockMinimo);
    }

    // ==================== UPDATE - JPA ====================
    public void actualizar(Producto producto) {
        this.productoRepository.update(producto);
    }

    // ==================== DELETE - JPA ====================
    public void eliminar(Integer id) {
        this.productoRepository.delete(id);
    }

}
