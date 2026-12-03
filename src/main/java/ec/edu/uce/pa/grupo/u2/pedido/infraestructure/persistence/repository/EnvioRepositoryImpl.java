package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class EnvioRepositoryImpl implements EnvioRepository {

    @Inject
    private EntityManager entityManager;

    // ==================== CREATE - JPA ====================
    @Override
    public void create(Envio envio) {
        this.entityManager.persist(envio);
    }

    // ===================== READ - JPA =====================
    @Override
    public Optional<Envio> read(Integer id) {
        Envio envio = this.entityManager.find(Envio.class, id);
        return Optional.ofNullable(envio);
    }

    // ==================== READ - JPQL =====================
    @Override
    public Optional<Envio> readByGuideNumber(String numeroGuia) {
        TypedQuery<Envio> query = this.entityManager
                .createQuery("SELECT e FROM Envio e WHERE e.numeroGuia = :numeroGuia", Envio.class);
        query.setParameter("numeroGuia", numeroGuia);
        Envio envio = null;
        if (!query.getResultList().isEmpty()) {
            envio = query.getResultList().get(0);
        }
        return Optional.ofNullable(envio);
    }

    @Override
    public List<Envio> readAll() {
        TypedQuery<Envio> query = this.entityManager
                .createQuery("SELECT e FROM Envio e", Envio.class);
        return query.getResultList();
    }

    // ==================== UPDATE - JPA ====================
    @Override
    public void update(Envio envio) {
        this.entityManager.merge(envio);
    }

    // ==================== DELETE - JPA ====================
    @Override
    public void delete(Integer id) {
        Optional<Envio> envio = this.read(id);
        envio.ifPresent(this.entityManager::remove);
    }

}
