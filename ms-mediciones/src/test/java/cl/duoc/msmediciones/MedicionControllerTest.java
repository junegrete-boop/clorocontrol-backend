package cl.duoc.msmediciones;

import cl.duoc.msmediciones.controller.MedicionController;
import cl.duoc.msmediciones.model.Medicion;
import cl.duoc.msmediciones.repository.MedicionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedicionControllerTest {

    @Mock
    private MedicionRepository repo;

    @InjectMocks
    private MedicionController controller;

    @Test
    void crearMedicionCriticaAsignaEstadoCritico() {
        Medicion entrada = new Medicion();
        entrada.setPuntoId(1L);
        entrada.setPpm(6.8);

        when(repo.save(any(Medicion.class))).thenAnswer(inv -> inv.getArgument(0));

        ResponseEntity<Medicion> respuesta = controller.crear(entrada);

        assertEquals(HttpStatus.CREATED, respuesta.getStatusCode());
        assertNotNull(respuesta.getBody());
        assertEquals("CRITICO", respuesta.getBody().getEstado());
        verify(repo, times(1)).save(any(Medicion.class));
    }

    @Test
    void listarPorPuntoRetornaHistorial() {
        Medicion m = new Medicion();
        m.setId(1L);
        m.setPuntoId(2L);
        m.setPpm(3.2);
        m.setEstado("NORMAL");

        when(repo.findByPuntoIdOrderByIdDesc(2L)).thenReturn(List.of(m));

        List<Medicion> resultado = controller.listarPorPunto(2L);

        assertEquals(1, resultado.size());
        assertEquals(3.2, resultado.get(0).getPpm());
    }
}