package trab.ufn.museu.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import trab.ufn.museu.model.Categoria;
import trab.ufn.museu.model.Noticia;
import trab.ufn.museu.util.Conexao;

public class NoticiaDAO {

    private static final String SELECT =
            "SELECT n.*, c.nome AS categoria_nome FROM noticia n "
            + "JOIN categoria c ON c.id = n.categoria_id ";

    public void inserir(Noticia noticia) throws SQLException {
        String sql = "INSERT INTO noticia (titulo, resumo, texto, imagem, situacao, destaque, "
                + "data_publicacao, autor, categoria_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            preencher(stmt, noticia);
            stmt.executeUpdate();
        }
    }

    public void editar(Noticia noticia) throws SQLException {
        String sql = "UPDATE noticia SET titulo = ?, resumo = ?, texto = ?, imagem = ?, situacao = ?, "
                + "destaque = ?, data_publicacao = ?, autor = ?, categoria_id = ? WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            preencher(stmt, noticia);
            stmt.setInt(10, noticia.getId());
            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM noticia WHERE id = ?";
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public List<Noticia> listar(String situacao) throws SQLException {
        String sql = SELECT;
        if (situacao != null) {
            sql += "WHERE n.situacao = ? ";
        }
        sql += "ORDER BY n.id DESC";

        List<Noticia> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (situacao != null) {
                stmt.setString(1, situacao);
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarNoticia(rs));
                }
            }
        }
        return lista;
    }

    public List<Noticia> listarFeed(String busca, Categoria categoria) throws SQLException {
        String sql = SELECT + "WHERE n.situacao = ? "
                + "AND (n.titulo LIKE ? OR n.resumo LIKE ? OR n.texto LIKE ?) ";
        if (categoria != null) {
            sql += "AND n.categoria_id = ? ";
        }
        sql += "ORDER BY n.data_publicacao DESC, n.id DESC";

        List<Noticia> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, Noticia.PUBLICADA);
            stmt.setString(2, "%" + busca + "%");
            stmt.setString(3, "%" + busca + "%");
            stmt.setString(4, "%" + busca + "%");
            if (categoria != null) {
                stmt.setInt(5, categoria.getId());
            }
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarNoticia(rs));
                }
            }
        }
        return lista;
    }

    private void preencher(PreparedStatement stmt, Noticia noticia) throws SQLException {
        stmt.setString(1, noticia.getTitulo());
        stmt.setString(2, noticia.getResumo());
        stmt.setString(3, noticia.getTexto());
        stmt.setString(4, noticia.getImagem());
        stmt.setString(5, noticia.getSituacao());
        stmt.setBoolean(6, noticia.isDestaque());
        if (noticia.getDataPublicacao() == null) {
            stmt.setDate(7, null);
        } else {
            stmt.setDate(7, Date.valueOf(noticia.getDataPublicacao()));
        }
        stmt.setString(8, noticia.getAutor());
        stmt.setInt(9, noticia.getCategoria().getId());
    }

    private Noticia montarNoticia(ResultSet rs) throws SQLException {
        Noticia n = new Noticia();
        n.setId(rs.getInt("id"));
        n.setTitulo(rs.getString("titulo"));
        n.setResumo(rs.getString("resumo"));
        n.setTexto(rs.getString("texto"));
        n.setImagem(rs.getString("imagem"));
        n.setSituacao(rs.getString("situacao"));
        n.setDestaque(rs.getBoolean("destaque"));
        if (rs.getDate("data_publicacao") != null) {
            n.setDataPublicacao(rs.getDate("data_publicacao").toLocalDate());
        }
        n.setAutor(rs.getString("autor"));
        n.setCategoria(new Categoria(rs.getInt("categoria_id"), rs.getString("categoria_nome")));
        return n;
    }
}
