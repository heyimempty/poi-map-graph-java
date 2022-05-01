package ProjetoLP2AED2;


import edu.princeton.cs.algs4.DirectedEdge;

public abstract class Way extends DirectedEdge {

  private Timestamp time;
  private String user;
  private int id;
  private Node nodeOrg;
  private Node nodeDest;
  private int weight;
  private Tag tag;



  public Way(int v, int w, double weight, Timestamp time, String user, int id, Node nodeOrg, Node nodeDest, int weight1, Tag tag) {
    super(v, w, weight);
    this.time = time;
    this.user = user;
    this.id = id;
    this.nodeOrg = nodeOrg;
    this.nodeDest = nodeDest;
    this.weight = weight1;
    this.tag = tag;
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

  public int getWeight() {
    return weight;
  }

  public void setWeight(int weight) {
    this.weight = weight;
  }

  public Tag getTag() {
    return tag;
  }

  public void setTag(Tag tag) {
    this.tag = tag;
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