
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ImageLabelDisplay extends Application {
    
    public void start(Stage primaryStage) {
        FlowPane flowPane = new FlowPane();
        
        String[] imageFiles = {"images/image1.png", "images/image2.png", "images/image3.png"};
        String[] labelNames = {"Image 1", "Image 2", "Image 3"};

        for (int i = 0; i < imageFiles.length; i++) {
            Image image = new Image(getClass().getResourceAsStream(imageFiles[i]));
            
            if (image.isError()) {
                System.out.println("Error loading image: " + imageFiles[i]);
                continue;
            }
            
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(100);
            imageView.setPreserveRatio(true);

            Label label = new Label(labelNames[i], imageView);
            label.setFont(Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 20));

            flowPane.getChildren().add(label);
        }

        Scene scene = new Scene(flowPane, 400, 300);
        primaryStage.setTitle("Image Label Display");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


   
