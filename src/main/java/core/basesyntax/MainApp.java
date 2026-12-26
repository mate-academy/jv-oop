package core.basesyntax;

import mate.academy.solutions.Bulldozer;
import mate.academy.solutions.Excavator;
import mate.academy.solutions.Machine;
import mate.academy.solutions.Truck;

public class MainApp {
    public static void main(String[] args) {
        Machine[] machines = {
                new Truck(),
                new Bulldozer(),
                new Excavator(),
        };

        for (Machine command : machines) {
            command.doWork();
            command.stopWork();

        }
    }
}
