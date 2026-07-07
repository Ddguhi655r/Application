public class AirConditioner extends Appliance {
    private int temperature;

    public AirConditioner(String brand, int temperature) {
        super(brand);
        this.temperature = temperature;
    }

    @Override
    public void displayStatus() {
        System.out.println("Air Conditioner is set to " + temperature + "°C");
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Air Conditioner starts cooling...");
    }

    @Override
    public void turnOff() {
        super.turnOff();
        System.out.println("Air Conditioner stopped cooling.");
    }
}