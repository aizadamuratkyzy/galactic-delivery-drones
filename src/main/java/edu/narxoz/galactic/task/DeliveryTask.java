package edu.narxoz.galactic.task;

import edu.narxoz.galactic.bodies.CelectialBody;
import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.cargo.Cargo;

public class DeliveryTask {
    private CelectialBody origin;
    private CelectialBody destination;
    private Cargo cargo;
    private TaskState state;
    private Drone assignedDrone; // nullable

    // Конструктор
    public DeliveryTask(CelectialBody origin, CelectialBody destination, Cargo cargo) {
        if (origin == null || destination == null) {
            throw new IllegalArgumentException("Origin and destination cannot be null");
        }
        if (cargo == null) {
            throw new IllegalArgumentException("Cargo cannot be null");
        }

        this.origin = origin;
        this.destination = destination;
        this.cargo = cargo;
        this.state = TaskState.CREATED;
        this.assignedDrone = null;
    }

    // Getters
    public CelectialBody getOrigin() { return origin; }
    public CelectialBody getDestination() { return destination; }
    public Cargo getCargo() { return cargo; }
    public TaskState getState() { return state; }
    public Drone getAssignedDrone() { return assignedDrone; }

    // Package-private setters (Dispatcher ғана қолданады)
    public void setState(TaskState state) { this.state = state; }
    public void setAssignedDrone(Drone drone) { this.assignedDrone = drone; }

    // Estimated time есептеу
    public double estimateTime() {
        if (assignedDrone == null) {
            throw new IllegalStateException("Drone not assigned");
        }
        double speed = assignedDrone.speedKmPerMin();
        if (speed <= 0) {
            throw new IllegalStateException("Drone speed invalid");
        }
        return origin.distanceTo(destination) / speed;
    }

}
