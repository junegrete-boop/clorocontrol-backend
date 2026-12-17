package cl.duoc.msusuarios.controller;

import cl.duoc.msusuarios.model.Usuario;
import cl.duoc.msusuarios.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioRepository repo;

    public UsuarioController(UsuarioRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Usuario> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtener(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Usuario> crear(@RequestBody Usuario usuario) {
        if (usuario.getCorreo() == null || repo.existsByCorreo(usuario.getCorreo().trim())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        if (usuario.getRol() == null || usuario.getRol().isBlank()) {
            usuario.setRol("OPERARIO");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(usuario));
    }

    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody Map<String, String> credenciales) {
        String correo = credenciales.get("correo");
        String password = credenciales.get("password");
        return repo.findByCorreoAndPassword(correo, password)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
    }

    @PutMapping("/recuperar-password")
    public ResponseEntity<Usuario> recuperarPassword(@RequestBody Map<String, String> body) {
        String correo = body.get("correo");
        String nuevaPassword = body.get("nuevaPassword");
        if (correo == null || nuevaPassword == null || nuevaPassword.length() < 6) {
            return ResponseEntity.badRequest().build();
        }
        return repo.findByCorreo(correo.trim())
                .map(u -> {
                    u.setPassword(nuevaPassword);
                    return ResponseEntity.ok(repo.save(u));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @RequestBody Usuario datos) {
        return repo.findById(id).map(u -> {
            u.setNombre(datos.getNombre());
            u.setCorreo(datos.getCorreo());
            if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
                u.setPassword(datos.getPassword());
            }
            if (datos.getRol() != null && !datos.getRol().isBlank()) {
                u.setRol(datos.getRol());
            }
            return ResponseEntity.ok(repo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}