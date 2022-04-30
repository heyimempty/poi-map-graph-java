package ProjetoLP2AED2;


import edu.princeton.cs.algs4.ST;

import java.util.Date;
import java.util.ArrayList;


public class Node {

  private Point point;
  private Date timestamp;
  private String user;
  private int id;
  private final ArrayList<Tag> Tags = new ArrayList<>();



  public Point getPoint() {
    return point;
  }

  public void setPoint(Point point) {
    this.point = point;
  }

  public Date getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Date timestamp) {
    this.timestamp = timestamp;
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
}