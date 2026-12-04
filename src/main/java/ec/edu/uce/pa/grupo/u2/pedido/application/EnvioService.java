package ec.edu.uce.pa.grupo.u2.pedido.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;
import ec.edu.uce.pa.grupo.u2.pedido.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EnvioService {

    @Inject
    private EnvioRepository envioRepository;

    // ==================== CREATE - JPA ====================
    public void guardar(Envio envio) {
        this.envioRepository.create(envio);
    }

    // ===================== READ - JPA =====================
    public Optional<Envio> buscarPorId(Integer id) {
        return this.envioRepository.read(id);
    }

    // ==================== READ - JPQL =====================
    public Optional<Envio> buscarPorNumeroGuia(String numeroGuia) {
        return this.envioRepository.readByGuideNumber(numeroGuia);
    }

    public List<Envio> listarTodo() {
        return this.envioRepository.readAll();
    }

    // ================ READ - NATIVE QUERY =================
    public Optional<Envio> buscarPorNumeroGuiaNative(String numeroGuia) {
        return this.envioRepository.readByGuideNumberNative(numeroGuia);
    }

    public List<Envio> listarTodoNative() {
        return this.envioRepository.readAllNative();
    }

    // ================= READ - NAMED QUERY ================
    public Optional<Envio> buscarPorNumeroGuiaNamed(String numeroGuia) {
        return this.envioRepository.readByGuideNumberNamed(numeroGuia);
    }

    public Optional<Envio> buscarPorCiudadNamed(String ciudad) {
        return this.envioRepository.readByCiudadNamed(ciudad);
    }

    // ================= READ - NAMED NATIVE QUERY ================
    public Optional<Envio> buscarPorNumeroGuiaNamedNative(String numeroGuia) {
        return this.envioRepository.readByGuideNumberNamedNative(numeroGuia);
    }

    public Optional<Envio> buscarPorCiudadNamedNative(String ciudad) {
        return this.envioRepository.readByCiudadNamedNative(ciudad);
    }

    // ==================== READ - CRITERIA ===================
    public Optional<Envio> buscarPorNumeroGuiaCriteria(String numeroGuia) {
        return this.envioRepository.readByGuideNumberCriteria(numeroGuia);
    }

    public List<Envio> buscarTodoCriteria(String numeroGuia, String ciudad, String direccion) {
        return this.envioRepository.readAllFiltros(numeroGuia, ciudad, direccion);
    }

    // ==================== UPDATE - JPA ====================
    public void actualizar(Envio envio) {
        this.envioRepository.update(envio);
    }

    // ==================== DELETE - JPA ====================
    public void eliminar(Integer id) {
        this.envioRepository.delete(id);
    }

}
