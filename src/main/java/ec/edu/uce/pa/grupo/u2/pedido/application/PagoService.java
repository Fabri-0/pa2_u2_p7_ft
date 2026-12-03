package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Pago;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PagoService {

    @Inject
    private PagoRepository pagoRepository;

    // ==================== CREATE - JPA ====================
    public void guardar(Pago pago) {
        this.pagoRepository.create(pago);
    }

    // ===================== READ - JPA =====================
    public Optional<Pago> buscarPorId(Integer id) {
        return this.pagoRepository.read(id);
    }

    // ==================== READ - JPQL =====================
    public Optional<Pago> buscarPorEstado(String estado) {
        return this.pagoRepository.readByEstado(estado);
    }

    public List<Pago> listarTodo() {
        return this.pagoRepository.readAll();
    }

    // ==================== UPDATE - JPA ====================
    public void actualizar(Pago pago) {
        this.pagoRepository.update(pago);
    }

    // ==================== DELETE - JPA ====================
    public void eliminar(Integer id) {
        this.pagoRepository.delete(id);
    }

}
