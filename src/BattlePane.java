import javafx.animation.AnimationTimer;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.control.Label;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import java.net.URL;
import java.util.ArrayList;

public class BattlePane extends Pane {
//    private FighterCraft fighterCraft;
//    private ArrayList<Missile> missiles = new ArrayList<>();
//
//    private AudioClip sound;
//
    private GameTimer gameTimer;
    private StatusPane statusPane;


    private StarField starField;

    public BattlePane(StatusPane statusPane) {
        this.setStyle("-fx-background-color:BLACK;");
        this.statusPane = statusPane;

        Color[] colors = {Color.WHITE, Color.WHITE, Color.RED};
        starField = new StarField(100, colors, this);

        gameTimer = new GameTimer();

        //Instantiate the fighterCraft, add to this pane and register the handler

        //URL soundResource = getClass().getResource("resources/fire.wav");
        //sound = new AudioClip(soundResource.toString());
        //alienNation = new AlienNation(this);
    }

    GameTimer getGameTimer() {
        return gameTimer;
    }

    public void moveAliens() {
        //alienNation.move();
    }



    public void explodeAlienFighter() {

    }

    public void checkExplosions(long now) {

    }

    private void addMissle() {
        //Instantiate a new missle and set the current location
        //  to the position of top middle of the fighterCraft

        //missiles.add(missile);

    }

    public void moveMissles() {
//        Missile m;
//        for ( int i=0; i<missiles.size();i++) {
//              add code to move each missile one increment
//        }
    }

    public FighterCraft getFighterCraft() {
        return null;
    }

    public StarField getStarField() {
        return starField;
    }

    public void checkCollesions() {
        //Use nested for loops to check to see if any missle has hit any of the aliens
        //If there is a collesion, add an explosion
    }


    public class GameTimer extends AnimationTimer {
        private long previous = 0;


        public void handle( long now ) {

            if (now - previous > 10000000) {
                starField.move();
                previous = now;
            }

           // checkExplosions(now);

           // moveMissles();
           // checkCollesions();


        }
    }

    public class FighterCraftHandler implements EventHandler<KeyEvent> {
        @Override
        public void handle(KeyEvent e) {
            if (null != e.getCode()) switch (e.getCode()) {
                case LEFT:
                   // fighterCraft.setDirection(180);
                    //fighterCraft.move();
                    break;
                //Add the other case options
                default:
                    break;
            }

        }
    }



}
