package trab.ufn.museu.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;

public abstract class CadastroController {

    @FXML
    protected Label lblMensagem;

    @FXML
    public abstract void onNovo();

    @FXML
    public abstract void onSalvar();

    @FXML
    public abstract void onExcluir();

    protected void mostrarErro(String mensagem) {
        lblMensagem.getStyleClass().remove("sucesso");
        lblMensagem.getStyleClass().add("erro");
        lblMensagem.setText(mensagem);
    }

    protected void mostrarSucesso(String mensagem) {
        lblMensagem.getStyleClass().remove("erro");
        lblMensagem.getStyleClass().add("sucesso");
        lblMensagem.setText(mensagem);
    }

    protected void limparMensagem() {
        lblMensagem.setText("");
    }

    protected boolean confirmar(String pergunta) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, pergunta, ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText("Confirmação");
        confirm.showAndWait();
        return confirm.getResult() == ButtonType.YES;
    }
}
