package com.lemure17.healthflow.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.lemure17.healthflow.model.Prontuario;
import com.lemure17.healthflow.repository.ProntuarioRepository;

@Service
public class ProntuarioService {

    private final ProntuarioRepository prontuarioRepository;

    public ProntuarioService(ProntuarioRepository prontuarioRepository) {
        this.prontuarioRepository = prontuarioRepository;
    }

    public List<Prontuario> listarTodos() {
        return prontuarioRepository.findAll();
    }

    public Optional<Prontuario> buscarPorId(Integer id) {
        return prontuarioRepository.findById(id);
    }

    public void salvar(Prontuario prontuario) {
        prontuarioRepository.save(prontuario);
    }

    public void atualizar(Prontuario prontuario) {
        prontuarioRepository.update(prontuario);
    }

    public void deletar(Integer id) {
        prontuarioRepository.deleteById(id);
    }
}