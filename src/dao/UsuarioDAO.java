package dao;

import db.DB;
import model.Usuario;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // ✅ Login: senha no banco está em SHA2(?,256) e status é 'ativo'
    public Usuario autenticar(String email, String senhaPura) {
        String sql = "SELECT * FROM Usuarios " +
                     "WHERE email = ? " +
                     "AND senha = SHA2(?, 256) " +
                     "AND status = 'ativo' " +
                     "LIMIT 1";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, senhaPura);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapUsuario(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao autenticar: " + e.getMessage(), e);
        }
        return null;
    }

    // ✅ Listar usuários
    public List<Usuario> listar() {
        String sql = "SELECT * FROM Usuarios ORDER BY usuario_id DESC";
        List<Usuario> lista = new ArrayList<>();

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) lista.add(mapUsuario(rs));

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar usuários: " + e.getMessage(), e);
        }
        return lista;
    }

    // ✅ Inserir usuário (salva senha como SHA2)
    public Usuario inserir(Usuario u) {
        String sql = "INSERT INTO Usuarios " +
                     "(nome, cpf, email, telefone, senha, tipo_usuario, status, data_cadastro) " +
                     "VALUES (?, ?, ?, ?, SHA2(?,256), ?, ?, NOW())";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, u.getNome());
            ps.setString(2, u.getCpf());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getTelefone());
            ps.setString(5, u.getSenha());           // senha pura -> banco guarda hash
            ps.setString(6, u.getTipoUsuario());
            ps.setString(7, u.getStatus());          // ex.: "ativo"

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) u.setUsuarioId(keys.getInt(1));
            }

            return u;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir usuário: " + e.getMessage(), e);
        }
    }

    public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM Usuarios WHERE usuario_id = ?";

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapUsuario(rs);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar usuário: " + e.getMessage(), e);
        }
        return null;
    }

    private Usuario mapUsuario(ResultSet rs) throws SQLException {
        int usuarioId = rs.getInt("usuario_id");
        String nome = rs.getString("nome");
        String cpf = rs.getString("cpf");
        String email = rs.getString("email");
        String telefone = rs.getString("telefone");

        // não carregamos o hash para o objeto
        String senha = "";

        String tipoUsuario = rs.getString("tipo_usuario");
        String status = rs.getString("status");

        Timestamp ts = rs.getTimestamp("data_cadastro");
        LocalDateTime dataCadastro = (ts != null) ? ts.toLocalDateTime() : null;

        // ✅ seu construtor: (id, nome, cpf, email, telefone, senha, tipoUsuario, status, dataCadastro)
        return new Usuario(usuarioId, nome, cpf, email, telefone, senha, tipoUsuario, status, dataCadastro);
    }
}
