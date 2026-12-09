import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.media.AudioClip;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URL;

public class FighterCraft extends MovingObject {

    public FighterCraft() {

        setParentHeight(800);
        setParentWidth(700);

        //Read in the sprite sheet and set the viewPort over the fighterCraft image
        try {
            Image image = new Image( new FileInputStream("images/Galaga.png"));
            this.setImage(image);
        }
        catch (FileNotFoundException ex) {
            System.err.println(ex.getMessage());
            System.exit(-1);
        }

        //Rectangle2D viewportRect = new Rectangle2D(251, 436, 54, 64);
        Rectangle2D viewportRect = new Rectangle2D(183, 79, 17, 17);

        //Scale the fighterCraft up 3X
        this.setScaleX(3);
        this.setScaleY(3);
        this.setViewport(viewportRect);
    }

    @Override
    public void move() {
        double newX;
        if (getDirection() == 180) {

        } else {

        }
        // Make sure the new coordinates are not past the left and right boundary

    }




}
