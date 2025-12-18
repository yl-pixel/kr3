package ex4;

public class Display implements Component {
    private Manufacturer manufacturer;
    private int resolutionHeight;
    private int resolutionWidth;

    public Display() {}

    @Override
    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setResolutionHeight(int resolutionHeight) {
        this.resolutionHeight = resolutionHeight;
    }

    public void setResolutionWidth(int resolutionWidth) {
        this.resolutionWidth = resolutionWidth;
    }

    @Override
    public String toString() {
        return "[Виробник: " + manufacturer +
                ", Висота екрану: " + resolutionHeight +
                ", Ширина екрану: " + resolutionWidth + "]";
    }
}
