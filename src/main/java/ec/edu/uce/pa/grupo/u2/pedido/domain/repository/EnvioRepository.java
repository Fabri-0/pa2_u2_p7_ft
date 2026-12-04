package ec.edu.uce.pa.grupo.u2.pedido.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedido.domain.model.Envio;

public interface EnvioRepository {

    // ==================== CREATE - JPA ====================
    public void create(Envio envio);

    // ===================== READ - JPA =====================
    public Optional<Envio> read(Integer id);

    // ===================== READ - JPQL ====================
    public Optional<Envio> readByGuideNumber(String numeroGuia);

    public List<Envio> readAll();

    // ================= READ - NATIVE QUERY ================
    public Optional<Envio> readByGuideNumberNative(String numeroGuia);

    public List<Envio> readAllNative();

    // ================= READ - NAMED QUERY ================
    public Optional<Envio> readByGuideNumberNamed(String numeroGuia);

    public Optional<Envio> readByCiudadNamed(String ciudad);

    // ================= READ - NAMED NATIVE QUERY ================
    public Optional<Envio> readByGuideNumberNamedNative(String numeroGuia);

    public Optional<Envio> readByCiudadNamedNative(String ciudad);

    // ==================== READ - CRITERIA ===================
    public Optional<Envio> readByGuideNumberCriteria(String numeroGuia);

    public List<Envio> readAllFiltros(String numeroGuia, String ciudad, String direccion);

    // ==================== UPDATE - JPA ====================
    public void update(Envio envio);

    // ==================== DELETE - JPA ====================
    public void delete(Integer id);

}
