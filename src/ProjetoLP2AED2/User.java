package ProjetoLP2AED2;

import edu.princeton.cs.algs4.BST;
import edu.princeton.cs.algs4.RedBlackBST;
import edu.princeton.cs.algs4.ST;

import java.util.ArrayList;
import java.util.Date;


public abstract class User {

  private String name;
  private Date birthdate;
  private Logs logs;
  private VehicleTypes vehicle;

  private final RedBlackBST<Integer, Timestamp> listTimestamps = new RedBlackBST<>();
  private final BST<Integer, Way> listWays = new BST<>();
  private final BST<Integer, Point> listPoints = new BST<>();
  private final BST<Integer, Node> listNodes = new BST<>();
  private final ST<String, ArrayList<String>> listTags = new ST<>();




  public void addTimestamp(Timestamp timestamp) {
    listTimestamps.put(listTimestamps.size(), timestamp);
  }

  public void addWay(Way way) {
    listWays.put(listWays.size(), way);
  }

  public void addPoint(Point point){
    listPoints.put(listPoints.size(),point);
  }

  public void addNode(Node node) {
    listNodes.put(listNodes.size(), node);
  }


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