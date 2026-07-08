package com.lemure17.healthflow.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.WebRequest;

import com.lemure17.healthflow.model.Receituario;
import com.lemure17.healthflow.service.ReceituarioService;

@Controller
@RequestMapping("/receituarios")
public class ReceituarioController {

    private final ReceituarioService receituarioService;

    public ReceituarioController(ReceituarioService receituarioService) {
        this.receituarioService = receituarioService;
    }

    @GetMapping
    public String listar(Model model) {
        List<Receituario> receituarios = receituarioService.listarTodos();
        model.addAttribute("receituarios", receituarios);
        return "receituario/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model model, WebRequest request) {
        if (request.getAttribute("medicoLogado", WebRequest.SCOPE_SESSION) == null) {
            return "redirect:/login-medico";
        }
        model.addAttribute("receituario", new Receituario());
        return "receituario/form";
    }

    @PostMapping
    public String salvar(Receituario receituario, WebRequest request) {
        if (request.getAttribute("medicoLogado", WebRequest.SCOPE_SESSION) == null) {
            return "redirect:/login-medico";
        }
        if (receituario.getCodigo() == null) {
            receituarioService.salvar(receituario);
        } else {
            receituarioService.atualizar(receituario);
        }
        return "redirect:/receituarios";
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable Integer id, Model model, WebRequest request) {
        if (request.getAttribute("medicoLogado", WebRequest.SCOPE_SESSION) == null) {
            return "redirect:/login-medico";
        }
        receituarioService.buscarPorId(id).ifPresent(r -> model.addAttribute("receituario", r));
        return "receituario/form";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Integer id) {
        receituarioService.deletar(id);
        return "redirect:/receituarios";
    }
}