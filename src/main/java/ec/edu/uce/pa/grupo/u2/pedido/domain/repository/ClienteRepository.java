package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Cliente;

public interface ClienteRepository {

    // ==================== CREATE - JPA ====================
    public void create(Cliente cliente);

    // ===================== READ - JPA =====================
    public Optional<Cliente> read(Integer id);

    // ===================== READ - JPQL ====================
    public Optional<Cliente> readByEmail(String email);

    public List<Cliente> readAll();

    // ================= READ - NATIVE QUERY ================
    public Optional<Cliente> readByEmailNative(String email);

    public List<Cliente> readAllNative();

    // ==================== UPDATE - JPA ====================
    public void update(Cliente cliente);

    // ==================== DELETE - JPA ====================
    public void delete(Integer id);

}
