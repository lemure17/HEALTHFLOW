package com.lemure17.healthflow.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.lemure17.healthflow.model.Paciente;
import com.lemure17.healthflow.repository.PacienteRepository;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    public Optional<Paciente> buscarPorId(Long id) {
        return pacienteRepository.findById(id);
    }

    public void salvar(Paciente paciente) {
        pacienteRepository.save(paciente);
    }

    public void atualizar(Paciente paciente) {
        pacienteRepository.update(paciente);
    }

    public void deletar(Long id) {
        pacienteRepository.deleteById(id);
    }
}