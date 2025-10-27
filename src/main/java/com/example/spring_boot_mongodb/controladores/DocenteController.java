package com.example.spring_boot_mongodb.controladores;

import com.example.spring_boot_mongodb.modelo.documents.Docente;
import com.example.spring_boot_mongodb.servicios.DocenteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/docentes")
public class DocenteController {

    @Autowired
    private DocenteService service;

    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("titulo", "Listado de docentes");
        model.addAttribute("docentes", service.listar());
        return "listarDocente";
    }

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("docente", new Docente());
        model.addAttribute("titulo", "Formulario de Docente");
        return "formDocente";
    }

    @PostMapping("/form")
    public String guardar(@Valid Docente docente) {
        service.grabar(docente);
        return "redirect:/docentes/listar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable("id") String id) {
        Docente docente = service.buscar(id);
        if (docente != null) {
            service.eliminar(id);
        }
        return "redirect:/docentes/listar";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") String id, Model model) {
        Docente docente = service.buscar(id);
        model.addAttribute("docente", docente);
        model.addAttribute("titulo", "Editar Docente");
        return "formDocente";
    }
}
