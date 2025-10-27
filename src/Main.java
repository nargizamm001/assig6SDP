public class Main {
    public static void main(String[] args) {

        SmartCar car = new SmartCar();

        System.out.println("=== Smart Car Driving Modes ===");

        car.setMode(new EcoMode());
        car.performDrive();

        car.setMode(new SportMode());
        car.performDrive();

        car.setMode(new SnowMode());
        car.performDrive();

        System.out.println("===============================");
    }
}
