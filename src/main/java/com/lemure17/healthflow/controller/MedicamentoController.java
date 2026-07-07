package com.lemure17.healthflow.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lemure17.healthflow.model.Medicamento;
import com.lemure17.healthflow.service.MedicamentoService;

@Controller
@RequestMapping("/medicamentos")
public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    public MedicamentoController(MedicamentoService medicamentoService) {
        this.medicamentoService = medicamentoService;
    }

    @GetMapping
    public String listar(Model model) {
        List<Medicamento> medicamentos = medicamentoService.listarTodos();
        model.addAttribute("medicamentos", medicamentos);
        return "medicamento/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("medicamento", new Medicamento());
        return "medicamento/form";
    }

    @PostMapping
    public String salvar(Medicamento medicamento) {
        if (medicamento.getCodigo() == null) {
            medicamentoService.salvar(medicamento);
        } else {
            medicamentoService.atualizar(medicamento);
        }
        return "redirect:/medicamentos";
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable Integer id, Model model) {
        medicamentoService.buscarPorId(id).ifPresent(m -> model.addAttribute("medicamento", m));
        return "medicamento/form";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Integer id) {
        medicamentoService.deletar(id);
        return "redirect:/medicamentos";
    }
}