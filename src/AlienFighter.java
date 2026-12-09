import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class AlienFighter extends MovingObject{
    private int imageToggle;  //determines which of the two images for a single alien is displayed
    public AlienFighter(int alienType, Pane battlePane) {

        setParentHeight(battlePane.getHeight());
        setParentWidth(battlePane.getPrefWidth());


        viewportRect = new Rectangle2D[2];

        //Depending on the alienType, set the proper viewports for the alien images
        if (alienType == 0) {

        }
        else if (alienType == 1) {

        }
        else if (alienType == 2) {


        }
        this.setScaleX(2.5);
        this.setScaleY(2.5);
        this.setViewport(viewportRect[imageToggle]);
        this.setRotate(180);
        //this.setVisible(false);

        this.setDirection(180);

    }


    @Override
    public void move() {


    }

    public int getImageToggle() {
        return imageToggle;
    }
}
