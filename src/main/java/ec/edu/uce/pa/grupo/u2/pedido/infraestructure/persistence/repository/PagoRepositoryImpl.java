package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class PagoRepositoryImpl implements PagoRepository {

    @Inject
    private EntityManager entityManager;

    // ==================== CREATE - JPA ====================
    @Override
    public void create(Pago pago) {
        this.entityManager.persist(pago);
    }

    // ===================== READ - JPA =====================
    @Override
    public Optional<Pago> read(Integer id) {
        Pago pago = this.entityManager.find(Pago.class, id);
        return Optional.ofNullable(pago);
    }

    // ==================== READ - JPQL =====================
    @Override
    public Optional<Pago> readByEstado(String estado) {
        TypedQuery<Pago> query = this.entityManager
                .createQuery("SELECT p FROM Pago p WHERE p.estado = :estado", Pago.class);
        query.setParameter("estado", estado);
        Pago pago = null;
        if (!query.getResultList().isEmpty()) {
            pago = query.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    @Override
    public List<Pago> readAll() {
        TypedQuery<Pago> query = this.entityManager
                .createQuery("SELECT p FROM Pago p", Pago.class);
        return query.getResultList();
    }

    // ================ READ - NATIVE QUERY =================
    @Override
    public Optional<Pago> readByEstadoNative(String estado) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pagos p WHERE p.pago_estado = :estado", Pago.class);
        myQuery.setParameter("estado", estado);
        Pago pago = null;
        if (!myQuery.getResultList().isEmpty()) {
            pago = (Pago) myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    @Override
    public List<Pago> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pagos", Pago.class);
        return (List<Pago>) myQuery.getResultList();
    }

    // ================= READ - NAMED QUERY ================
    @Override
    public Optional<Pago> readByEstadoNamed(String estado) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorEstado", Pago.class);
        query.setParameter("estado", estado);
        Pago pago = null;
        if (!query.getResultList().isEmpty()) {
            pago = query.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByMetodoPagoNamed(String metodoPago) {
        TypedQuery<Pago> query = this.entityManager.createNamedQuery("Pago.buscarPorMetodoPago", Pago.class);
        query.setParameter("metodoPago", metodoPago);
        Pago pago = null;
        if (!query.getResultList().isEmpty()) {
            pago = query.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    @Override
    public Optional<Pago> readByEstadoNamedNative(String estado) {
        TypedQuery<Pago> miQuery = this.entityManager.createNamedQuery(
                "Pago.buscarPorEstadoNamedNative", Pago.class);
        miQuery.setParameter("estado", estado);

        Pago pago = null;
        if (!miQuery.getResultList().isEmpty()) {
            pago = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByMetodoPagoNamedNative(String metodoPago) {
        TypedQuery<Pago> miQuery = this.entityManager.createNamedQuery(
                "Pago.buscarPorMetodoPagoNamedNative", Pago.class);
        miQuery.setParameter("metodoPago", metodoPago);

        Pago pago = null;
        if (!miQuery.getResultList().isEmpty()) {
            pago = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pago);
    }

    // ==================== UPDATE - JPA ====================
    @Override
    public void update(Pago pago) {
        this.entityManager.merge(pago);
    }

    // ==================== DELETE - JPA ====================
    @Override
    public void delete(Integer id) {
        Optional<Pago> pago = this.read(id);
        pago.ifPresent(this.entityManager::remove);
    }

}
