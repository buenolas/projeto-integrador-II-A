package br.edu.pucgoias.agenda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AgendaTelefonica {
    public void adicionarContato(Contato contato) {
        validarContato(contato);

        String sql = "INSERT INTO contatos (nome, telefone, email) VALUES (?, ?, ?)";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, contato.getNome().trim());
            ps.setString(2, contato.getTelefone().trim());
            ps.setString(3, contato.getEmail().trim());
            ps.executeUpdate();

            try (ResultSet chaves = ps.getGeneratedKeys()) {
                if (chaves.next()) {
                    contato.setId(chaves.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new AgendaException("Nao foi possivel adicionar o contato.", e);
        }
    }

    public boolean removerContato(String nome) {
        validarNome(nome);

        String sql = "DELETE FROM contatos WHERE nome = ?";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, nome.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new AgendaException("Nao foi possivel remover o contato.", e);
        }
    }

    public Optional<Contato> buscarContato(String nome) {
        validarNome(nome);

        String sql = "SELECT id, nome, telefone, email FROM contatos WHERE nome = ? ORDER BY id LIMIT 1";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, nome.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearContato(rs));
                }
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new AgendaException("Nao foi possivel buscar o contato.", e);
        }
    }

    public List<Contato> listarContatos() {
        String sql = "SELECT id, nome, telefone, email FROM contatos ORDER BY nome, id";
        List<Contato> contatos = new ArrayList<>();

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                contatos.add(mapearContato(rs));
            }
            return contatos;
        } catch (SQLException e) {
            throw new AgendaException("Nao foi possivel listar os contatos.", e);
        }
    }

    public boolean atualizarContato(String nome, Contato contatoAtualizado) {
        validarNome(nome);
        validarContato(contatoAtualizado);

        String sql = "UPDATE contatos SET nome = ?, telefone = ?, email = ? WHERE nome = ?";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, contatoAtualizado.getNome().trim());
            ps.setString(2, contatoAtualizado.getTelefone().trim());
            ps.setString(3, contatoAtualizado.getEmail().trim());
            ps.setString(4, nome.trim());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new AgendaException("Nao foi possivel atualizar o contato.", e);
        }
    }

    public boolean testarConexao() {
        try (Connection conexao = ConexaoBanco.conectar()) {
            return conexao.isValid(5);
        } catch (SQLException e) {
            return false;
        }
    }

    private Contato mapearContato(ResultSet rs) throws SQLException {
        return new Contato(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("telefone"),
                rs.getString("email")
        );
    }

    private void validarContato(Contato contato) {
        if (contato == null) {
            throw new AgendaException("O contato nao pode ser nulo.");
        }
        validarNome(contato.getNome());
        validarTexto(contato.getTelefone(), "O telefone e obrigatorio.");
        validarTexto(contato.getEmail(), "O email e obrigatorio.");
    }

    private void validarNome(String nome) {
        validarTexto(nome, "O nome e obrigatorio.");
    }

    private void validarTexto(String valor, String mensagem) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new AgendaException(mensagem);
        }
    }
}
