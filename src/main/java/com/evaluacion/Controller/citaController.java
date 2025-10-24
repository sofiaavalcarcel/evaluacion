package com.evaluacion.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.evaluacion.Model.Cita;
import com.evaluacion.Service.ICitasService;
import com.evaluacion.Service.IUsuarioService;

import com.evaluacion.Service.IProfesionalService;
import com.evaluacion.Service.IServiciosService;

import java.util.Optional;

@Controller
@RequestMapping("/citas")
public class citaController {

    @Autowired
    private ICitasService citaService;

    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    private IServiciosService servicioService;

    @Autowired
    private IProfesionalService profesionalService;

    // Listar todas las citas
    @GetMapping("")
    public String listar(Model model) {
        model.addAttribute("citas", citaService.listar());
        return "citas/citas";  // templates/citas/citas.html
    }

    // Formulario nueva cita
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cita", new Cita());
        model.addAttribute("usuarios", usuarioService.listar());
        model.addAttribute("servicios", servicioService.listar());
        model.addAttribute("profesionales", profesionalService.listar());
        return "citas/citas_form";
    }

    // Guardar cita (nuevo o editado)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cita cita) {
        citaService.guardar(cita);
        return "redirect:/citas";
    }

    // Editar cita existente
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Optional<Cita> citaOpt = citaService.buscarPorId(id);
        if (citaOpt.isPresent()) {
            model.addAttribute("cita", citaOpt.get());
            model.addAttribute("usuarios", usuarioService.listar());
            model.addAttribute("servicios", servicioService.listar());
            model.addAttribute("profesionales", profesionalService.listar());
            return "citas/citas_form";
        } else {
            return "redirect:/citas";
        }
    }

    // Eliminar cita
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        citaService.eliminar(id);
        return "redirect:/citas";
    }
}
