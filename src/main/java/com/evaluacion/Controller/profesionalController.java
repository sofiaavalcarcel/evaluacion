package com.evaluacion.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.evaluacion.Model.Profesional;
import com.evaluacion.Model.Usuario;
import com.evaluacion.Service.IProfesionalService;
import com.evaluacion.Service.IUsuarioService;

@Controller
@RequestMapping("/profesionales")
public class profesionalController {

    @Autowired
    private IProfesionalService profesionalService;

    @Autowired
    private IUsuarioService usuarioService;

    // Listado de profesionales
    @GetMapping
    public String listarProfesionales(Model model) {
        List<Profesional> profesionales = profesionalService.listar();
        model.addAttribute("profesionales", profesionales);
        return "profesionales/profesional";
    }

    // Mostrar formulario para crear nuevo profesional
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("profesional", new Profesional());
        model.addAttribute("usuarios", usuarioService.listar()); // lista de usuarios para el select
        return "profesionales/profesional_form";
    }

    // Guardar profesional
    @PostMapping("/guardar")
    public String guardarProfesional(@ModelAttribute Profesional profesional) {
        Usuario usuario = profesional.getUsuario();
        if (usuario != null) {
            if (usuario.getId() != null) {
                // Usuario existente
                Usuario usuarioExistente = usuarioService.buscarPorId(usuario.getId())
                        .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
                profesional.setUsuario(usuarioExistente);
            } else if (usuario.getNombre() != null && !usuario.getNombre().isEmpty()) {
                // Usuario nuevo
                usuarioService.guardar(usuario);
                profesional.setUsuario(usuario);
            }
        }

        profesionalService.guardar(profesional);
        return "redirect:/profesionales";
    }

    // Mostrar formulario de edición
    @GetMapping("/editar/{id}")
    public String editarProfesional(@PathVariable("id") Integer id, Model model) {
        Profesional profesional = profesionalService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Profesional no encontrado"));
        model.addAttribute("profesional", profesional);
        model.addAttribute("usuarios", usuarioService.listar()); // lista de usuarios para el select
        return "profesionales/editarProfesional";
    }

    // Actualizar profesional
    @PostMapping("/actualizar")
    public String actualizarProfesional(@ModelAttribute Profesional profesional) {
        Usuario usuario = profesional.getUsuario();
        if (usuario != null) {
            if (usuario.getId() != null) {
                Usuario usuarioExistente = usuarioService.buscarPorId(usuario.getId())
                        .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
                profesional.setUsuario(usuarioExistente);
            } else if (usuario.getNombre() != null && !usuario.getNombre().isEmpty()) {
                usuarioService.guardar(usuario);
                profesional.setUsuario(usuario);
            }
        }

        profesionalService.guardar(profesional);
        return "redirect:/profesionales";
    }

    // Eliminar profesional
    @GetMapping("/eliminar/{id}")
    public String eliminarProfesional(@PathVariable("id") Integer id) {
        profesionalService.eliminar(id);
        return "redirect:/profesionales";
    }
}
