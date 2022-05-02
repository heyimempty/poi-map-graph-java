package ProjetoLP2AED2;


import edu.princeton.cs.algs4.Date;


public class User {

  private String name;
  private Date birthdate;
  private Logs logs;
  private VehicleTypes vehicle;
  private Integer id;


  public User(String name, Date birthdate, Logs logs, VehicleTypes vehicle, Integer id) {
    this.name = name;
    this.birthdate = birthdate;
    this.logs = logs;
    this.vehicle = vehicle;
    this.id = id;
  }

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

  public VehicleTypes getVehicle() {
    return vehicle;
  }

  public void setVehicle(VehicleTypes vehicle) {
    this.vehicle = vehicle;
  }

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