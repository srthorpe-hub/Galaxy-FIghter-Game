import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.geometry.Pos;

public class StatusPane extends HBox {
    //Declare Text objects to display the number of lives, score, and level

    //Declare integer properties for lives, score, and level

    private int lives = 3;
    private int score = 0;
    private int level = 1;

    private Label lblLives;
    private Label lblScore;
    private Label lblLevel;


    public StatusPane() {
        //Instantiate Text or Label objects and add them to this pane.

        this.setSpacing(60);
        this.setAlignment(Pos.CENTER);
        this.setPrefHeight(30);

        lblLives = new Label("Lives: " + lives);
        lblScore = new Label("Score: " + score);
        lblLevel = new Label("Level: " + level);

        String style = "-fx-text-fill: BLUE; -fx-font-size: 16px; -fx-font-weight: bold;";

        lblLives.setStyle(style);
        lblScore.setStyle(style);
        lblLevel.setStyle(style);

        this.getChildren().addAll(lblLives, lblScore, lblLevel);
    }

    public int incrementLevel( ) {
        level++;
        lblLevel.setText("Level: " + level);
        return level;
    }

    public void incrementScore( int points ) {
        score += points;
        lblScore.setText("Score: " + score);
    }


    public int incrementLives() {
        lives++;
        lblLives.setText("Lives: " + lives);
        return lives;

    }



}
