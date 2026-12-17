package cl.duoc.msmediciones.controller;

import cl.duoc.msmediciones.model.Medicion;
import cl.duoc.msmediciones.repository.MedicionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mediciones")
@CrossOrigin(origins = "*")
public class MedicionController {

    private final MedicionRepository repo;

    public MedicionController(MedicionRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Medicion> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medicion> obtener(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/punto/{puntoId}")
    public List<Medicion> listarPorPunto(@PathVariable Long puntoId) {
        return repo.findByPuntoIdOrderByIdDesc(puntoId);
    }

    @PostMapping
    public ResponseEntity<Medicion> crear(@RequestBody Medicion medicion) {
        if (medicion.getEstado() == null || medicion.getEstado().isBlank()) {
            medicion.setEstado(clasificarPpm(medicion.getPpm()));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(medicion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medicion> actualizar(@PathVariable Long id, @RequestBody Medicion datos) {
        return repo.findById(id).map(m -> {
            m.setPuntoId(datos.getPuntoId());
            m.setPpm(datos.getPpm());
            m.setEstado(clasificarPpm(datos.getPpm()));
            m.setLatitud(datos.getLatitud());
            m.setLongitud(datos.getLongitud());
            m.setFechaHora(datos.getFechaHora());
            m.setUsuarioCorreo(datos.getUsuarioCorreo());
            return ResponseEntity.ok(repo.save(m));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private String clasificarPpm(Double ppm) {
        if (ppm == null || ppm < 2.0 || ppm > 6.0) return "CRITICO";
        if (ppm < 2.5 || ppm > 5.0) return "ADVERTENCIA";
        return "NORMAL";
    }
}