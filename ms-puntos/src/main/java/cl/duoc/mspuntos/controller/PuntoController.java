package cl.duoc.mspuntos.controller;

import cl.duoc.mspuntos.model.PuntoMedicion;
import cl.duoc.mspuntos.repository.PuntoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/puntos")
@CrossOrigin(origins = "*")
public class PuntoController {

    private final PuntoRepository repo;

    public PuntoController(PuntoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<PuntoMedicion> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PuntoMedicion> obtener(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PuntoMedicion> crear(@RequestBody PuntoMedicion punto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(punto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PuntoMedicion> actualizar(@PathVariable Long id, @RequestBody PuntoMedicion datos) {
        return repo.findById(id).map(p -> {
            p.setNombre(datos.getNombre());
            p.setGranja(datos.getGranja());
            p.setUbicacion(datos.getUbicacion());
            p.setActivo(datos.getActivo());
            return ResponseEntity.ok(repo.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}