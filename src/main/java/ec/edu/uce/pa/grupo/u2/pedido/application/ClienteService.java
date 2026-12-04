package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Cliente;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    // ==================== CREATE - JPA ====================
    public void guardar(Cliente cliente) {
        this.clienteRepository.create(cliente);
    }

    // ===================== READ - JPA =====================
    public Optional<Cliente> buscarPorId(Integer id) {
        return this.clienteRepository.read(id);
    }

    // ==================== READ - JPQL =====================
    public Optional<Cliente> buscarPorEmail(String email) {
        return this.clienteRepository.readByEmail(email);
    }

    public List<Cliente> listarTodo() {
        return this.clienteRepository.readAll();
    }

    // ================ READ - NATIVE QUERY =================
    public Optional<Cliente> buscarPorEmailNative(String email) {
        return this.clienteRepository.readByEmailNative(email);
    }

    public List<Cliente> listarTodoNative() {
        return this.clienteRepository.readAllNative();
    }

    // ================= READ - NAMED QUERY ================
    public Optional<Cliente> buscarPorEmailNamed(String email) {
        return this.clienteRepository.readByEmailNamed(email);
    }

    public Optional<Cliente> buscarPorApellidoNamed(String apellido) {
        return this.clienteRepository.readByLastNameNamed(apellido);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    public Optional<Cliente> buscarPorEmailNamedNative(String email) {
        return this.clienteRepository.readByEmailNamedNative(email);
    }

    public Optional<Cliente> buscarPorApellidoNamedNative(String apellido) {
        return this.clienteRepository.readByLastNameNamedNative(apellido);
    }

    // ==================== READ - CRITERIA ===================
    public Optional<Cliente> buscarPorEmailCriteria(String email) {
        return this.clienteRepository.readByEmailCriteria(email);
    }

    public List<Cliente> buscarTodoCriteria(String nombre, String apellido, String email) {
        return this.clienteRepository.readAllFiltros(nombre, apellido, email);
    }

    // ==================== UPDATE - JPA ====================
    public void actualizar(Cliente cliente) {
        this.clienteRepository.update(cliente);
    }

    // ==================== DELETE - JPA ====================
    public void eliminar(Integer id) {
        this.clienteRepository.delete(id);
    }

}
