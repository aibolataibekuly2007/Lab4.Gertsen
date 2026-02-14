public class Motorcycle implements IVehicle {
    private String type;
    private int engineVolume;

    public Motorcycle(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public void drive() {
        System.out.println("Riding motorcycle: " + type + " with " + engineVolume + "cc engine");
    }

    @Override
    public void refuel() {
        System.out.println("Refueling motorcycle with " + engineVolume + "cc engine");
    }

    @Override
    public String getInfo() {
        return "Motorcycle [Type: " + type + ", Engine: " + engineVolume + "cc]";
    }
}