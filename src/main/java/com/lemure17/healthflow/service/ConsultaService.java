package com.lemure17.healthflow.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.lemure17.healthflow.model.Consulta;
import com.lemure17.healthflow.repository.ConsultaRepository;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;

    public ConsultaService(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    public List<Consulta> listarTodos() {
        return consultaRepository.findAll();
    }

    public Optional<Consulta> buscarPorId(Integer id) {
        return consultaRepository.findById(id);
    }

    public void salvar(Consulta consulta) {
        consultaRepository.save(consulta);
    }

    public void atualizar(Consulta consulta) {
        consultaRepository.update(consulta);
    }

    public List<Consulta> listarPendentesPorMedico(Long medicoId) {
        return consultaRepository.findPendentesByMedicoId(medicoId);
    }

    public void deletar(Integer id) {
        consultaRepository.deleteById(id);
    }
}