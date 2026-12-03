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

    // ==================== UPDATE - JPA ====================
    public void update(Envio envio);

    // ==================== DELETE - JPA ====================
    public void delete(Integer id);

}
