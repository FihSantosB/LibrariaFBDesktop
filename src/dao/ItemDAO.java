package dao;

import db.DB;
import model.Item;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ItemDAO {

    public List<Item> listar() {
        String sql = "SELECT * FROM itens ORDER BY item_id DESC";
        List<Item> lista = new ArrayList<>();

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) lista.add(map(rs));

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar itens: " + e.getMessage(), e);
        }
        return lista;
    }

    public Item inserir(Item i) {
        String sql = "INSERT INTO itens (titulo, autor, editora, isbn, genero, ano_publicacao, sinopse, " +
                     "quantidade, localizacao, tipo_item, status, capa_url, data_cadastro) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, i.getTitulo());
            ps.setString(2, i.getAutor());
            ps.setString(3, i.getEditora());
            ps.setString(4, i.getIsbn());
            ps.setString(5, i.getGenero());

            // ano_publicacao pode ser null
            if (i.getAnoPublicacao() == null) ps.setNull(6, Types.INTEGER);
            else ps.setInt(6, i.getAnoPublicacao());

            ps.setString(7, i.getSinopse());
            ps.setInt(8, i.getQuantidade());
            ps.setString(9, i.getLocalizacao());
            ps.setString(10, i.getTipoItem());
            ps.setString(11, i.getStatus());
            ps.setString(12, i.getCapaUrl());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) i.setItemId(keys.getInt(1));
            }
            return i;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir item: " + e.getMessage(), e);
        }
    }

    private Item map(ResultSet rs) throws SQLException {
        int id = rs.getInt("item_id");
        String titulo = rs.getString("titulo");
        String autor = rs.getString("autor");
        String editora = rs.getString("editora");
        String isbn = rs.getString("isbn");
        String genero = rs.getString("genero");

        Integer ano = (Integer) rs.getObject("ano_publicacao"); // pode ser null
        String sinopse = rs.getString("sinopse");
        int qtd = rs.getInt("quantidade");
        String loc = rs.getString("localizacao");
        String tipo = rs.getString("tipo_item");
        String status = rs.getString("status");
        String capa = rs.getString("capa_url");

        Timestamp ts = rs.getTimestamp("data_cadastro");
        LocalDateTime dataCadastro = (ts != null) ? ts.toLocalDateTime() : null;

        return new Item(id, titulo, autor, editora, isbn, genero, ano, sinopse, qtd, loc, tipo, status, capa, dataCadastro);
    }
}
