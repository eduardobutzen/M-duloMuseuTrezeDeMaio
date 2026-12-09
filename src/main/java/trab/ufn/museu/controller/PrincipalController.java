package trab.ufn.museu.controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import trab.ufn.museu.model.Noticia;

public class PrincipalController {

    private static PrincipalController instancia;

    @FXML
    private StackPane areaConteudo;
    @FXML
    private Button btnFeed;
    @FXML
    private Button btnNoticias;
    @FXML
    private Button btnCategorias;

    public static PrincipalController getInstancia() {
        return instancia;
    }

    @FXML
    public void initialize() {
        instancia = this;
        abrirFeed();
    }

    @FXML
    private void onFeed() {
        abrirFeed();
    }

    @FXML
    private void onNoticias() {
        abrirTela("GerenciarNoticias.fxml", btnNoticias);
    }

    @FXML
    private void onCategorias() {
        abrirTela("GerenciarCategorias.fxml", btnCategorias);
    }

    public void abrirFeed() {
        abrirTela("Feed.fxml", btnFeed);
    }

    public void abrirNoticia(Noticia noticia) {
        FXMLLoader loader = abrirTela("NoticiaDetalhe.fxml", btnFeed);
        NoticiaDetalheController detalhe = loader.getController();
        detalhe.setNoticia(noticia);
    }

    private FXMLLoader abrirTela(String arquivo, Button botao) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/trab/ufn/museu/view/" + arquivo));
        try {
            Parent tela = loader.load();
            areaConteudo.getChildren().setAll(tela);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao abrir a tela " + arquivo, e);
        }
        btnFeed.getStyleClass().remove("nav-ativo");
        btnNoticias.getStyleClass().remove("nav-ativo");
        btnCategorias.getStyleClass().remove("nav-ativo");
        botao.getStyleClass().add("nav-ativo");
        return loader;
    }
}
