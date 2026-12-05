package es.daw.taquillajdbc.controller;

import es.daw.taquillajdbc.dto.SalaDto;
import es.daw.taquillajdbc.mapper.SalaMapper;
import es.daw.taquillajdbc.model.Sala;
import es.daw.taquillajdbc.service.SalaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/salas")
@RequiredArgsConstructor
public class SalaController {

    private final SalaService salaService;
    private final SalaMapper salaMapper;

    @GetMapping
    public String listar(Model model) {
        List<SalaDto> salas = salaService.listar().stream()
                .map(salaMapper::toDto)
                .toList();
        model.addAttribute("salas", salas);
        return "salas/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("salaDto", new SalaDto());
        return "salas/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Sala sala = salaService.buscarPorId(id);   // 404 si no existe
        model.addAttribute("salaDto", salaMapper.toDto(sala));
        return "salas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute SalaDto salaDto,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "salas/formulario";
        }

        Sala sala = salaMapper.toModelEntity(salaDto);

        if (salaDto.getId() == null) {
            Sala creada = salaService.crear(sala);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Sala " + creada.getNombre() + " creada");
        } else {
            Sala actualizada = salaService.actualizar(sala);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Sala " + actualizada.getNombre() + " actualizada");
        }

        return "redirect:/salas";
    }

    @PostMapping("/borrar/{id}")
    public String borrar(@PathVariable Integer id,
                         RedirectAttributes redirectAttributes) {
        String nombre = salaService.buscarPorId(id).getNombre();
        int numConciertos = salaService.borrar(id);

        String conciertos = numConciertos == 1 ? "1 concierto" : numConciertos + " conciertos";
        redirectAttributes.addFlashAttribute("mensaje",
                "Sala " + nombre + " borrada junto con " + conciertos);

        return "redirect:/salas";
    }
}