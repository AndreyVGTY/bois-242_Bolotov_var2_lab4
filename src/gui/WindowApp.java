package gui;

import core.DataProcessor;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WindowApp extends Application {

    @Override
    public void start(Stage stage) {
        TextArea inputArea = new TextArea();
        inputArea.setPromptText("Введите числа, каждое на новой строке...");

        Button button = new Button("Обработать");
        ListView<String> listView = new ListView<>();

        button.setOnAction(e -> {
            String text = inputArea.getText();
            String[] input = text.split("\\n");
            String[] result = DataProcessor.processPipeline(input);
            listView.setItems(FXCollections.observableArrayList(result));
        });

        VBox root = new VBox(10, inputArea, button, listView);
        root.setStyle("-fx-padding: 10;");

        stage.setScene(new Scene(root, 400, 500));
        stage.setTitle("Конвейер обработки данных");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}