import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class SmileyFace extends Application {
    @Override
    public void start(Stage primaryStage) {
        Canvas canvas = new Canvas(400, 400);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        drawSmileyFace(gc);

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root, 400, 400);
        primaryStage.setTitle("Smiley Face");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void drawSmileyFace(GraphicsContext gc) {
        gc.setFill(Color.YELLOW);
        gc.fillOval(100, 50, 200, 200);

        gc.setFill(Color.BLACK);
        gc.fillOval(150, 100, 20, 20);

        gc.fillOval(230, 100, 20, 20);

        gc.setStroke(Color.BLACK);
        gc.setLineWidth(5);
        gc.strokeArc(150, 150, 100, 60, 180, 180, null);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

