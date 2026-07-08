package com.lemure17.healthflow.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.WebRequest;

import com.lemure17.healthflow.model.Medico;
import com.lemure17.healthflow.service.ConsultaService;
import com.lemure17.healthflow.service.MedicoService;

@Controller
@RequestMapping
public class MedicoLoginController {

    private final MedicoService medicoService;
    private final ConsultaService consultaService;

    public MedicoLoginController(MedicoService medicoService, ConsultaService consultaService) {
        this.medicoService = medicoService;
        this.consultaService = consultaService;
    }

    @GetMapping("/login-medico")
    public String loginForm(Model model) {
        model.addAttribute("erro", null);
        return "login-medico";
    }

    @PostMapping("/login-medico")
    public String login(String crm, Model model, WebRequest request) {
        Optional<Medico> medico = medicoService.buscarPorCrm(crm);
        if (medico.isPresent()) {
            request.setAttribute("medicoLogado", medico.get(), WebRequest.SCOPE_SESSION);
            return "redirect:/consultas-pendentes";
        }
        model.addAttribute("erro", "CRM não encontrado");
        return "login-medico";
    }

    @GetMapping("/logout-medico")
    public String logout(WebRequest request) {
        request.removeAttribute("medicoLogado", WebRequest.SCOPE_SESSION);
        return "redirect:/";
    }

    @GetMapping("/consultas-pendentes")
    public String consultasPendentes(WebRequest request, Model model) {
        Medico medicoLogado = (Medico) request.getAttribute("medicoLogado", WebRequest.SCOPE_SESSION);
        if (medicoLogado == null) {
            return "redirect:/login-medico";
        }
        model.addAttribute("consultas", consultaService.listarPendentesPorMedico(medicoLogado.getCodigo()));
        return "consultas-pendentes";
    }
}
