package trab.ufn.museu.controller;

import java.io.File;
import java.sql.SQLException;
import java.time.LocalDate;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import trab.ufn.museu.dao.CategoriaDAO;
import trab.ufn.museu.dao.NoticiaDAO;
import trab.ufn.museu.model.Categoria;
import trab.ufn.museu.model.Noticia;
import trab.ufn.museu.util.Formatos;

public class GerenciarNoticiasController extends CadastroController {

    private static final String TODAS = "Todas";

    @FXML
    private ComboBox<String> cmbFiltroSituacao;
    @FXML
    private TableView<Noticia> tblNoticias;
    @FXML
    private TableColumn<Noticia, String> colTitulo;
    @FXML
    private TableColumn<Noticia, String> colCategoria;
    @FXML
    private TableColumn<Noticia, String> colSituacao;
    @FXML
    private TableColumn<Noticia, String> colDestaque;
    @FXML
    private TableColumn<Noticia, String> colDataPublicacao;
    @FXML
    private TextField txtTitulo;
    @FXML
    private ComboBox<Categoria> cmbCategoria;
    @FXML
    private ComboBox<String> cmbSituacao;
    @FXML
    private DatePicker dpDataPublicacao;
    @FXML
    private TextField txtAutor;
    @FXML
    private CheckBox chkDestaque;
    @FXML
    private TextArea txtResumo;
    @FXML
    private TextArea txtTexto;
    @FXML
    private ImageView imgCapa;
    @FXML
    private Label lblSemImagem;
    @FXML
    private Label lblImagem;

    private final NoticiaDAO noticiaDAO = new NoticiaDAO();
    private final CategoriaDAO categoriaDAO = new CategoriaDAO();
    private Noticia selecionada;
    private String imagem;

    @FXML
    public void initialize() {
        colTitulo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTitulo()));
        colCategoria.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCategoria().getNome()));
        colSituacao.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getSituacao()));
        colDestaque.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isDestaque() ? "Sim" : ""));
        colDataPublicacao.setCellValueFactory(
                c -> new SimpleStringProperty(Formatos.data(c.getValue().getDataPublicacao())));

        cmbFiltroSituacao.setItems(FXCollections.observableArrayList(
                TODAS, Noticia.RASCUNHO, Noticia.PUBLICADA, Noticia.ARQUIVADA));
        cmbFiltroSituacao.setValue(TODAS);
        cmbFiltroSituacao.setOnAction(e -> carregarTabela());

        cmbSituacao.setItems(FXCollections.observableArrayList(
                Noticia.RASCUNHO, Noticia.PUBLICADA, Noticia.ARQUIVADA));
        try {
            cmbCategoria.setItems(FXCollections.observableArrayList(categoriaDAO.listar()));
        } catch (SQLException e) {
            mostrarErro("Erro no banco: " + e.getMessage());
        }

        tblNoticias.getSelectionModel().selectedItemProperty()
                .addListener((obs, antiga, nova) -> preencher(nova));
        preencher(null);
        carregarTabela();
    }

    @Override
    public void onNovo() {
        tblNoticias.getSelectionModel().clearSelection();
        preencher(null);
        limparMensagem();
    }

    @Override
    public void onSalvar() {
        Noticia noticia = new Noticia();
        if (selecionada != null) {
            noticia.setId(selecionada.getId());
        }
        noticia.setTitulo(txtTitulo.getText().trim());
        noticia.setCategoria(cmbCategoria.getValue());
        noticia.setSituacao(cmbSituacao.getValue());
        noticia.setDataPublicacao(dpDataPublicacao.getValue());
        noticia.setAutor(txtAutor.getText().trim());
        noticia.setDestaque(chkDestaque.isSelected());
        noticia.setResumo(txtResumo.getText().trim());
        noticia.setTexto(txtTexto.getText().trim());
        noticia.setImagem(imagem);

        if (Noticia.PUBLICADA.equals(noticia.getSituacao()) && noticia.getDataPublicacao() == null) {
            noticia.setDataPublicacao(LocalDate.now());
        }

        try {
            noticia.validar();
            if (noticia.isNova()) {
                noticiaDAO.inserir(noticia);
            } else {
                noticiaDAO.editar(noticia);
            }
            carregarTabela();
            onNovo();
            mostrarSucesso("Notícia salva.");
        } catch (IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        } catch (SQLException e) {
            mostrarErro("Erro no banco: " + e.getMessage());
        }
    }

    @Override
    public void onExcluir() {
        if (selecionada == null) {
            mostrarErro("Selecione uma notícia na tabela.");
            return;
        }
        if (!confirmar("Excluir a notícia " + selecionada.getTitulo() + "?")) {
            return;
        }
        try {
            noticiaDAO.excluir(selecionada.getId());
            carregarTabela();
            onNovo();
            mostrarSucesso("Notícia excluída.");
        } catch (SQLException e) {
            mostrarErro("Erro no banco: " + e.getMessage());
        }
    }

    @FXML
    private void onEscolherImagem() {
        FileChooser seletor = new FileChooser();
        seletor.setTitle("Escolher imagem de capa");
        seletor.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg"));
        File arquivo = seletor.showOpenDialog(imgCapa.getScene().getWindow());
        if (arquivo != null) {
            imagem = arquivo.getAbsolutePath();
            mostrarImagem();
        }
    }

    @FXML
    private void onRemoverImagem() {
        imagem = null;
        mostrarImagem();
    }

    private void preencher(Noticia noticia) {
        selecionada = noticia;
        if (noticia == null) {
            txtTitulo.clear();
            cmbCategoria.setValue(null);
            cmbSituacao.setValue(Noticia.RASCUNHO);
            dpDataPublicacao.setValue(null);
            txtAutor.clear();
            chkDestaque.setSelected(false);
            txtResumo.clear();
            txtTexto.clear();
            imagem = null;
        } else {
            txtTitulo.setText(noticia.getTitulo());
            cmbCategoria.setValue(noticia.getCategoria());
            cmbSituacao.setValue(noticia.getSituacao());
            dpDataPublicacao.setValue(noticia.getDataPublicacao());
            txtAutor.setText(noticia.getAutor());
            chkDestaque.setSelected(noticia.isDestaque());
            txtResumo.setText(noticia.getResumo());
            txtTexto.setText(noticia.getTexto());
            imagem = noticia.getImagem();
        }
        mostrarImagem();
    }

    private void mostrarImagem() {
        Image capa = Formatos.imagem(imagem);
        imgCapa.setImage(capa);
        lblSemImagem.setVisible(capa == null);
        if (imagem == null) {
            lblImagem.setText("Nenhum arquivo selecionado");
        } else {
            lblImagem.setText(new File(imagem).getName());
        }
    }

    private void carregarTabela() {
        String situacao = cmbFiltroSituacao.getValue();
        if (TODAS.equals(situacao)) {
            situacao = null;
        }
        try {
            tblNoticias.setItems(FXCollections.observableArrayList(noticiaDAO.listar(situacao)));
        } catch (SQLException e) {
            mostrarErro("Erro no banco: " + e.getMessage());
        }
    }
}
