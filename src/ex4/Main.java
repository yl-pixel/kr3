package ex4;

public class Main {
    public static void main(String[] args) {

        final Display sonyDisplay = new Display();
        sonyDisplay.setManufacturer(Manufacturer.SONY);
        sonyDisplay.setResolutionHeight(1080);
        sonyDisplay.setResolutionWidth(1920);

        final Electronics intelElectronics = new Electronics();
        intelElectronics.setManufacturer(Manufacturer.INTEL);
        intelElectronics.setComputingPower(420);

        final Frame samsungFrame = new Frame();
        samsungFrame.setManufacturer(Manufacturer.SAMSUNG);
        samsungFrame.setCompactness(69);

        Laptop myLaptop = new Laptop();
        myLaptop.setDisplay(sonyDisplay);
        myLaptop.setElectronics(intelElectronics);
        myLaptop.setFrame(samsungFrame);

        System.out.print(myLaptop + "\n");

        final Frame toshibaFrame = new Frame();
        toshibaFrame.setManufacturer(Manufacturer.TOSHIBA);
        toshibaFrame.setCompactness(67);

        myLaptop.setFrame(toshibaFrame);

        System.out.print(myLaptop);
    }
}
