package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;

public interface PagoRepository {

    // ==================== CREATE - JPA ====================
    public void create(Pago pago);

    // ===================== READ - JPA =====================
    public Optional<Pago> read(Integer id);

    // ===================== READ - JPQL ====================
    public Optional<Pago> readByEstado(String estado);

    public List<Pago> readAll();

    // ================= READ - NATIVE QUERY ================
    public Optional<Pago> readByEstadoNative(String estado);

    public List<Pago> readAllNative();

    // ================= READ - NAMED QUERY ================
    public Optional<Pago> readByEstadoNamed(String estado);

    public Optional<Pago> readByMetodoPagoNamed(String metodoPago);

    // ================= READ - NAMED NATIVE QUERY ================
    public Optional<Pago> readByEstadoNamedNative(String estado);

    public Optional<Pago> readByMetodoPagoNamedNative(String metodoPago);

    // ==================== READ - CRITERIA ===================
    public Optional<Pago> readByEstadoCriteria(String estado);

    public List<Pago> readAllFiltros(String estado, String metodoPago, Double montoMinimo);

    // ==================== UPDATE - JPA ====================
    public void update(Pago pago);

    // ==================== DELETE - JPA ====================
    public void delete(Integer id);

}
