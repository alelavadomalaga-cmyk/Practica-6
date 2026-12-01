package gruupoD.smartbrush;

import java.util.NoSuchElementException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cepillados")
public class CepilladoWebController {

    private final CepilladoService service;

    public CepilladoWebController(CepilladoService service) {
        this.service = service;
    }

    // Muestra la tabla y el formulario de creación
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cepillados", service.listar());
        model.addAttribute("nuevo", new Cepillado());
        return "cepillados"; // templates/cepillados.html
    }

    // Recibe el formulario de creación
    @PostMapping
    public String crear(@ModelAttribute("nuevo") Cepillado cepillado, RedirectAttributes ra) {
        try {
            service.crear(cepillado);
            ra.addFlashAttribute("mensaje", "Cepillado registrado correctamente");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cepillados";
    }

    // Muestra el formulario de edición
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes ra) {
        try {
            model.addAttribute("cepillado", service.obtener(id));
            return "cepillado-editar"; // templates/cepillado-editar.html
        } catch (NoSuchElementException e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/cepillados";
        }
    }

    // Recibe el formulario de edición
    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id,
                             @ModelAttribute Cepillado cepillado,
                             RedirectAttributes ra) {
        try {
            service.actualizar(id, cepillado);
            ra.addFlashAttribute("mensaje", "Cepillado actualizado correctamente");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/cepillados/" + id + "/editar";
        } catch (NoSuchElementException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cepillados";
    }

    // Borra un cepillado
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        try {
            service.eliminar(id);
            ra.addFlashAttribute("mensaje", "Cepillado eliminado");
        } catch (NoSuchElementException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cepillados";
    }
}