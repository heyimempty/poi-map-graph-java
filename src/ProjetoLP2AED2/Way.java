package ProjetoLP2AED2;


import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.ST;

public abstract class Way extends DirectedEdge {

  private Timestamp time;
  private String user;
  private int id;
  private Node nodeOrg;
  private Node nodeDest;
  private double weight;
  private final ST<Integer,Tag> Tags = new ST<>();


  public Way(Timestamp time, String user, int id, Node nodeOrg, Node nodeDest, double weight) {
    super(nodeOrg.getId(), nodeDest.getId(), weight);
    this.time = time;
    this.user = user;
    this.id = id;
    this.nodeOrg = nodeOrg;
    this.nodeDest = nodeDest;
    this.weight = weight;
  }






  public ST<Integer, Tag> getTags() {
    return Tags;
  }

  public Node getNodeOrg() {
    return nodeOrg;
  }

  public void setNodeOrg(Node nodeOrg) {
    this.nodeOrg = nodeOrg;
  }

  public Node getNodeDest() {
    return nodeDest;
  }

  public void setNodeDest(Node nodeDest) {
    this.nodeDest = nodeDest;
  }

  public double getWeight() {
    return weight;
  }

  public void setWeight(int weight) {
    this.weight = weight;
  }


  public String getUser() {
    return user;
  }

  public void setUser(String user) {
    this.user = user;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public Timestamp getTime() {
    return time;
  }

  public void setTime(Timestamp time) {
    this.time = time;
  }
}