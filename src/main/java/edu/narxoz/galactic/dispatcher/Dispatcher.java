package edu.narxoz.galactic.dispatcher;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.DroneStatus;
import edu.narxoz.galactic.task.DeliveryTask;
import edu.narxoz.galactic.task.TaskState;

public class Dispatcher {
    // Task assign логикасы
    public Result assignTask(DeliveryTask task, Drone drone) {
        if (task == null || drone == null) {
            return new Result(false, "Task or drone is null");
        }

        if (drone.getStatus() != DroneStatus.IDLE) {
            return new Result(false, "Drone is not IDLE");
        }

        if (task.getCargo().getWeightKg() > drone.getMaxPayloadKg()) {
            return new Result(false, "Cargo weight exceeds drone max payload");
        }

        if (task.getState() != TaskState.CREATED) {
            return new Result(false, "Task is not in CREATED state");
        }

        // Барлығы дұрыс → task assign
        task.setAssignedDrone(drone);        // package-private
        task.setState(TaskState.ASSIGNED);   // package-private
        drone.setStatus(DroneStatus.IN_FLIGHT); // protected setter
        return new Result(true, "");
    }

    // Task complete логикасы
    public Result completeTask(DeliveryTask task) {
        if (task == null) {
            return new Result(false, "Task is null");
        }

        if (task.getState() != TaskState.ASSIGNED) {
            return new Result(false, "Task is not ASSIGNED");
        }

        Drone drone = task.getAssignedDrone();
        if (drone == null) {
            return new Result(false, "No drone assigned to task");
        }

        if (drone.getStatus() != DroneStatus.IN_FLIGHT) {
            return new Result(false, "Drone is not in flight");
        }

        // Барлығы дұрыс → task complete
        task.setState(TaskState.DONE);      // package-private
        drone.setStatus(DroneStatus.IDLE);   // protected setter
        return new Result(true, "");
    }

}
