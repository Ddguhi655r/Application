public class WashingMachine extends Appliance {
    private int loadWeight;

    public WashingMachine(String brand, int loadWeight) {
        super(brand);
        this.loadWeight = loadWeight;
    }

    @Override
    public void displayStatus() {
        System.out.println("Washing Machine has load capacity: " + loadWeight + " kg");
    }

    @Override
    public void turnOn() {
        super.turnOn();
        System.out.println("Washing Machine starts washing cycle...");
    }

    @Override
    public void turnOff() {
        super.turnOff();
        System.out.println("Washing Machine finished washing.");
    }
}