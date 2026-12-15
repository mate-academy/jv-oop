package core.basesyntax;

public class MainApp {
    public static void main(String[] args) {
        Machine[] constructionMachinery = new Machine[3];

        constructionMachinery[0] = new Truck();
        constructionMachinery[1] = new Bulldozer();
        constructionMachinery[2] = new Excavator();

        for (Machine machine : constructionMachinery) {
            machine.doWork();
            machine.stopWork();
        }
    }

}


