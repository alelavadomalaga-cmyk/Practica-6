package gruupoD.smartbrush;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cepillados")
public class CepilladoController {

    private final CepilladoService service;

    public CepilladoController(CepilladoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cepillado> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Cepillado obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cepillado crear(@RequestBody Cepillado cepillado) {
        return service.crear(cepillado);
    }

    @PutMapping("/{id}")
    public Cepillado actualizar(@PathVariable Long id, @RequestBody Cepillado cepillado) {
        return service.actualizar(id, cepillado);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    // ---- Manejo de errores ----
    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String noEncontrado(NoSuchElementException e) {
        return e.getMessage();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String datoInvalido(IllegalArgumentException e) {
        return e.getMessage();
    }
}