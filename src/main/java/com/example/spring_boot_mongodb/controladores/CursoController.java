package com.example.spring_boot_mongodb.controladores;

import com.example.spring_boot_mongodb.modelo.documents.Curso;
import com.example.spring_boot_mongodb.servicios.CursoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService service;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("titulo", "Listado de cursos");
        model.addAttribute("cursos", service.listar());
        return "listarView";
    }

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("titulo", "Formulario de Curso");
        return "formView";
    }

    @PostMapping("/form")
    public String guardar(@Valid Curso curso) {
        service.grabar(curso);
        return "redirect:/cursos/listar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") String id) {
        Curso curso = service.buscar(id);
        if (curso != null) {
            service.eliminar(id);
        }
        return "redirect:/cursos/listar";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") String id, Model model) {
        Curso curso = service.buscar(id);
        model.addAttribute("curso", curso);
        model.addAttribute("titulo", "Editar Curso");
        return "formView";
    }

    // Redirección raíz
    @GetMapping("/")
    public String index() {
        return "redirect:/cursos/listar";
    }
}
