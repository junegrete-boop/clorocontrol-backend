package cl.duoc.msmediciones.repository;

import cl.duoc.msmediciones.model.Medicion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicionRepository extends JpaRepository<Medicion, Long> {
    List<Medicion> findByPuntoIdOrderByIdDesc(Long puntoId);
}