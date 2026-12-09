package trab.ufn.museu.util;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javafx.scene.image.Image;

public class Formatos {

    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String data(LocalDate data) {
        if (data == null) {
            return "";
        }
        return data.format(DATA);
    }

    public static Image imagem(String caminho) {
        if (caminho == null) {
            return null;
        }
        File arquivo = new File(caminho);
        if (!arquivo.exists()) {
            return null;
        }
        return new Image(arquivo.toURI().toString());
    }
}
