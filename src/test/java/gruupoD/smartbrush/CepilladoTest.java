package gruupoD.smartbrush;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CepilladoTest {

    private Cepillado cepillado;

    @BeforeEach
    void setUp() {
        cepillado = new Cepillado();
    }

    @Test
    @DisplayName("Comprueba que el constructor vacío crea un cepillado sin datos")
    void constructor_vacio_valoresPorDefecto() {
        // Arrange (se hace en setUp)

        // Act
        Long id = cepillado.getId();
        LocalDateTime fechaHora = cepillado.getFechaHora();
        int duracion = cepillado.getDuracion();

        // Assert
        assertNull(id);
        assertNull(fechaHora);
        assertEquals(0, duracion);
    }

    @Test
    @DisplayName("Comprueba que el constructor con parámetros asigna la fecha y la duración")
    void constructor_conParametros_asignaValores() {
        // Arrange
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 18, 9, 0);
        int duracion = 120;

        // Act
        Cepillado nuevo = new Cepillado(fecha, duracion);

        // Assert
        assertEquals(fecha, nuevo.getFechaHora());
        assertEquals(duracion, nuevo.getDuracion());
    }

    @Test
    @DisplayName("Comprueba que el id se obtiene correctamente")
    void id_setId_seObtieneCorrectamente() {
        // Arrange
        Long id = 1L;
        cepillado.setId(id);

        // Act
        Long idObtenido = cepillado.getId();

        // Assert
        assertEquals(id, idObtenido);
    }

    @Test
    @DisplayName("Comprueba que la fecha y hora se obtienen correctamente")
    void fechaHora_setFechaHora_seObtieneCorrectamente() {
        // Arrange
        LocalDateTime fecha = LocalDateTime.of(2026, 12, 18, 22, 30);
        cepillado.setFechaHora(fecha);

        // Act
        LocalDateTime fechaObtenida = cepillado.getFechaHora();

        // Assert
        assertEquals(fecha, fechaObtenida);
    }

    @Test
    @DisplayName("Comprueba que la duración se obtiene correctamente")
    void duracion_setDuracion_seObtieneCorrectamente() {
        // Arrange
        int duracion = 150;
        cepillado.setDuracion(duracion);

        // Act
        int duracionObtenida = cepillado.getDuracion();

        // Assert
        assertEquals(duracion, duracionObtenida);
    }
}