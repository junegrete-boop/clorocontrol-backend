package cl.duoc.mspuntos;

import cl.duoc.mspuntos.controller.PuntoController;
import cl.duoc.mspuntos.repository.PuntoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PuntoControllerTest {

    @Mock
    private PuntoRepository repo;

    @InjectMocks
    private PuntoController controller;

    @Test
    void eliminarPuntoInexistenteDevuelve404() {
        when(repo.existsById(9L)).thenReturn(false);

        assertEquals(HttpStatus.NOT_FOUND, controller.eliminar(9L).getStatusCode());
        verify(repo, never()).deleteById(9L);
    }
}