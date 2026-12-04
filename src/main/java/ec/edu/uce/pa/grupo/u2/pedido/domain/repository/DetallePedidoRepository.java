package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.DetallePedido;

public interface DetallePedidoRepository {

    // ==================== CREATE - JPA ====================
    public void create(DetallePedido detallePedido);

    // ===================== READ - JPA =====================
    public Optional<DetallePedido> read(Integer id);

    // ===================== READ - JPQL ====================
    public Optional<DetallePedido> readByCantidad(Integer cantidad);

    public List<DetallePedido> readAll();

    // ================= READ - NATIVE QUERY ================
    public Optional<DetallePedido> readByCantidadNative(Integer cantidad);

    public List<DetallePedido> readAllNative();

    // ================= READ - NAMED QUERY ================
    public Optional<DetallePedido> readByCantidadNamed(Integer cantidad);

    public Optional<DetallePedido> readByPrecioUnitarioNamed(Double precioUnitario);

    // ================= READ - NAMED NATIVE QUERY ================
    public Optional<DetallePedido> readByCantidadNamedNative(Integer cantidad);

    public Optional<DetallePedido> readByPrecioUnitarioNamedNative(Double precioUnitario);

    // ==================== READ - CRITERIA ===================
    public Optional<DetallePedido> readByCantidadCriteria(Integer cantidad);

    public List<DetallePedido> readAllFiltros(Integer cantidadMinima, Double precioMinimo, Double descuentoMinimo);

    // ==================== UPDATE - JPA ====================
    public void update(DetallePedido detallePedido);

    // ==================== DELETE - JPA ====================
    public void delete(Integer id);

}
