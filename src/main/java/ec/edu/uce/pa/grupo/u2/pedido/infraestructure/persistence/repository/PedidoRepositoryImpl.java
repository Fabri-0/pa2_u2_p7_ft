package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.PedidoRepository;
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
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    // ==================== CREATE - JPA ====================
    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido);
    }

    // ===================== READ - JPA =====================
    @Override
    public Optional<Pedido> read(Integer id) {
        Pedido pedido = this.entityManager.find(Pedido.class, id);
        return Optional.ofNullable(pedido);
    }

    // ==================== READ - JPQL =====================
    @Override
    public Optional<Pedido> readByNumber(String numero) {
        TypedQuery<Pedido> query = this.entityManager
                .createQuery("SELECT p FROM Pedido p WHERE p.numero = :numeroVariable", Pedido.class);
        query.setParameter("numeroVariable", numero);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAll() {
        TypedQuery<Pedido> query = this.entityManager.createQuery("SELECT p FROM Pedido p", Pedido.class);

        return query.getResultList();
    }

    // ================ READ - NATIVE QUERY =================
    @Override
    public Optional<Pedido> readByNumberNative(String numero) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero", Pedido.class);

        myQuery.setParameter("numero", numero);
        Pedido pedido = (Pedido) myQuery.getSingleResultOrNull();
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos", Pedido.class);

        return (List<Pedido>) myQuery.getResultList();
    }

    // ================= READ - NAMED QUERY ================
    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        query.setParameter("numero", numero);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductNamed(String producto) {
        TypedQuery<Pedido> query = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        query.setParameter("producto", producto);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery(
                "Pedido.buscarPorNumeroNamedNative", Pedido.class);
        miQuery.setParameter("numero", numero);

        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pedido);
    }

    @Override
    public Optional<Pedido> readByProductNamedNative(String producto) {
        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery(
                "Pedido.buscarPorProductoNamedNative", Pedido.class);
        miQuery.setParameter("producto", producto);

        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {
            pedido = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(pedido);
    }

    // ==================== READ - CRITERIA ===================
    @Override
    public Optional<Pedido> readByNumberCriteria(String numero) {
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);
        Root<Pedido> entidad = myQuery.from(Pedido.class);

        Predicate condicion = myBuilder.equal(entidad.get("numero"), numero);
        myQuery.select(entidad).where(condicion);

        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
        Pedido pedido = null;
        if (!query.getResultList().isEmpty()) {
            pedido = query.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);
    }

    @Override
    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo) {
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Pedido> myQuery = myBuilder.createQuery(Pedido.class);
        Root<Pedido> entidad = myQuery.from(Pedido.class);

        List<Predicate> condiciones = new ArrayList<>();

        if (numero != null) {
            Predicate condicionNumero = myBuilder.equal(entidad.get("numero"), numero);
            condiciones.add(condicionNumero);
        }

        if (producto != null) {
            Predicate condicionProducto = myBuilder.like(entidad.get("producto"), "%" + producto + "%");
            condiciones.add(condicionProducto);
        }

        if (precioMinimo != null) {
            Predicate condicionPrecio = myBuilder.greaterThanOrEqualTo(entidad.get("precio"), precioMinimo);
            condiciones.add(condicionPrecio);
        }

        myQuery.select(entidad).where(condiciones.toArray(new Predicate[0]));

        TypedQuery<Pedido> query = this.entityManager.createQuery(myQuery);
        return query.getResultList();
    }

    // ==================== UPDATE - JPA ====================
    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    // ==================== DELETE - JPA ====================
    @Override
    public void delete(Integer id) {
        Optional<Pedido> pedido = this.read(id);
        pedido.ifPresent(this.entityManager::remove);
    }

}
