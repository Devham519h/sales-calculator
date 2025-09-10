import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage appStage) throws Exception {
        SalesPane salesPane = new SalesPane();
        Scene scene = new Scene(salesPane,300,300);
        appStage.setScene(scene);
        appStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}