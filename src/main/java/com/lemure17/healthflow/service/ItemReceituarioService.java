package com.lemure17.healthflow.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.lemure17.healthflow.model.ItemReceituario;
import com.lemure17.healthflow.repository.ItemReceituarioRepository;

@Service
public class ItemReceituarioService {

    private final ItemReceituarioRepository itemReceituarioRepository;

    public ItemReceituarioService(ItemReceituarioRepository itemReceituarioRepository) {
        this.itemReceituarioRepository = itemReceituarioRepository;
    }

    public List<ItemReceituario> listarTodos() {
        return itemReceituarioRepository.findAll();
    }

    public Optional<ItemReceituario> buscarPorId(Integer id) {
        return itemReceituarioRepository.findById(id);
    }

    public void salvar(ItemReceituario item) {
        itemReceituarioRepository.save(item);
    }

    public void atualizar(ItemReceituario item) {
        itemReceituarioRepository.update(item);
    }

    public void deletar(Integer id) {
        itemReceituarioRepository.deleteById(id);
    }
}