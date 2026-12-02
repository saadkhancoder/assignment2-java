import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.util.HashMap;


// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel {
    // Just a single image, TODO: Generalize
    HashMap<Car, BufferedImage> carImages = new HashMap<>();

    void addCar(Car car) {
        String path = "pics/" + car.getModelName() + ".jpg";
        try {
            BufferedImage image = ImageIO.read(DrawPanel.class.getResourceAsStream(path));
            carImages.put(car, image);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    BufferedImage getCarImage(Car car) {
        return carImages.get(car);

    }

    // Initializes the panel
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Car car : carImages.keySet()){
            BufferedImage image = getCarImage(car);
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            g.drawImage(image,x,y, null);
        }
    }
}
