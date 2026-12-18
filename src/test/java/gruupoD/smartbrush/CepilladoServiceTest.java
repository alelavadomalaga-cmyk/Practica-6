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

}
