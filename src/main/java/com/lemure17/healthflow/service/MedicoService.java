package com.lemure17.healthflow.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.lemure17.healthflow.model.Medico;
import com.lemure17.healthflow.repository.MedicoRepository;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public List<Medico> listarTodos() {
        return medicoRepository.findAll();
    }

    public Optional<Medico> buscarPorId(Long id) {
        return medicoRepository.findById(id);
    }

    public Optional<Medico> buscarPorCrm(String crm) {
        return medicoRepository.findByCrm(crm);
    }

    public void salvar(Medico medico) {
        medicoRepository.save(medico);
    }

    public void atualizar(Medico medico) {
        medicoRepository.update(medico);
    }

    public void deletar(Long id) {
        medicoRepository.deleteById(id);
    }
}