package gruupoD.smartbrush;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

@Service
public class CepilladoService {

    private final CepilladoRepository repository;

    public CepilladoService(CepilladoRepository repository) {
        this.repository = repository;
    }

    public List<Cepillado> listar() {
        return repository.findAll();
    }

    public Cepillado obtener(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id es obligatorio");
        }
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("No existe el cepillado " + id));
    }

    public Cepillado crear(Cepillado cepillado) {
        validar(cepillado);
        if (cepillado.getFechaHora() == null) {
            cepillado.setFechaHora(LocalDateTime.now()); // RF9: se registra fecha y hora
        }
        cepillado.setId(null); // evita que se "edite" uno existente por error
        return repository.save(cepillado);
    }

    public Cepillado actualizar(Long id, Cepillado datos) {
        Cepillado existente = obtener(id);
        validar(datos);
        existente.setDuracion(datos.getDuracion());
        if (datos.getFechaHora() != null) {
            existente.setFechaHora(datos.getFechaHora());
        }
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id es obligatorio");
        }
        obtener(id); // lanza error si no existe
        repository.deleteById(id);
    }

    private void validar(Cepillado c) {
        if (c == null) {
            throw new IllegalArgumentException("El cepillado es obligatorio");
        }
        if (c.getDuracion() <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que 0 segundos");
        }
    }
}