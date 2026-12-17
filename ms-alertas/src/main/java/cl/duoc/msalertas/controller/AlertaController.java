package cl.duoc.msalertas.controller;

import cl.duoc.msalertas.model.Alerta;
import cl.duoc.msalertas.repository.AlertaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/alertas")
@CrossOrigin(origins = "*")
public class AlertaController {

    private final AlertaRepository repo;

    public AlertaController(AlertaRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Alerta> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alerta> obtener(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Alerta> crear(@RequestBody Alerta alerta) {
        if (alerta.getEstado() == null) alerta.setEstado("ABIERTA");
        if (alerta.getFechaCreacion() == null) alerta.setFechaCreacion(LocalDateTime.now().toString());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(alerta));
    }

    @PutMapping("/{id}/accion")
    public ResponseEntity<Alerta> registrarAccion(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return repo.findById(id).map(a -> {
            a.setAccionCorrectiva(body.get("accionCorrectiva"));
            a.setResponsableAccion(body.get("responsableAccion"));
            return ResponseEntity.ok(repo.save(a));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/cerrar")
    public ResponseEntity<Alerta> cerrar(@PathVariable Long id) {
        return repo.findById(id).map(a -> {
            a.setEstado("CERRADA");
            a.setFechaCierre(LocalDateTime.now().toString());
            return ResponseEntity.ok(repo.save(a));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}