package gruupoD.smartbrush;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CepilladoServiceTest {

    @Mock
    private CepilladoRepository repository;

    @InjectMocks
    private CepilladoService service;

    @Test
    @DisplayName("Comprueba que se pueden obtener todos los cepillados")
    void listar_hayCepillados_devuelveTodos() {
        // Arrange
        Cepillado c1 = new Cepillado(LocalDateTime.now(), 120);
        Cepillado c2 = new Cepillado(LocalDateTime.now(), 90);
        Cepillado c3 = new Cepillado(LocalDateTime.now(), 100);
        when(repository.findAll()).thenReturn(List.of(c1, c2, c3));

        // Act
        List<Cepillado> resultado = service.listar();

        // Assert
        assertEquals(3, resultado.size());
        verify(repository).findAll();
    }
    
    @Test
    @DisplayName("Comprueba que si no hay cepillados se obtiene una lista vacía")
    void listar_sinCepillados_devuelveListaVacia() {
        // Arrange

        // Act
        List<Cepillado> resultado = service.listar();

        // Assert
        assertEquals(0, resultado.size());
        verify(repository).findAll();
    }
        @Test
    @DisplayName("Comprueba que se puede obtener un cepillado por id")
    void obtener_idExistente_devuelveCepillado() {
        // Arrange
        Cepillado cepillado = new Cepillado(LocalDateTime.now(), 120);
        when(repository.findById(1L)).thenReturn(Optional.of(cepillado));

        // Act
        Cepillado resultado = service.obtener(1L);

        // Assert
        assertEquals(cepillado, resultado);
        verify(repository).findById(1L);
    }

    @Test
    @DisplayName("Comprueba que no se puede obtener un cepillado si el id es null")
    void obtener_idNulo_lanzaExcepcion() {
        // Arrange
        Long id = null;

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.obtener(id));
        verify(repository, never()).findById(any());
    }

    @Test
    @DisplayName("Comprueba que no se puede obtener un cepillado que no existe")
    void obtener_idInexistente_lanzaExcepcion() {
        // Arrange
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> service.obtener(99L));
        verify(repository).findById(99L);
    }
    @Test
    @DisplayName("Comprueba que se puede crear un cepillado")
    void crear_cepilladoValido_guardaCepillado() {
        // Arrange
        Cepillado cepillado = new Cepillado(LocalDateTime.now(), 120);
        when(repository.save(cepillado)).thenReturn(cepillado);

        // Act
        Cepillado resultado = service.crear(cepillado);

        // Assert
        assertEquals(cepillado, resultado);
        assertEquals(120, resultado.getDuracion());
        verify(repository).save(cepillado);
    }

    @Test
    @DisplayName("Comprueba que no se puede crear un cepillado nulo")
    void crear_cepilladoNulo_lanzaExcepcion() {
        // Arrange
        Cepillado cepillado = null;

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.crear(cepillado));

        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Comprueba que no se puede crear un cepillado con duración 0")
    void crear_duracionCero_lanzaExcepcion() {
        // Arrange
        Cepillado cepillado = new Cepillado(LocalDateTime.now(), 0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.crear(cepillado));

        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Comprueba que si no se indica la fecha se asigna la fecha actual")
    void crear_sinFecha_asignaFechaActual() {
        // Arrange
        Cepillado cepillado = new Cepillado(null, 120);
        when(repository.save(cepillado)).thenReturn(cepillado);

        // Act
        Cepillado resultado = service.crear(cepillado);

        // Assert
        assertNotNull(resultado.getFechaHora());
        verify(repository).save(cepillado);
    }

        @Test
    @DisplayName("Comprueba que se puede actualizar un cepillado")
    void actualizar_datosValidos_actualizaCepillado() {
        // Arrange
        LocalDateTime fechaNueva = LocalDateTime.of(2026, 12, 18, 9, 0);
        Cepillado existente = new Cepillado(LocalDateTime.of(2026, 12, 1, 8, 0), 120);
        Cepillado datos = new Cepillado(fechaNueva, 200);
        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(existente)).thenReturn(existente);

        // Act
        Cepillado resultado = service.actualizar(1L, datos);

        // Assert
        assertEquals(200, resultado.getDuracion());
        assertEquals(fechaNueva, resultado.getFechaHora());
        verify(repository).findById(1L);
        verify(repository).save(existente);
    }

    @Test
    @DisplayName("Comprueba que no se puede actualizar un cepillado que no existe")
    void actualizar_idInexistente_lanzaExcepcion() {
        // Arrange
        Cepillado datos = new Cepillado(LocalDateTime.now(), 200);
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> service.actualizar(99L, datos));

        verify(repository).findById(99L);
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Comprueba que no se puede actualizar un cepillado con duración 0")
    void actualizar_duracionCero_lanzaExcepcion() {
        // Arrange
        Cepillado existente = new Cepillado(LocalDateTime.now(), 120);
        Cepillado datos = new Cepillado(LocalDateTime.now(), 0);
        when(repository.findById(1L)).thenReturn(Optional.of(existente));

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.actualizar(1L, datos));

        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Comprueba que si no se indica una fecha nueva se mantiene la anterior")
    void actualizar_sinFecha_mantieneFechaAnterior() {
        // Arrange
        LocalDateTime fechaAnterior = LocalDateTime.of(2026, 12, 1, 8, 0);
        Cepillado existente = new Cepillado(fechaAnterior, 120);
        Cepillado datos = new Cepillado(null, 150);
        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(existente)).thenReturn(existente);

        // Act
        Cepillado resultado = service.actualizar(1L, datos);

        // Assert
        assertEquals(150, resultado.getDuracion());
        assertEquals(fechaAnterior, resultado.getFechaHora());
        verify(repository).save(existente);
    }
        @Test
    @DisplayName("Comprueba que se puede eliminar un cepillado por id")
    void eliminar_idExistente_eliminaCepillado() {
        // Arrange
        Cepillado cepillado = new Cepillado(LocalDateTime.now(), 120);
        when(repository.findById(1L)).thenReturn(Optional.of(cepillado));

        // Act
        service.eliminar(1L);

        // Assert
        verify(repository).findById(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    @DisplayName("Comprueba que no se puede eliminar un cepillado si el id es null")
    void eliminar_idNulo_lanzaExcepcion() {
        // Arrange
        Long id = null;

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> service.eliminar(id));

        verify(repository, never()).deleteById(any());
    }

    @Test
    @DisplayName("Comprueba que no se puede eliminar un cepillado que no existe")
    void eliminar_idInexistente_lanzaExcepcion() {
        // Arrange
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> service.eliminar(99L));

        verify(repository).findById(99L);
        verify(repository, never()).deleteById(any());
    }

}
