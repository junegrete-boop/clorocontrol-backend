package cl.duoc.msalertas;

import cl.duoc.msalertas.controller.AlertaController;
import cl.duoc.msalertas.model.Alerta;
import cl.duoc.msalertas.repository.AlertaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlertaControllerTest {

    @Mock
    private AlertaRepository repo;

    @InjectMocks
    private AlertaController controller;

    @Test
    void cerrarAlertaCambiaEstado() {
        Alerta a = new Alerta();
        a.setAccionCorrectiva("Ajuste de bomba");
        when(repo.findById(1L)).thenReturn(Optional.of(a));
        when(repo.save(a)).thenReturn(a);

        assertEquals("CERRADA", controller.cerrar(1L).getBody().getEstado());
    }
}
