package trab.ufn.museu.controller;

import trab.ufn.museu.model.Noticia;
import trab.ufn.museu.util.Formatos;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CardNoticiaController {

    @FXML
    private ImageView imgCapa;
    @FXML
    private Label lblSemImagem;
    @FXML
    private Label lblCategoria;
    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblResumo;
    @FXML
    private Label lblAutorData;

    private Noticia noticia;

    public void setNoticia(Noticia noticia) {
        this.noticia = noticia;
        lblCategoria.setText(noticia.getCategoria().getNome().toUpperCase());
        lblTitulo.setText(noticia.getTitulo());
        if (lblResumo != null) {
            lblResumo.setText(noticia.getResumo());
        }
        lblAutorData.setText("Por " + noticia.getAutor() + " · " + Formatos.data(noticia.getDataPublicacao()));

        Image capa = Formatos.imagem(noticia.getImagem());
        imgCapa.setImage(capa);
        lblSemImagem.setVisible(capa == null);
    }

    @FXML
    private void onAbrir() {
        PrincipalController.getInstancia().abrirNoticia(noticia);
    }
}
