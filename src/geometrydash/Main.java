package geometrydash;

import geometrydash.core.GameEngine;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

/**
 * JavaFX entry point. Sets up the window and canvas, creates the
 * {@link GameEngine}, and forwards keyboard/mouse input to it.
 *
 * Controls: SPACE / UP arrow / mouse click to jump, R to restart after dying.
 */
public class Main extends Application {

    private static final double WIDTH = 900;
    private static final double HEIGHT = 500;

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        GameEngine engine = new GameEngine(gc, WIDTH, HEIGHT);

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root, WIDTH, HEIGHT);

        scene.setOnKeyPressed(event -> {
            KeyCode code = event.getCode();
            if (code == KeyCode.SPACE || code == KeyCode.UP) {
                engine.handleJump();
            } else if (code == KeyCode.R) {
                engine.restart();
            }
        });
        scene.setOnMousePressed(event -> engine.handleJump());

        stage.setTitle("Geometry Dash - JavaFX Edition");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        engine.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
