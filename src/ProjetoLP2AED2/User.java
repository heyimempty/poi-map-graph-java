package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;

import java.io.Serializable;

/**
 * This class represents a user in OSM
 */
public class User implements Serializable {

    private String name;
    private Date birthdate;
    private Logs logs;
    private Vehicle vehicle;
    private Integer id;


    //Constructors

    /**
     * User constructor that uses all parameters
     *
     * @param name      Name
     * @param birthdate BirthDate
     * @param logs      logs
     * @param vehicle   Vehicle
     * @param id        Id
     */
    public User(String name, Date birthdate, Logs logs, Vehicle vehicle, Integer id) {
        this.name = name;
        this.birthdate = birthdate;
        this.logs = logs;
        this.vehicle = vehicle;
        this.id = id;
    }

    /**
     * User constructor that uses all parameters but logs
     *
     * @param name      Name
     * @param birthdate BirthDate
     * @param vehicle   Vehicle
     * @param id        Id
     */
    public User(String name, Date birthdate, Vehicle vehicle, Integer id) {
        this.name = name;
        this.birthdate = birthdate;
        this.vehicle = vehicle;
        this.id = id;
    }


    //Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(Date birthdate) {
        this.birthdate = birthdate;
    }

    public Logs getLogs() {
        return logs;
    }

    public void setLogs(Logs logs) {
        this.logs = logs;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    //ToString
    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", birthdate=" + birthdate +
                ", logs=" + logs +
                ", vehicle=" + vehicle +
                ", id=" + id +
                '}';
    }
}