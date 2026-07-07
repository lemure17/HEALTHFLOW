package com.lemure17.healthflow.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.lemure17.healthflow.model.Prontuario;



@Repository
public class ProntuarioRepository {
    
    private final JdbcTemplate jdbc;

    public ProntuarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Prontuario> findAll() {
        String sql = "SELECT * FROM prontuario";
        return jdbc.query(sql, this::mapRow);
    }


    private Prontuario mapRow(ResultSet rs, int rowNum) throws SQLException {
        Prontuario p = new Prontuario();
        p.setCodigo((long) rs.getInt("codigo"));
        p.setDescricao(rs.getString("descricao"));
        p.setObservacao(rs.getString("observacao"));
        p.setConsultaId((long) rs.getInt("consulta_id"));
        return p;
    }


    public void save(Prontuario p) {
        String sql = "INSERT INTO pronturario (descricao, observacao, consulta_id) VALUES (?, ?, ?)";
        jdbc.update(sql, p.getDescricao(), p.getObservacao(), p.getConsultaId());
    }

    public void update(Prontuario p) {
        String sql = "UPDATE pronturario SET descricao = ?, observacao = ?, consulta_id = ? WHERE codigo = ?";
        jdbc.update(sql, p.getDescricao(), p.getObservacao(), p.getConsultaId(), p.getCodigo());
    }

    public void deleteById(Integer id) {
        String sql = "DELETE FROM pronturario WHERE codigo = ?";
        jdbc.update(sql, id);
    }

    public Optional<Prontuario> findById(Integer id) {
        String sql = "SELECT * FROM pronturario WHERE codigo = ?";
        List<Prontuario> resultado = jdbc.query(sql, this::mapRow, id);
        return resultado.stream().findFirst();
    }






}
