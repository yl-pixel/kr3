package ex4;

public class Electronics implements Component {
    private Manufacturer manufacturer;
    private int computingPower;

    @Override
    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setComputingPower(int computingPower) {
        this.computingPower = computingPower;
    }

    @Override
    public String toString() {
        return "[Виробник: " + manufacturer +
                ", Швидкість розрахунків: " + computingPower + "]";
    }
}
