public class Main {
    public static void main(String[] args) {
        AirConditioner ac = new AirConditioner("Samsung", 22);
        WashingMachine wm = new WashingMachine("LG", 7);

        System.out.println("----- Air Conditioner -----");
        ac.displayBrand();
        ac.turnOn();
        ac.displayStatus();
        ac.turnOff();

        System.out.println();

        System.out.println("----- Washing Machine -----");
        wm.displayBrand();
        wm.turnOn();
        wm.displayStatus();
        wm.turnOff();
    }
}