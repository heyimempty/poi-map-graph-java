package ProjetoLP2AED2;


import java.io.Serializable;

/**
 * This class represents a vehicle in OSM
 */
public class Vehicle implements Serializable {

    private VehicleTypes type;
    private double weight;

    //Constructor
    public Vehicle(VehicleTypes type, double weight) {
        this.type = type;
        this.weight = weight;
    }

    //Getters and Setters
    public VehicleTypes getType() {
        return type;
    }

    public void setType(VehicleTypes type) {
        this.type = type;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}