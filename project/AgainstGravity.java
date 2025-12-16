import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.AnchorPane;

public class AgainstGravity extends Application
{	
	@Override
	public void start(Stage primaryStage) throws Exception {
		FXMLLoader loader = new  FXMLLoader(getClass().getResource("AgainstGravity.fxml"));
		AnchorPane root = loader.load();
		/*
		root.setOnKeyPressed(event -> {
            char pressedKey = event.getCode().toString().charAt(0); // First letter only

            if (pressedKey == 'H') {
                System.out.println("Correct Key! Object pushed up!");
                //velocity = upwardForce; // Apply upward push
                //generateRandomKey(keyLabel); // New random key
            } else {
                System.out.println("Wrong Key!");
            }
        });
		*/
		primaryStage.setTitle("Against Gravity");
		primaryStage.setScene(new Scene(root));
		primaryStage.show();
	}
	public static void main(String[] args){
		launch(args);
	}
}