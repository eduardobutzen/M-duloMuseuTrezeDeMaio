package trab.ufn.museu.controller;

import trab.ufn.museu.model.Noticia;
import trab.ufn.museu.util.Formatos;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class NoticiaDetalheController {

    @FXML
    private Label lblCategoria;
    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblAutorData;
    @FXML
    private ImageView imgCapa;
    @FXML
    private Label lblSemImagem;
    @FXML
    private Label lblResumo;
    @FXML
    private Label lblTexto;

    public void setNoticia(Noticia noticia) {
        lblCategoria.setText(noticia.getCategoria().getNome().toUpperCase());
        lblTitulo.setText(noticia.getTitulo());
        lblAutorData.setText("Por " + noticia.getAutor() + " · publicada em "
                + Formatos.data(noticia.getDataPublicacao()));
        lblResumo.setText(noticia.getResumo());
        lblTexto.setText(noticia.getTexto());

        Image capa = Formatos.imagem(noticia.getImagem());
        imgCapa.setImage(capa);
        lblSemImagem.setVisible(capa == null);
    }

    @FXML
    private void onVoltar() {
        PrincipalController.getInstancia().abrirFeed();
    }
}
