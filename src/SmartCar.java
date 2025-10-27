public class SmartCar {
    private DrivingMode mode;

    public void setMode(DrivingMode mode) {
        this.mode = mode;
    }

    public void performDrive() {
        if (mode == null) {
            System.out.println("Please select a driving mode first!");
        } else {
            mode.drive();
        }
    }
}
