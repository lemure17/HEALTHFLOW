package com.lemure17.healthflow.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.lemure17.healthflow.model.Paciente;

@Repository
public class PacienteRepository {
    
    private final JdbcTemplate jdbc;

    public PacienteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Paciente> findAll() {
        String sql = "SELECT * FROM paciente";
        return jdbc.query(sql, this::mapRow);
    }

    public Optional<Paciente> findById(Long id) {
        String sql = "SELECT * FROM paciente WHERE codigo= ?";
        List<Paciente> resultado = jdbc.query(sql, this::mapRow, id);
        return resultado.stream().findFirst();
    }

    public void save(Paciente p) {
        String sql = "INSERT INTO paciente (cpf, nome, endereco, contato, plano_saude) VALUES (?, ?, ?, ?, ?)";
        jdbc.update(sql, p.getCpf(), p.getNome(), p.getEndereco(), p.getContato(), p.getPlanoSaude());
    }

    public void update(Paciente p) {
        String sql = "UPDATE paciente SET cpf = ?, nome = ?, endereco = ?, contato = ?, plano_saude = ? WHERE codigo = ?";
        jdbc.update(sql, p.getCpf(), p.getNome(), p.getEndereco(), p.getContato(), p.getPlanoSaude(), p.getCodigo());
    }

    public void deleteById(Long codigo) {
        String sql = "DELETE FROM paciente WHERE codigo = ?";
        jdbc.update(sql, codigo);
    }

    private Paciente mapRow(ResultSet rs, int rowNum) throws SQLException {
        Paciente p = new Paciente();
        p.setCodigo(rs.getLong("codigo"));
        p.setCpf(rs.getString("cpf"));
        p.setNome(rs.getString("nome"));
        p.setEndereco(rs.getString("endereco"));
        p.setContato(rs.getString("contato"));
        p.setPlanoSaude(rs.getString("plano_saude"));
        return p;
    }



}
