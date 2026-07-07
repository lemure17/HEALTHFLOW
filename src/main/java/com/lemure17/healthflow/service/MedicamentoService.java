package com.lemure17.healthflow.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.lemure17.healthflow.model.Medicamento;
import com.lemure17.healthflow.repository.MedicamentoRepository;

@Service
public class MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;

    public MedicamentoService(MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    public List<Medicamento> listarTodos() {
        return medicamentoRepository.findAll();
    }

    public Optional<Medicamento> buscarPorId(Integer id) {
        return medicamentoRepository.findById(id);
    }

    public void salvar(Medicamento medicamento) {
        medicamentoRepository.save(medicamento);
    }

    public void atualizar(Medicamento medicamento) {
        medicamentoRepository.update(medicamento);
    }

    public void deletar(Integer id) {
        medicamentoRepository.deleteById(id);
    }
}