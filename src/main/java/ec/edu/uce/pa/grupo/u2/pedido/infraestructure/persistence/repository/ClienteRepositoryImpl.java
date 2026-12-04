package ec.edu.uce.pa.grupo.u2.pedido.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    // ==================== CREATE - JPA ====================
    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    // ===================== READ - JPA =====================
    @Override
    public Optional<Cliente> read(Integer id) {
        Cliente cliente = this.entityManager.find(Cliente.class, id);
        return Optional.ofNullable(cliente);
    }

    // ==================== READ - JPQL =====================
    @Override
    public Optional<Cliente> readByEmail(String email) {
        TypedQuery<Cliente> query = this.entityManager
                .createQuery("SELECT c FROM Cliente c WHERE c.email = :email", Cliente.class);
        query.setParameter("email", email);
        Cliente cliente = null;
        if (!query.getResultList().isEmpty()) {
            cliente = query.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public List<Cliente> readAll() {
        TypedQuery<Cliente> query = this.entityManager
                .createQuery("SELECT c FROM Cliente c", Cliente.class);
        return query.getResultList();
    }

    // ================ READ - NATIVE QUERY =================
    @Override
    public Optional<Cliente> readByEmailNative(String email) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes c WHERE c.clie_email = :email", Cliente.class);
        myQuery.setParameter("email", email);
        Cliente cliente = null;
        if (!myQuery.getResultList().isEmpty()) {
            cliente = (Cliente) myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public List<Cliente> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes", Cliente.class);
        return (List<Cliente>) myQuery.getResultList();
    }

    // ================= READ - NAMED QUERY ================
    @Override
    public Optional<Cliente> readByEmailNamed(String email) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorEmail", Cliente.class);
        query.setParameter("email", email);
        Cliente cliente = null;
        if (!query.getResultList().isEmpty()) {
            cliente = query.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByLastNameNamed(String apellido) {
        TypedQuery<Cliente> query = this.entityManager.createNamedQuery("Cliente.buscarPorApellido", Cliente.class);
        query.setParameter("apellido", apellido);
        Cliente cliente = null;
        if (!query.getResultList().isEmpty()) {
            cliente = query.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    @Override
    public Optional<Cliente> readByEmailNamedNative(String email) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
                "Cliente.buscarPorEmailNamedNative", Cliente.class);
        miQuery.setParameter("email", email);

        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByLastNameNamedNative(String apellido) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery(
                "Cliente.buscarPorApellidoNamedNative", Cliente.class);
        miQuery.setParameter("apellido", apellido);

        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }

        return Optional.ofNullable(cliente);
    }

    // ==================== UPDATE - JPA ====================
    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    // ==================== DELETE - JPA ====================
    @Override
    public void delete(Integer id) {
        Optional<Cliente> cliente = this.read(id);
        cliente.ifPresent(this.entityManager::remove);
    }

}
