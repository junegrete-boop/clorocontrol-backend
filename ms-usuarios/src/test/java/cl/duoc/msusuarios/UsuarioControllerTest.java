package cl.duoc.msusuarios;

import cl.duoc.msusuarios.controller.UsuarioController;
import cl.duoc.msusuarios.model.Usuario;
import cl.duoc.msusuarios.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioControllerTest {

    @Mock
    private UsuarioRepository repo;

    @InjectMocks
    private UsuarioController controller;

    @Test
    void correoRepetidoDevuelveConflicto() {
        Usuario u = new Usuario();
        u.setCorreo("admin@demo.cl");
        when(repo.existsByCorreo("admin@demo.cl")).thenReturn(true);

        assertEquals(HttpStatus.CONFLICT, controller.crear(u).getStatusCode());
        verify(repo, never()).save(any());
    }
}
