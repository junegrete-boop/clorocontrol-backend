package cl.duoc.mspuntos.repository;

import cl.duoc.mspuntos.model.PuntoMedicion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PuntoRepository extends JpaRepository<PuntoMedicion, Long> {
}
