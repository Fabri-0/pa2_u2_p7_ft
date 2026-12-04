package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Producto;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    private EntityManager entityManager;

    // ==================== CREATE - JPA ====================
    @Override
    public void create(Producto producto) {
        this.entityManager.persist(producto);
    }

    // ===================== READ - JPA =====================
    @Override
    public Optional<Producto> read(Integer id) {
        Producto producto = this.entityManager.find(Producto.class, id);
        return Optional.ofNullable(producto);
    }

    // ==================== READ - JPQL =====================
    @Override
    public Optional<Producto> readByName(String nombre) {
        TypedQuery<Producto> query = this.entityManager
                .createQuery("SELECT p FROM Producto p WHERE p.nombre = :nombre", Producto.class);
        query.setParameter("nombre", nombre);
        Producto producto = null;
        if (!query.getResultList().isEmpty()) {
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public List<Producto> readAll() {
        TypedQuery<Producto> query = this.entityManager
                .createQuery("SELECT p FROM Producto p", Producto.class);
        return query.getResultList();
    }

    // ================ READ - NATIVE QUERY =================
    @Override
    public Optional<Producto> readByNameNative(String nombre) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos p WHERE p.prod_nombre = :nombre", Producto.class);
        myQuery.setParameter("nombre", nombre);
        Producto producto = null;
        if (!myQuery.getResultList().isEmpty()) {
            producto = (Producto) myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public List<Producto> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos", Producto.class);
        return (List<Producto>) myQuery.getResultList();
    }

    // ================= READ - NAMED QUERY ================
    @Override
    public Optional<Producto> readByNameNamed(String nombre) {
        TypedQuery<Producto> query = this.entityManager
                .createNamedQuery("Producto.buscarPorNombre", Producto.class);
        query.setParameter("nombre", nombre);
        Producto producto = null;
        if (!query.getResultList().isEmpty()) {
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByStockNamed(Integer stock) {
        TypedQuery<Producto> query = this.entityManager
                .createNamedQuery("Producto.buscarPorStock", Producto.class);
        query.setParameter("stock", stock);
        Producto producto = null;
        if (!query.getResultList().isEmpty()) {
            producto = query.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    @Override
    public Optional<Producto> readByNameNamedNative(String nombre) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery(
                "Producto.buscarPorNombreNamedNative", Producto.class);
        miQuery.setParameter("nombre", nombre);

        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByStockNamedNative(Integer stock) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery(
                "Producto.buscarPorStockNamedNative", Producto.class);
        miQuery.setParameter("stock", stock);

        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(producto);
    }

    // ==================== UPDATE - JPA ====================
    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    // ==================== DELETE - JPA ====================
    @Override
    public void delete(Integer id) {
        Optional<Producto> producto = this.read(id);
        producto.ifPresent(this.entityManager::remove);
    }

}
