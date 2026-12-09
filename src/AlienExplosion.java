import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.media.AudioClip;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.URL;

public class AlienExplosion extends ImageView {
    private Rectangle2D [] viewportRect = new Rectangle2D[5];
    private int imageCounter = 0;
    private boolean isExploding = false;
    private long previous = 0;
    private AudioClip sound;
//****  add more comments to the code if you use it
    public AlienExplosion() {
        try {
            Image image = new Image(new FileInputStream("images/Galaga.png"));
            this.setImage(image);
            this.setVisible(true);
            this.isExploding = true;

            URL soundResource = getClass().getResource("resources/explosion.wav");
            sound = new AudioClip(soundResource.toString());
            sound.play(0.5);
        } catch (FileNotFoundException ex) {
            System.err.println(ex.getMessage());
            System.exit(-1);
        }

        //Set the viewports for the sequence of explosion images
        viewportRect[0] = new Rectangle2D(210, 200, 10, 12);
        viewportRect[1] = new Rectangle2D(234, 200, 15, 15);
        viewportRect[2] = new Rectangle2D(256, 198, 18, 17);
        viewportRect[3] = new Rectangle2D(284, 195, 30, 30);
        viewportRect[4] = new Rectangle2D(320, 191, 34, 34);
        this.setViewport(viewportRect[0]);
        this.setScaleX(2.0);
        this.setScaleY(2.0);
    }

    public void explode(long now) {
        if (now - previous > 100000000) { //controls how long each explosion image is displayed
            imageCounter++;
            if (imageCounter < 5) {
                this.setViewport(viewportRect[imageCounter]);
                previous = now;

            }
            else {
                isExploding = false;
            }

        }

    }

}
