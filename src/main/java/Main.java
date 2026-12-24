import com.google.gson.Gson;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
public class Main extends Application {
    private final Path file = Path.of("todos.json");
    private final Gson gson = new Gson();
    @Override
    /* this method is called from the Main thread */
    public void init(){

    }
    @Override
    /* this method is called from the Application thread */
    public void start(Stage stage) throws IOException {
        ListView<String> list = new ListView<String>();
        if (Files.exists(file)) {
            list.getItems().addAll(gson.fromJson(Files.readString(file), String[].class));
        }

        TextField input = new TextField();
        Button button = new Button("delete");
        input.setPromptText("New todo, then Enter");
        var canvas = new Canvas(300, 200);
        var g = canvas.getGraphicsContext2D();

        canvas.setOnMouseEntered(e -> {
            g.fillOval(e.getX() - 5, e.getY() - 5, 10, 10);
        });

        input.setOnAction(e -> {
            if (input.getText().isBlank()) return;
            list.getItems().add(input.getText());
            input.clear();
            try {
                Files.writeString(file, gson.toJson(list.getItems().toArray()));
            } catch (IOException ex) {
                throw new UncheckedIOException(ex);
            }
        });
        button.setOnAction(e->{
            int select = list.getSelectionModel().getSelectedIndex();
            if(select != -1){
                list.getItems().remove(select);
            }
            try {
                Files.writeString(file, gson.toJson(list.getItems().toArray()));
            } catch (IOException ex) {
                throw new UncheckedIOException(ex);
            }
        });
        /* Stage -> Scene -> Layout Manager */
        stage.setScene(new Scene(new VBox(8, input, list, button, canvas), 360, 420));
        stage.setResizable(true);
        stage.setTitle("Todo");
        stage.show();
    }
    @Override
    /* this method is called from the Application thread */
    public void stop(){

    }

    public static void main(String[] args) {
        launch(args);
    }
}
