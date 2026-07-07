package com.lemure17.healthflow.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.lemure17.healthflow.model.Medicamento;

@Repository
public class MedicamentoRepository {

    private final JdbcTemplate jdbc;

    public MedicamentoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    
    public List<Medicamento> findAll() {
        String sql = "SELECT * FROM medicamento";
        return jdbc.query(sql, this::mapRow);
    }

   
    public Optional<Medicamento> findById(Integer id) {
        String sql = "SELECT * FROM medicamento WHERE codigo = ?";
        List<Medicamento> resultado = jdbc.query(sql, this::mapRow, id);
        return resultado.stream().findFirst();
    }

    // Inserir novo
    public void save(Medicamento m) {
        String sql = "INSERT INTO medicamento (nome, descricao) VALUES (?, ?)";
        jdbc.update(sql, m.getNome(), m.getDescricao());
    }

    // Atualizar existente
    public void update(Medicamento m) {
        String sql = "UPDATE medicamento SET nome = ?, descricao = ? WHERE codigo = ?";
        jdbc.update(sql, m.getNome(), m.getDescricao(), m.getCodigo());
    }

    // Deletar existente
    public void deleteById(Integer id) {
        String sql = "DELETE FROM medicamento WHERE codigo = ?";
        jdbc.update(sql, id);
    }

    
    private Medicamento mapRow(ResultSet rs, int rowNum) throws SQLException {
        Medicamento m = new Medicamento();
        m.setCodigo((long) rs.getInt("codigo"));
        m.setNome(rs.getString("nome"));
        m.setDescricao(rs.getString("descricao"));
        return m;
    }
}