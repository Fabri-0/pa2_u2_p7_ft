package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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
