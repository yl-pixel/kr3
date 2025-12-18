package ex4;

public class Frame implements Component {
    private Manufacturer manufacturer;
    private int compactness;

    @Override
    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setCompactness(int compactness) {
        this.compactness = compactness;
    }

    @Override
    public String toString() {
        return "[Виробник: " + manufacturer +
                ", Компактність: " + compactness + "]";
    }
}
