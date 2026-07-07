package com.lemure17.healthflow.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.lemure17.healthflow.model.Receituario;



@Repository
public class ReceituarioRepository {
    
    private final JdbcTemplate jdbc;

    public ReceituarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Receituario> findAll() {
        String sql = "SELECT * FROM receituario";
        return jdbc.query(sql, this::mapRow);
    }

    public Optional<Receituario> findById(Integer id) {
        String sql = "SELECT * FROM receituario WHERE codigo = ?";
        List<Receituario> resultado = jdbc.query(sql, this::mapRow, id);
        return resultado.stream().findFirst();
    }


    public void save(Receituario r) {
        String sql = "INSERT INTO receituario (observacao, prontuario_id) VALUES (?, ?)";
        jdbc.update(sql, r.getObservacao(), r.getProntuarioId());
    }


    public void update(Receituario r) {
        String sql = "UPDATE receituario SET observacao = ?, prontuario_id = ? WHERE codigo = ?";
        jdbc.update(sql, r.getObservacao(), r.getProntuarioId(), r.getCodigo());
    }



    //@gemini, não existe coluna dataEmissao na tabela receituario, então o método mapRow não pode setar esse valor.

    public void deleteById(Integer id) {
        String sql = "DELETE FROM receituario WHERE codigo = ?";
        jdbc.update(sql, id);
    }


    private Receituario mapRow(ResultSet rs, int rowNum) throws SQLException {
        Receituario r = new Receituario();
        r.setCodigo((long) rs.getInt("codigo"));
        r.setObservacao(rs.getString("observacao"));
        r.setProntuarioId((long) rs.getInt("prontuario_id"));
        return r;
    }


}
