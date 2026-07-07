package com.lemure17.healthflow.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lemure17.healthflow.model.Consulta;
import com.lemure17.healthflow.service.ConsultaService;
import com.lemure17.healthflow.service.MedicoService;
import com.lemure17.healthflow.service.PacienteService;

@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;
    private final PacienteService pacienteService;
    private final MedicoService medicoService;

    public ConsultaController(ConsultaService consultaService,
                               PacienteService pacienteService,
                               MedicoService medicoService) {
        this.consultaService = consultaService;
        this.pacienteService = pacienteService;
        this.medicoService = medicoService;
    }

    @GetMapping
    public String listar(Model model) {
        List<Consulta> consultas = consultaService.listarTodos();
        model.addAttribute("consultas", consultas);
        return "consulta/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("consulta", new Consulta());
        model.addAttribute("pacientes", pacienteService.listarTodos());
        model.addAttribute("medicos", medicoService.listarTodos());
        return "consulta/form";
    }

    @PostMapping
    public String salvar(Consulta consulta) {
        if (consulta.getCodigo() == null) {
            consultaService.salvar(consulta);
        } else {
            consultaService.atualizar(consulta);
        }
        return "redirect:/consultas";
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable Integer id, Model model) {
        consultaService.buscarPorId(id).ifPresent(c -> model.addAttribute("consulta", c));
        model.addAttribute("pacientes", pacienteService.listarTodos());
        model.addAttribute("medicos", medicoService.listarTodos());
        return "consulta/form";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Integer id) {
        consultaService.deletar(id);
        return "redirect:/consultas";
    }
}