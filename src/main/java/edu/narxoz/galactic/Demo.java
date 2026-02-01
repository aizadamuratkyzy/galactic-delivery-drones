package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.task.DeliveryTask;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;


public class Demo {
    public static void main(String[] args) {
        // Планеталар жасау
        Planet earth = new Planet("Earth", 0, 0, "Oxygen");
        Planet mars = new Planet("Mars", 100, 100, "CO2");

        // Дрондар жасау
        LightDrone light = new LightDrone("L1", 50);
        HeavyDrone heavy = new HeavyDrone("H1", 200);

        // Жүктер жасау
        Cargo smallCargo = new Cargo(40, "Medical Supplies");
        Cargo bigCargo = new Cargo(150, "Medical Supplies");

        // Тапсырмалар жасау
        DeliveryTask task1 = new DeliveryTask(earth, mars, smallCargo);
        DeliveryTask task2 = new DeliveryTask(earth, mars, bigCargo);

        Dispatcher dispatcher = new Dispatcher();

        // Task1: LightDrone үшін (success)
        Result r0 = dispatcher.assignTask(task1, light);
        System.out.println("LightDrone assign smallCargo: " + r0);

        Result r0c = dispatcher.completeTask(task1);
        System.out.println("Completion of task1: " + r0c);

        // Task2: LightDrone үшін (fail, overweight)
        Result r1 = dispatcher.assignTask(task2, light);
        System.out.println("LightDrone assign bigCargo: " + r1);

        // Task2: HeavyDrone үшін (success)
        Result r2 = dispatcher.assignTask(task2, heavy);
        System.out.println("HeavyDrone assign bigCargo: " + r2);

        System.out.println("Estimated time for task2: " + task2.estimateTime() + " min");

        Result r3 = dispatcher.completeTask(task2);
        System.out.println("Completion of task2: " + r3);

        System.out.println("HeavyDrone status: " + heavy.getStatus());
        System.out.println("Task2 state: " + task2.getState());
    }
}

