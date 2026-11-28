package core.basesyntax;

public class MainApp {
    public static void main(String[] args) {
        Machine truck = new Truck();
        Machine buldldozer = new Bulldozer();
        Machine excavator = new Excavator();
        Machine[] array = new Machine[]{truck, buldldozer, excavator};
        for (Machine arrays : array) {
            arrays.doWork();
            arrays.stopWork();
        }
    }
}
