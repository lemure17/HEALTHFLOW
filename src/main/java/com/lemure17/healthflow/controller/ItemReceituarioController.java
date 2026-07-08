package com.lemure17.healthflow.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.context.request.WebRequest;

import com.lemure17.healthflow.model.ItemReceituario;
import com.lemure17.healthflow.service.ItemReceituarioService;

@Controller
@RequestMapping("/itens-receituario")
public class ItemReceituarioController {

    private final ItemReceituarioService itemReceituarioService;

    public ItemReceituarioController(ItemReceituarioService itemReceituarioService) {
        this.itemReceituarioService = itemReceituarioService;
    }

    @GetMapping
    public String listar(Model model) {
        List<ItemReceituario> itens = itemReceituarioService.listarTodos();
        model.addAttribute("itens", itens);
        return "itemreceituario/lista";
    }

    @GetMapping("/novo")
    public String novoForm(Model model, WebRequest request) {
        if (request.getAttribute("medicoLogado", WebRequest.SCOPE_SESSION) == null) {
            return "redirect:/login-medico";
        }
        model.addAttribute("item", new ItemReceituario());
        return "itemreceituario/form";
    }

    @PostMapping
    public String salvar(ItemReceituario item, WebRequest request) {
        if (request.getAttribute("medicoLogado", WebRequest.SCOPE_SESSION) == null) {
            return "redirect:/login-medico";
        }
        if (item.getCodigo() == null) {
            itemReceituarioService.salvar(item);
        } else {
            itemReceituarioService.atualizar(item);
        }
        return "redirect:/itens-receituario";
    }

    @GetMapping("/{id}/editar")
    public String editarForm(@PathVariable Integer id, Model model, WebRequest request) {
        if (request.getAttribute("medicoLogado", WebRequest.SCOPE_SESSION) == null) {
            return "redirect:/login-medico";
        }
        itemReceituarioService.buscarPorId(id).ifPresent(i -> model.addAttribute("item", i));
        return "itemreceituario/form";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Integer id) {
        itemReceituarioService.deletar(id);
        return "redirect:/itens-receituario";
    }
}