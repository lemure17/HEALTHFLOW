package com.lemure17.healthflow.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.lemure17.healthflow.model.Medico;
import com.lemure17.healthflow.service.ConsultaService;
import com.lemure17.healthflow.service.MedicoService;

import jakarta.servlet.http.HttpSession;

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
    public String login(String crm, Model model, HttpSession session) {
        Optional<Medico> medico = medicoService.buscarPorCrm(crm);
        if (medico.isPresent()) {
            session.setAttribute("medicoLogado", medico.get());
            return "redirect:/consultas-pendentes";
        }
        model.addAttribute("erro", "CRM não encontrado");
        return "login-medico";
    }

    @GetMapping("/logout-medico")
    public String logout(HttpSession session) {
        session.removeAttribute("medicoLogado");
        return "redirect:/";
    }

    @GetMapping("/consultas-pendentes")
    public String consultasPendentes(HttpSession session, Model model) {
        Medico medicoLogado = (Medico) session.getAttribute("medicoLogado");
        if (medicoLogado == null) {
            return "redirect:/login-medico";
        }
        model.addAttribute("consultas", consultaService.listarPendentesPorMedico(medicoLogado.getCodigo()));
        return "consultas-pendentes";
    }
}
