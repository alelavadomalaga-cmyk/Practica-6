package gruupoD.smartbrush;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;

class CepilladoServiceTest {

    private final CepilladoRepository repository = mock(CepilladoRepository.class);
    private final CepilladoService service = new CepilladoService(repository);

    @Test
    void crearRechazaCepilladoNulo() {
        assertThrows(IllegalArgumentException.class, () -> service.crear(null));
    }

    @Test
    void actualizarRechazaDatosNulos() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(new Cepillado(LocalDateTime.now(), 120)));

        assertThrows(IllegalArgumentException.class, () -> service.actualizar(1L, null));
    }

    @Test
    void obtenerRechazaIdNulo() {
        assertThrows(IllegalArgumentException.class, () -> service.obtener(null));
    }

    @Test
    void eliminarRechazaIdNulo() {
        assertThrows(IllegalArgumentException.class, () -> service.eliminar(null));
    }
}
