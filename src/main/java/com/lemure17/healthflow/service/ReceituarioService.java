package com.lemure17.healthflow.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.lemure17.healthflow.model.Receituario;
import com.lemure17.healthflow.repository.ReceituarioRepository;

@Service
public class ReceituarioService {

    private final ReceituarioRepository receituarioRepository;

    public ReceituarioService(ReceituarioRepository receituarioRepository) {
        this.receituarioRepository = receituarioRepository;
    }

    public List<Receituario> listarTodos() {
        return receituarioRepository.findAll();
    }

    public Optional<Receituario> buscarPorId(Integer id) {
        return receituarioRepository.findById(id);
    }

    public void salvar(Receituario receituario) {
        receituarioRepository.save(receituario);
    }

    public void atualizar(Receituario receituario) {
        receituarioRepository.update(receituario);
    }

    public void deletar(Integer id) {
        receituarioRepository.deleteById(id);
    }
}