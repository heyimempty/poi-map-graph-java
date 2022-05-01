package ProjetoLP2AED2;


import edu.princeton.cs.algs4.Date;


public class User {

  private String name;
  private Date birthdate;
  private Logs logs;
  private VehicleTypes vehicle;



  public User(String name, Date birthdate, Logs logs, VehicleTypes vehicle) {
    this.name = name;
    this.birthdate = birthdate;
    this.logs = logs;
    this.vehicle = vehicle;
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

  public VehicleTypes getVehicle() {
    return vehicle;
  }

  public void setVehicle(VehicleTypes vehicle) {
    this.vehicle = vehicle;
  }

}