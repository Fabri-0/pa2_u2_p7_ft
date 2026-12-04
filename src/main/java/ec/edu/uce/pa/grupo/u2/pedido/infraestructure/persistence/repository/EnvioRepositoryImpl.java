package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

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

    // ================ READ - NATIVE QUERY =================
    @Override
    public Optional<Envio> readByGuideNumberNative(String numeroGuia) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM envios e WHERE e.env_numero_guia = :numeroGuia", Envio.class);
        myQuery.setParameter("numeroGuia", numeroGuia);
        Envio envio = null;
        if (!myQuery.getResultList().isEmpty()) {
            envio = (Envio) myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(envio);
    }

    @Override
    public List<Envio> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM envios", Envio.class);
        return (List<Envio>) myQuery.getResultList();
    }

    // ================= READ - NAMED QUERY ================
    @Override
    public Optional<Envio> readByGuideNumberNamed(String numeroGuia) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery("Envio.buscarPorNumeroGuia", Envio.class);
        query.setParameter("numeroGuia", numeroGuia);
        Envio envio = null;
        if (!query.getResultList().isEmpty()) {
            envio = query.getResultList().get(0);
        }
        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByCiudadNamed(String ciudad) {
        TypedQuery<Envio> query = this.entityManager.createNamedQuery("Envio.buscarPorCiudad", Envio.class);
        query.setParameter("ciudad", ciudad);
        Envio envio = null;
        if (!query.getResultList().isEmpty()) {
            envio = query.getResultList().get(0);
        }
        return Optional.ofNullable(envio);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    @Override
    public Optional<Envio> readByGuideNumberNamedNative(String numeroGuia) {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery(
                "Envio.buscarPorNumeroGuiaNamedNative", Envio.class);
        miQuery.setParameter("numeroGuia", numeroGuia);

        Envio envio = null;
        if (!miQuery.getResultList().isEmpty()) {
            envio = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByCiudadNamedNative(String ciudad) {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery(
                "Envio.buscarPorCiudadNamedNative", Envio.class);
        miQuery.setParameter("ciudad", ciudad);

        Envio envio = null;
        if (!miQuery.getResultList().isEmpty()) {
            envio = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(envio);
    }

    // ==================== READ - CRITERIA ===================
    @Override
    public Optional<Envio> readByGuideNumberCriteria(String numeroGuia) {
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Envio> myQuery = myBuilder.createQuery(Envio.class);
        Root<Envio> entidad = myQuery.from(Envio.class);

        Predicate condicion = myBuilder.equal(entidad.get("numeroGuia"), numeroGuia);
        myQuery.select(entidad).where(condicion);

        TypedQuery<Envio> query = this.entityManager.createQuery(myQuery);
        Envio envio = null;
        if (!query.getResultList().isEmpty()) {
            envio = query.getResultList().get(0);
        }
        return Optional.ofNullable(envio);
    }

    @Override
    public List<Envio> readAllFiltros(String numeroGuia, String ciudad, String direccion) {
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Envio> myQuery = myBuilder.createQuery(Envio.class);
        Root<Envio> entidad = myQuery.from(Envio.class);

        List<Predicate> condiciones = new ArrayList<>();

        if (numeroGuia != null) {
            Predicate condicionGuia = myBuilder.equal(entidad.get("numeroGuia"), numeroGuia);
            condiciones.add(condicionGuia);
        }

        if (ciudad != null) {
            Predicate condicionCiudad = myBuilder.equal(entidad.get("ciudad"), ciudad);
            condiciones.add(condicionCiudad);
        }

        if (direccion != null) {
            Predicate condicionDireccion = myBuilder.like(entidad.get("direccion"), "%" + direccion + "%");
            condiciones.add(condicionDireccion);
        }

        myQuery.select(entidad).where(condiciones.toArray(new Predicate[0]));

        TypedQuery<Envio> query = this.entityManager.createQuery(myQuery);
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
