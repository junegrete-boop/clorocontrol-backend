package cl.duoc.msalertas.repository;

import cl.duoc.msalertas.model.Alerta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertaRepository extends JpaRepository<Alerta, Long> {
}