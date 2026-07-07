package com.lemure17.healthflow.repository;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import com.lemure17.healthflow.model.ItemReceituario;

@Repository
public class ItemReceituarioRepository { // <- corrigido: nome não colide mais com o model

    private final JdbcTemplate jdbc;

    public ItemReceituarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ItemReceituario> findAll() {
        String sql = "SELECT * FROM item_receituario";
        return jdbc.query(sql, this::mapRow);
    }

    public Optional<ItemReceituario> findById(Integer id) {
        String sql = "SELECT * FROM item_receituario WHERE codigo = ?";
        List<ItemReceituario> resultado = jdbc.query(sql, this::mapRow, id);
        return resultado.stream().findFirst();
    }

    public void save(ItemReceituario item) {
        // corrigido: colunas reais da tabela, não as do molde de Medicamento
        String sql = "INSERT INTO item_receituario " +
                "(dosagem, intervaloEntreDoses, observacao, receituario_id, medicamento_id) " +
                "VALUES (?, ?, ?, ?, ?)";
        jdbc.update(sql,
                item.getDosagem(),
                item.getIntervaloEntreDoses(),
                item.getObservacao(),
                item.getReceituarioId(),
                item.getMedicamentoId());
    }

    public void update(ItemReceituario item) {
        String sql = "UPDATE item_receituario SET " +
                "dosagem = ?, intervaloEntreDoses = ?, observacao = ?, " +
                "receituario_id = ?, medicamento_id = ? WHERE codigo = ?";
        jdbc.update(sql,
                item.getDosagem(),
                item.getIntervaloEntreDoses(),
                item.getObservacao(),
                item.getReceituarioId(),
                item.getMedicamentoId(),
                item.getCodigo());
    }

    public void deleteById(Integer id) {
        String sql = "DELETE FROM item_receituario WHERE codigo = ?";
        jdbc.update(sql, id);
    }

    private ItemReceituario mapRow(ResultSet rs, int rowNum) throws SQLException {
        ItemReceituario item = new ItemReceituario();
        item.setCodigo((long) rs.getInt("codigo"));
        item.setDosagem(rs.getDouble("dosagem"));
        item.setIntervaloEntreDoses(rs.getTime("intervaloEntreDoses").toLocalTime()); 
        item.setObservacao(rs.getString("observacao"));
        item.setReceituarioId(rs.getLong("receituario_id"));
        item.setMedicamentoId(rs.getLong("medicamento_id"));
        return item;
    }
}