package com.lemure17.healthflow.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.lemure17.healthflow.model.Consulta;

@Repository
public class ConsultaRepository {
    

    private final JdbcTemplate jdbc;

    public ConsultaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Consulta> findAll() {
        String sql = "SELECT * FROM consulta";
        return jdbc.query(sql, this::mapRow);
    }

    public List<Consulta> findPendentesByMedicoId(Long medicoId) {
        String sql = "SELECT c.* FROM consulta c " +
                     "LEFT JOIN prontuario p ON c.codigo = p.consulta_id " +
                     "WHERE c.medico_id = ? AND p.codigo IS NULL";
        return jdbc.query(sql, this::mapRow, medicoId);
    }

    private Consulta mapRow(ResultSet rs, int rowNum) throws SQLException {
        Consulta c = new Consulta();
        c.setCodigo((long) rs.getInt("codigo"));
        c.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());
        c.setDataHoraVolta(rs.getTimestamp("dataHoraVolta") != null ? rs.getTimestamp("dataHoraVolta").toLocalDateTime() : null);
        c.setObservacao(rs.getString("observacao"));
        c.setPacienteId((long) rs.getInt("paciente_id"));
        c.setMedicoId((long) rs.getInt("medico_id"));
        return c;
    }


    public void save(Consulta c) {
        String sql = "INSERT INTO consulta (dataHora, observacao, paciente_id, medico_id) VALUES (?, ?, ?, ?)";
        jdbc.update(sql, c.getDataHora(), c.getObservacao(), c.getPacienteId(), c.getMedicoId());
    }

    public void update(Consulta c) {
        String sql = "UPDATE consulta SET dataHora = ?, observacao = ?, paciente_id = ?, medico_id = ? WHERE codigo = ?";
        jdbc.update(sql, c.getDataHora(), c.getObservacao(), c.getPacienteId(), c.getMedicoId(), c.getCodigo());
    }

    public void deleteById(Integer id) {
        String sql = "DELETE FROM consulta WHERE codigo = ?";
        jdbc.update(sql, id);
    }

    public Optional<Consulta> findById(Integer id) {
        String sql = "SELECT * FROM consulta WHERE codigo = ?";
        List<Consulta> resultado = jdbc.query(sql, this::mapRow, id);
        return resultado.stream().findFirst();
    }


}
