package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.DetallePedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.DetallePedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class DetallePedidoRepositoryImpl implements DetallePedidoRepository {

    @Inject
    private EntityManager entityManager;

    // ==================== CREATE - JPA ====================
    @Override
    public void create(DetallePedido detallePedido) {
        this.entityManager.persist(detallePedido);
    }

    // ===================== READ - JPA =====================
    @Override
    public Optional<DetallePedido> read(Integer id) {
        DetallePedido detallePedido = this.entityManager.find(DetallePedido.class, id);
        return Optional.ofNullable(detallePedido);
    }

    // ==================== READ - JPQL =====================
    @Override
    public Optional<DetallePedido> readByCantidad(Integer cantidad) {
        TypedQuery<DetallePedido> query = this.entityManager
                .createQuery("SELECT d FROM DetallePedido d WHERE d.cantidad = :cantidad", DetallePedido.class);
        query.setParameter("cantidad", cantidad);
        DetallePedido detallePedido = null;
        if (!query.getResultList().isEmpty()) {
            detallePedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    }

    @Override
    public List<DetallePedido> readAll() {
        TypedQuery<DetallePedido> query = this.entityManager
                .createQuery("SELECT d FROM DetallePedido d", DetallePedido.class);
        return query.getResultList();
    }

    // ================ READ - NATIVE QUERY =================
    @Override
    public Optional<DetallePedido> readByCantidadNative(Integer cantidad) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM detalles_pedido d WHERE d.detp_cantidad = :cantidad", DetallePedido.class);
        myQuery.setParameter("cantidad", cantidad);
        DetallePedido detallePedido = null;
        if (!myQuery.getResultList().isEmpty()) {
            detallePedido = (DetallePedido) myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    }

    @Override
    public List<DetallePedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM detalles_pedido", DetallePedido.class);
        return (List<DetallePedido>) myQuery.getResultList();
    }

    // ================= READ - NAMED QUERY ================
    @Override
    public Optional<DetallePedido> readByCantidadNamed(Integer cantidad) {
        TypedQuery<DetallePedido> query = this.entityManager
                .createNamedQuery("DetallePedido.buscarPorCantidad", DetallePedido.class);
        query.setParameter("cantidad", cantidad);
        DetallePedido detallePedido = null;
        if (!query.getResultList().isEmpty()) {
            detallePedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    }

    @Override
    public Optional<DetallePedido> readByPrecioUnitarioNamed(Double precioUnitario) {
        TypedQuery<DetallePedido> query = this.entityManager
                .createNamedQuery("DetallePedido.buscarPorPrecioUnitario", DetallePedido.class);
        query.setParameter("precioUnitario", precioUnitario);
        DetallePedido detallePedido = null;
        if (!query.getResultList().isEmpty()) {
            detallePedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(detallePedido);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    @Override
    public Optional<DetallePedido> readByCantidadNamedNative(Integer cantidad) {
        TypedQuery<DetallePedido> miQuery = this.entityManager.createNamedQuery(
                "DetallePedido.buscarPorCantidadNamedNative", DetallePedido.class);
        miQuery.setParameter("cantidad", cantidad);

        DetallePedido detallePedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            detallePedido = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(detallePedido);
    }

    @Override
    public Optional<DetallePedido> readByPrecioUnitarioNamedNative(Double precioUnitario) {
        TypedQuery<DetallePedido> miQuery = this.entityManager.createNamedQuery(
                "DetallePedido.buscarPorPrecioUnitarioNamedNative", DetallePedido.class);
        miQuery.setParameter("precioUnitario", precioUnitario);

        DetallePedido detallePedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            detallePedido = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(detallePedido);
    }

    // ==================== UPDATE - JPA ====================
    @Override
    public void update(DetallePedido detallePedido) {
        this.entityManager.merge(detallePedido);
    }

    // ==================== DELETE - JPA ====================
    @Override
    public void delete(Integer id) {
        Optional<DetallePedido> detallePedido = this.read(id);
        detallePedido.ifPresent(this.entityManager::remove);
    }

}
