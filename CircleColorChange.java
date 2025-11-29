import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class CircleColorChange extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Create a circle
        Circle circle = new Circle(100, 100, 50);
        circle.setFill(Color.WHITE); 

        // Create a pane and add the circle
        Pane pane = new Pane(circle);

        //change color to black
        pane.setOnMousePressed(e -> circle.setFill(Color.BLACK));

        //change color back to white
        pane.setOnMouseReleased(e -> circle.setFill(Color.WHITE));

        // Create the scene and stage
        Scene scene = new Scene(pane, 300, 200);
        primaryStage.setTitle("Circle Color Change");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
