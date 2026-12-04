package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Producto;

public interface ProductoRepository {

    // ==================== CREATE - JPA ====================
    public void create(Producto producto);

    // ===================== READ - JPA =====================
    public Optional<Producto> read(Integer id);

    // ===================== READ - JPQL ====================
    public Optional<Producto> readByName(String nombre);

    public List<Producto> readAll();

    // ================= READ - NATIVE QUERY ================
    public Optional<Producto> readByNameNative(String nombre);

    public List<Producto> readAllNative();

    // ================= READ - NAMED QUERY ================
    public Optional<Producto> readByNameNamed(String nombre);

    public Optional<Producto> readByStockNamed(Integer stock);

    // ================= READ - NAMED NATIVE QUERY ================
    public Optional<Producto> readByNameNamedNative(String nombre);

    public Optional<Producto> readByStockNamedNative(Integer stock);

    // ==================== READ - CRITERIA ===================
    public Optional<Producto> readByNameCriteria(String nombre);

    public List<Producto> readAllFiltros(String nombre, Double precioMinimo, Integer stockMinimo);

    // ==================== UPDATE - JPA ====================
    public void update(Producto producto);

    // ==================== DELETE - JPA ====================
    public void delete(Integer id);

}
