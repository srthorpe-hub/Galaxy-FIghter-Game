import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class CommandPane extends HBox {
    // Declare the start, pause, and exit buttons
    private Button btnStart;
    private Button btnPause;
    private Button btnExit;

    public CommandPane(BattlePane battlePane) {
        btnStart = new Button("Start");
        btnPause = new Button("Pause");
        btnExit = new Button("Exit");
        //Register listeners with the button.
        btnStart.setOnAction(e -> {
            battlePane.getGameTimer().start();
            battlePane.requestFocus();
        });

        btnPause.setOnAction(e -> {
            battlePane.getGameTimer().stop();
        });

        btnExit.setOnAction(e -> {
            Platform.exit();
        });

        //Add the buttons to the pane
        this.setSpacing(10);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(10));
        this.setStyle("-fx-background-color: BLACK;");
        this.getChildren().addAll(btnStart, btnPause, btnExit);
    }

}
