package trab.ufn.museu.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import trab.ufn.museu.dao.CategoriaDAO;
import trab.ufn.museu.dao.NoticiaDAO;
import trab.ufn.museu.model.Categoria;
import trab.ufn.museu.model.Noticia;

public class FeedController {

    @FXML
    private TextField txtBusca;
    @FXML
    private ComboBox<Categoria> cmbCategoria;
    @FXML
    private Label lblDestaques;
    @FXML
    private ScrollPane scrollDestaques;
    @FXML
    private HBox hboxDestaques;
    @FXML
    private Label lblVazio;
    @FXML
    private VBox vboxNoticias;

    private final CategoriaDAO categoriaDAO = new CategoriaDAO();
    private final NoticiaDAO noticiaDAO = new NoticiaDAO();

    @FXML
    public void initialize() {
        try {
            cmbCategoria.setItems(FXCollections.observableArrayList(categoriaDAO.listar()));
        } catch (SQLException e) {
            mostrarAviso("Erro no banco: " + e.getMessage());
            return;
        }
        cmbCategoria.setOnAction(e -> carregar());
        carregar();
    }

    @FXML
    private void onBuscar() {
        carregar();
    }

    @FXML
    private void onLimpar() {
        txtBusca.clear();
        cmbCategoria.getSelectionModel().clearSelection();
        carregar();
    }

    private void carregar() {
        hboxDestaques.getChildren().clear();
        vboxNoticias.getChildren().clear();
        lblVazio.setVisible(false);
        lblVazio.setManaged(false);
        try {
            List<Noticia> noticias = noticiaDAO.listarFeed(txtBusca.getText().trim(), cmbCategoria.getValue());
            for (Noticia noticia : noticias) {
                if (noticia.isDestaque()) {
                    hboxDestaques.getChildren().add(criarCard("CardDestaque.fxml", noticia));
                } else {
                    vboxNoticias.getChildren().add(criarCard("CardNoticia.fxml", noticia));
                }
            }
            boolean temDestaque = !hboxDestaques.getChildren().isEmpty();
            lblDestaques.setVisible(temDestaque);
            lblDestaques.setManaged(temDestaque);
            scrollDestaques.setVisible(temDestaque);
            scrollDestaques.setManaged(temDestaque);
            if (noticias.isEmpty()) {
                mostrarAviso("Nenhuma notícia encontrada.");
            }
        } catch (SQLException e) {
            mostrarAviso("Erro no banco: " + e.getMessage());
        } catch (IOException e) {
            mostrarAviso("Erro ao montar o feed: " + e.getMessage());
        }
    }

    private Node criarCard(String arquivo, Noticia noticia) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/trab/ufn/museu/view/" + arquivo));
        Node card = loader.load();
        CardNoticiaController controller = loader.getController();
        controller.setNoticia(noticia);
        return card;
    }

    private void mostrarAviso(String texto) {
        lblVazio.setText(texto);
        lblVazio.setVisible(true);
        lblVazio.setManaged(true);
    }
}
