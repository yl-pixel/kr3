package ex4;

public class Laptop {

    private Display display;
    private Electronics electronics;
    private Frame frame;

    public Laptop() {}

    public Display getDisplay() {
        return display;
    }

    public void setDisplay(Display display) {
        this.display = display;
    }

    public Electronics getElectronics() {
        return electronics;
    }

    public void setElectronics(Electronics electronics) {
        this.electronics = electronics;
    }

    public Frame getFrame() {
        return frame;
    }

    public void setFrame(Frame frame) {
        this.frame = frame;
    }

    @Override
    public String toString() {
        return "Дисплей: " + display +
                "\nЕлектроніка: " + electronics +
                "\nКорпус: " + frame + "\n";
    }
}
