import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.image.Image;


public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("home.fxml"));

        Scene scene = new Scene(loader.load(), 500, 600, Color.BEIGE);

        Image icon = new Image(getClass().getResourceAsStream("/images/icon.png"));

        stage.setTitle("القرآن الكريم");
        stage.getIcons().add(icon);
        stage.setScene(scene);
        stage.setWidth(420);
        stage.setHeight(650);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
