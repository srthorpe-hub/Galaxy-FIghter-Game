import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.Random;

public class StarField {

    private Color [] starColors = {Color.WHITE, Color.WHITE, Color.RED};


    public StarField( Pane cosmos) {

        createStars();
    }

    private void createStars() {

    }


    public void move() {
        for (int i=0; i<stars.length; i++) {

        }
    }

    private class Star extends Rectangle
    {
        private int size = 1;
        public int speed;
        private Color color;

        public Star( int size, int speed, Color color) {

        }


    }
}
