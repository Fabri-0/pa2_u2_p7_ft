package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.DetallePedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.DetallePedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class DetallePedidoService {

    @Inject
    private DetallePedidoRepository detallePedidoRepository;

    // ==================== CREATE - JPA ====================
    public void guardar(DetallePedido detallePedido) {
        this.detallePedidoRepository.create(detallePedido);
    }

    // ===================== READ - JPA =====================
    public Optional<DetallePedido> buscarPorId(Integer id) {
        return this.detallePedidoRepository.read(id);
    }

    // ==================== READ - JPQL =====================
    public Optional<DetallePedido> buscarPorCantidad(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidad(cantidad);
    }

    public List<DetallePedido> listarTodo() {
        return this.detallePedidoRepository.readAll();
    }

    // ================ READ - NATIVE QUERY =================
    public Optional<DetallePedido> buscarPorCantidadNative(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidadNative(cantidad);
    }

    public List<DetallePedido> listarTodoNative() {
        return this.detallePedidoRepository.readAllNative();
    }

    // ================= READ - NAMED QUERY ================
    public Optional<DetallePedido> buscarPorCantidadNamed(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidadNamed(cantidad);
    }

    public Optional<DetallePedido> buscarPorPrecioUnitarioNamed(Double precioUnitario) {
        return this.detallePedidoRepository.readByPrecioUnitarioNamed(precioUnitario);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    public Optional<DetallePedido> buscarPorCantidadNamedNative(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidadNamedNative(cantidad);
    }

    public Optional<DetallePedido> buscarPorPrecioUnitarioNamedNative(Double precioUnitario) {
        return this.detallePedidoRepository.readByPrecioUnitarioNamedNative(precioUnitario);
    }

    // ==================== READ - CRITERIA ===================
    public Optional<DetallePedido> buscarPorCantidadCriteria(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidadCriteria(cantidad);
    }

    public List<DetallePedido> buscarTodoCriteria(Integer cantidadMinima, Double precioMinimo, Double descuentoMinimo) {
        return this.detallePedidoRepository.readAllFiltros(cantidadMinima, precioMinimo, descuentoMinimo);
    }

    // ==================== UPDATE - JPA ====================
    public void actualizar(DetallePedido detallePedido) {
        this.detallePedidoRepository.update(detallePedido);
    }

    // ==================== DELETE - JPA ====================
    public void eliminar(Integer id) {
        this.detallePedidoRepository.delete(id);
    }

}
