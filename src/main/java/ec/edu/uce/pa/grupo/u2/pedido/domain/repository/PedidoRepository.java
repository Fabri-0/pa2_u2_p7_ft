package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pedido;

public interface PedidoRepository {

    // ==================== CREATE - JPA ====================
    public void create(Pedido pedido);

    // ===================== READ - JPA =====================
    public Optional<Pedido> read(Integer id);

    // ===================== READ - JPQL ====================
    public Optional<Pedido> readByNumber(String numero);

    public List<Pedido> readAll();

    // ================= READ - NATIVE QUERY ================
    public Optional<Pedido> readByNumberNative(String numero);

    public List<Pedido> readAllNative();

    // ================= READ - NAMED QUERY ================
    public Optional<Pedido> readByNumberNamed(String numero);

    public Optional<Pedido> readByProductNamed(String producto);

    // ================= READ - NAMED NATIVE QUERY ================
    public Optional<Pedido> readByNumberNamedNative(String numero); 

    public Optional<Pedido> readByProductNamedNative(String producto);

    // ==================== READ - CRITERIA ===================
    public Optional<Pedido> readByNumberCriteria(String numero);

    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo);

    // ==================== UPDATE - JPA ====================
    public void update(Pedido pedido);

    // ==================== DELETE - JPA ====================
    public void delete(Integer id);

}
