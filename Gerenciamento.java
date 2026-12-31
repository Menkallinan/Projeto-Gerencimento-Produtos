import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Gerenciamento extends Application{


	public void Start(Stage palco){

		//criação das Labels
		Label lbProduto = new Label("Produto:");
		Label lbQuantidade = new label("Quantidade:");
		Label lbPreco =  new label("Preço:");
		Label lbPreco =  new label("Status:");


		//criação dos campos de Texto
		TextField txProduto = new TextField();
		TextField txQuantidade = new TextField();
		TextField txPreco = new TextField();

		



	}

	public static void main(String[] args){

		lanch(args);
	}
}