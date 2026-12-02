import java.util.ArrayList;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CarSimulation {
    CarView frame;
    ArrayList<Car> cars;

    private final int delay = 50;
    private Timer timer = new Timer(delay, new TimerListener());

public CarSimulation(CarView frame, ArrayList<Car> cars) {
    this.frame = frame;
    this.cars = cars;

}
    public void startTimer() {
        this.timer.start();
    }

    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {

            for (Car car : cars) {
                car.move();
                int x = (int) Math.round(car.getX());
                int y = (int) Math.round(car.getY());

                int maxX = frame.drawPanel.getWidth() - frame.drawPanel.getCarImage(car).getWidth();
                int maxY = frame.drawPanel.getHeight() - frame.drawPanel.getCarImage(car).getHeight();

                if (x < 0) {
                    car.setX(0);
                    x = 0;
                    car.stopEngine();
                    car.turnLeft();
                    car.turnLeft();
                    car.startEngine();
                } else if (x > maxX) {
                    car.setX(maxX);
                    x = maxX;
                    car.stopEngine();
                    car.turnLeft();
                    car.turnLeft();
                    car.startEngine();
                } else if (y < 0) {
                    car.setY(0);
                    y = 0;
                    car.stopEngine();
                    car.turnLeft();
                    car.turnLeft();
                    car.startEngine();
                } else if (y > maxY) {
                    car.setY(maxY);
                    y = maxY;
                    car.stopEngine();
                    car.turnLeft();
                    car.turnLeft();
                    car.startEngine();
                }

                // repaint() calls the paintComponent method of the panel
                frame.drawPanel.revalidate();
                frame.drawPanel.repaint();
            }

        }
    }
}

