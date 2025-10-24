package com.evaluacion.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.evaluacion.Model.Servicio;
import com.evaluacion.Service.IServiciosService;

import java.util.Optional;

@Controller
@RequestMapping("/servicios")
public class serviciosController {

    @Autowired
    private IServiciosService servicioService;

    @GetMapping({"", "/"})
    public String listarServicios(Model model) {
        model.addAttribute("servicios", servicioService.listar());
        return "servicios/verservicios";
    }

    // Mostrar formulario para nuevo servicio
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("servicio", new Servicio());
        return "servicios/servicios_form";
    }

    // Guardar servicio (nuevo o editado)
    @PostMapping("/guardar")
    public String guardarServicio(@ModelAttribute Servicio servicio) {
        servicioService.guardar(servicio);
        return "redirect:/servicios"; // Redirige a /servicios → ver servicios
    }

    // Mostrar formulario para editar un servicio existente
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Servicio servicio = servicioService.buscarPorId(id).orElse(new Servicio());
        model.addAttribute("servicio", servicio);
        return "servicios/servicios_form";
    }

    // Eliminar servicio
    @GetMapping("/eliminar/{id}")
    public String eliminarServicio(@PathVariable Integer id) {
        servicioService.eliminar(id);
        return "redirect:/servicios"; // Redirige a ver servicios
    }
}

