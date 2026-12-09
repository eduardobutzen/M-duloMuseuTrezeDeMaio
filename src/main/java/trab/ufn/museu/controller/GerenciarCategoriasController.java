package trab.ufn.museu.controller;

import java.sql.SQLException;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import trab.ufn.museu.dao.CategoriaDAO;
import trab.ufn.museu.model.Categoria;

public class GerenciarCategoriasController extends CadastroController {

    @FXML
    private TableView<Categoria> tblCategorias;
    @FXML
    private TableColumn<Categoria, Number> colId;
    @FXML
    private TableColumn<Categoria, String> colNome;
    @FXML
    private TextField txtNome;

    private final CategoriaDAO dao = new CategoriaDAO();
    private Categoria selecionada;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()));
        colNome.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNome()));
        tblCategorias.getSelectionModel().selectedItemProperty()
                .addListener((obs, antiga, nova) -> preencher(nova));
        carregarTabela();
    }

    @Override
    public void onNovo() {
        tblCategorias.getSelectionModel().clearSelection();
        preencher(null);
        limparMensagem();
    }

    @Override
    public void onSalvar() {
        Categoria categoria = new Categoria();
        if (selecionada != null) {
            categoria.setId(selecionada.getId());
        }
        categoria.setNome(txtNome.getText().trim());
        try {
            categoria.validar();
            if (categoria.isNova()) {
                dao.inserir(categoria);
            } else {
                dao.editar(categoria);
            }
            carregarTabela();
            onNovo();
            mostrarSucesso("Categoria salva.");
        } catch (IllegalArgumentException e) {
            mostrarErro(e.getMessage());
        } catch (SQLException e) {
            mostrarErro("Não foi possível salvar: já existe uma categoria com esse nome.");
        }
    }

    @Override
    public void onExcluir() {
        if (selecionada == null) {
            mostrarErro("Selecione uma categoria na tabela.");
            return;
        }
        if (!confirmar("Excluir a categoria " + selecionada.getNome() + "?")) {
            return;
        }
        try {
            dao.excluir(selecionada.getId());
            carregarTabela();
            onNovo();
            mostrarSucesso("Categoria excluída.");
        } catch (SQLException e) {
            mostrarErro("Não foi possível excluir: existem notícias nessa categoria.");
        }
    }

    private void preencher(Categoria categoria) {
        selecionada = categoria;
        if (categoria == null) {
            txtNome.clear();
        } else {
            txtNome.setText(categoria.getNome());
        }
    }

    private void carregarTabela() {
        try {
            tblCategorias.setItems(FXCollections.observableArrayList(dao.listar()));
        } catch (SQLException e) {
            mostrarErro("Erro no banco: " + e.getMessage());
        }
    }
}
