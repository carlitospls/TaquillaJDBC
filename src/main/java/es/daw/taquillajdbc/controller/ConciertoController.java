package es.daw.taquillajdbc.controller;

import es.daw.taquillajdbc.dto.SalaDto;
import es.daw.taquillajdbc.dto.FiltroConciertosDto;
import es.daw.taquillajdbc.dto.ConciertoDto;
import es.daw.taquillajdbc.exception.CodigoDuplicadoException;
import es.daw.taquillajdbc.exception.ConciertoCelebradoException;
import es.daw.taquillajdbc.exception.EntradasAgotadasException;
import es.daw.taquillajdbc.mapper.SalaMapper;
import es.daw.taquillajdbc.mapper.ConciertoMapper;
import es.daw.taquillajdbc.model.Concierto;
import es.daw.taquillajdbc.service.SalaService;
import es.daw.taquillajdbc.service.ConciertoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/conciertos")
@RequiredArgsConstructor
public class ConciertoController {

    private final ConciertoService conciertoService;
    private final SalaService salaService;
    private final ConciertoMapper conciertoMapper;
    private final SalaMapper salaMapper;

    /** Disponible en todas las vistas de este controlador, también al volver con errores. */
    @ModelAttribute("salas")
    public List<SalaDto> salas() {
        return salaService.listar().stream()
                .map(salaMapper::toDto)
                .toList();
    }

    // READ: listado con filtros opcionales
    @GetMapping
    public String listar(@Valid @ModelAttribute("filtro") FiltroConciertosDto filtro,
                         BindingResult result,
                         Model model) {

        Integer desde = filtro.getAnioDesde();
        Integer hasta = filtro.getAnioHasta();
        if (desde != null && hasta != null && hasta < desde) {
            result.rejectValue("anioHasta", "filtro.rango.invalido");
        }

        // Con errores no se añade "conciertos": la vista no muestra la tabla
        if (!result.hasErrors()) {
            List<ConciertoDto> conciertos = conciertoService.buscar(filtro.getSalaId(), desde, hasta, filtro.getArtista(), filtro.isSoloProximos(),filtro.getMostrar(), filtro.getOrden() ).stream()
                    .map(conciertoMapper::toDto)
                    .toList();
            model.addAttribute("conciertos", conciertos);
        }

        return "conciertos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("conciertoDto", new ConciertoDto());
        return "conciertos/formulario";
    }

    @GetMapping("/editar/{codigo}")
    public String editar(@PathVariable String codigo, Model model) {
        Concierto concierto = conciertoService.buscarPorCodigo(codigo);   // 404 si no existe
        model.addAttribute("conciertoDto", conciertoMapper.toDto(concierto));
        return "conciertos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute ConciertoDto conciertoDto,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "conciertos/formulario";
        }

        Concierto concierto = conciertoMapper.toModelEntity(conciertoDto);

        if (conciertoDto.isEdicion()) {
            Concierto actualizado = conciertoService.actualizar(concierto);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Concierto de " + actualizado.getArtista() + " actualizado");
        } else {
            try {
                Concierto creado = conciertoService.crear(concierto);
                redirectAttributes.addFlashAttribute("mensaje",
                        "Concierto de " + creado.getArtista() + " creado");
            } catch (CodigoDuplicadoException e) {
                // Regla de negocio: se muestra junto al campo, sin perder los datos
                result.rejectValue("codigo", "concierto.codigo.duplicado");
                return "conciertos/formulario";
            }
        }

        return "redirect:/conciertos";
    }

    @PostMapping("/borrar/{codigo}")
    public String borrar(@PathVariable String codigo,
                         RedirectAttributes redirectAttributes) {
        conciertoService.borrar(codigo);
        redirectAttributes.addFlashAttribute("mensaje", "Concierto con código " + codigo + " borrado");
        return "redirect:/conciertos";
    }
    @PostMapping("/vender/{codigo}")
    public String vender(@PathVariable String codigo,
                         RedirectAttributes redirectAttributes) {
        try {
            conciertoService.vender(codigo);
            redirectAttributes.addFlashAttribute("mensaje", "Concierto con código " + codigo + " vendido. Quedan " + conciertoService.buscarPorCodigo(codigo).getEntradas() + " entradas" );
        } catch (EntradasAgotadasException | ConciertoCelebradoException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());

        }

        return "redirect:/conciertos";
    }

}