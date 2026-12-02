import  javax.swing.JSpinner;

public class CarEventHandler {
    CarView view;
    CarController controller;

    public CarEventHandler (CarView view , CarController controller){
        this.view = view;
        this.controller = controller;
    }
    void registerEvents(){
        view.gasSpinner.addChangeListener(e -> {
            view.gasAmount = (int) ((JSpinner)e.getSource()).getValue();
        });
        view.gasButton.addActionListener(e -> {
            controller.gas(view.gasAmount);
        });
        view.brakeButton.addActionListener(e -> {
            controller.brake(view.gasAmount);
        });
        view.startButton.addActionListener(e -> {
            controller.startEngine();
        });
        view.stopButton.addActionListener(e -> {
            controller.stopEngine();
        });
        view.leftButton.addActionListener(e -> {
            controller.turnLeft();
        })
        ;view.rightButton.addActionListener(e -> {
            controller.turnRight();
        });
        view.turboOnButton.addActionListener(e -> {
            controller.turboOn();
        });
        view.turboOffButton.addActionListener(e -> {
            controller.turboOff();
        });

    }

}
