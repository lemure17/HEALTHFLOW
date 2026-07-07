package com.lemure17.healthflow.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lemure17.healthflow.model.Medico;
import com.lemure17.healthflow.service.MedicoService;


@Controller
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @GetMapping
    public String listar(Model model) {
        List<Medico> medicos = medicoService.listarTodos();
        model.addAttribute("medicos", medicos);
        return "medico/lista"; // procura templates/medico/lista.html
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("medico", new Medico());
        return "medico/form";
    }

    @PostMapping
    public String salvar(Medico medico) {
        medicoService.salvar(medico);
        return "redirect:/medicos";
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable Long id, Model model) {
        medicoService.buscarPorId(id).ifPresent(m -> model.addAttribute("medico", m));
        return "medico/form";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        medicoService.deletar(id);
        return "redirect:/medicos";
    }
}