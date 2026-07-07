package com.lemure17.healthflow.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.lemure17.healthflow.model.Prontuario;
import com.lemure17.healthflow.service.ProntuarioService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/prontuarios")
public class ProntuarioController {

    private final ProntuarioService prontuarioService;

    public ProntuarioController(ProntuarioService prontuarioService) {
        this.prontuarioService = prontuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        List<Prontuario> prontuarios = prontuarioService.listarTodos();
        model.addAttribute("prontuarios", prontuarios);
        return "prontuario/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model model, HttpSession session, @RequestParam(required = false) Long consultaId) {
        if (session.getAttribute("medicoLogado") == null) {
            return "redirect:/login-medico";
        }
        Prontuario prontuario = new Prontuario();
        prontuario.setConsultaId(consultaId);
        model.addAttribute("prontuario", prontuario);
        return "prontuario/form";
    }

    @PostMapping
    public String salvar(Prontuario prontuario, HttpSession session) {
        if (session.getAttribute("medicoLogado") == null) {
            return "redirect:/login-medico";
        }
        if (prontuario.getCodigo() == null) {
            prontuarioService.salvar(prontuario);
        } else {
            prontuarioService.atualizar(prontuario);
        }
        return "redirect:/prontuarios";
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable Integer id, Model model, HttpSession session) {
        if (session.getAttribute("medicoLogado") == null) {
            return "redirect:/login-medico";
        }
        prontuarioService.buscarPorId(id).ifPresent(p -> model.addAttribute("prontuario", p));
        return "prontuario/form";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Integer id) {
        prontuarioService.deletar(id);
        return "redirect:/prontuarios";
    }
}