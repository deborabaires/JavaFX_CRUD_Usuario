package com.template;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UsuarioDAO {
    private static final Logger logger = Logger.getLogger(UsuarioDAO.class.getName());

    public ArrayList<UsuarioDTO> listarUsuarios() {
        String sql = "SELECT * FROM usuario";
        ArrayList<UsuarioDTO> listaUsuarios = new ArrayList<>();

        try (Connection c = new ConexaoBD().conectaBD(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                UsuarioDTO usuario = new UsuarioDTO();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                listaUsuarios.add(usuario);
            }

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Erro ao listar usuário", e);
        }
        return listaUsuarios;
    }

    public void cadastrarUsuario(UsuarioDTO usuario) {
        String sql = "insert into usuario (nome, email) values (?,?)";

        try (Connection c = new ConexaoBD().conectaBD(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.execute();

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Erro ao cadastrar usuário", e);
        }
    }
}
