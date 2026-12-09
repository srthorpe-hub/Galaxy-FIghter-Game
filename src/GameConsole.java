import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class GameConsole extends BorderPane  {
    //Declare your BattlePane, CommandPane, and StatusPane

    private BattlePane battlePane;
    private CommandPane commandPane;
    private StatusPane statusPane;


    public GameConsole() {
        this.setStyle("-fx-background-color: BLACK;");
        //instantiate statusPane
        statusPane = new StatusPane();

        //instantiate battlePane and set the preferred size to 700x800
        battlePane = new BattlePane(statusPane);
        battlePane.setPrefSize(700, 800);

        //instantiate the commandPane
        commandPane = new CommandPane(battlePane);

        //add the panes to the corrct zones.
        this.setTop(statusPane);
        this.setCenter(battlePane);
        this.setBottom(commandPane);

    }

}
