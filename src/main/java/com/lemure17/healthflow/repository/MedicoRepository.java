package com.lemure17.healthflow.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;  

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.lemure17.healthflow.model.Medico;

@Repository
public class MedicoRepository {
    
    private final JdbcTemplate jdbc;

    public MedicoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Medico> findAll() {
        String sql = "SELECT * FROM medico";
        return jdbc.query(sql, this::mapRow);
    }

    public Optional<Medico> findById(Long id) {
        String sql = "SELECT * FROM medico WHERE codigo= ?";
        List<Medico> resultado = jdbc.query(sql, this::mapRow, id);
        return resultado.stream().findFirst();
    }

    public Optional<Medico> findByCrm(String crm) {
        String sql = "SELECT * FROM medico WHERE crm = ?";
        List<Medico> resultado = jdbc.query(sql, this::mapRow, crm);
        return resultado.stream().findFirst();
    }

    public void save(Medico m) {
        String sql = "INSERT INTO medico (crm, nome, especialidade, contato) VALUES (?, ?, ?, ?)";
        jdbc.update(sql, m.getCrm(), m.getNome(), m.getEspecialidade(), m.getContato());
    }

    public void update(Medico m) {
        String sql = "UPDATE medico SET crm = ?, nome = ?, especialidade = ?, contato = ? WHERE codigo = ?";
        jdbc.update(sql, m.getCrm(), m.getNome(), m.getEspecialidade(), m.getContato(), m.getCodigo());
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM medico WHERE codigo = ?";
        jdbc.update(sql, id);
    }

    private Medico mapRow(ResultSet rs, int rowNum) throws SQLException {
        Medico m = new Medico();
        m.setCodigo(rs.getLong("codigo"));
        m.setCrm(rs.getString("crm"));
        m.setNome(rs.getString("nome"));
        m.setEspecialidade(rs.getString("especialidade"));
        m.setContato(rs.getString("contato"));
        return m;
    }


}
