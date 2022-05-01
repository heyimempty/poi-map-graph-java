package ProjetoLP2AED2;



import edu.princeton.cs.algs4.Date;

import java.util.ArrayList;


public class Node {

  private Point point;
  private Date date;
  private ArrayList<User> Users;
  private int id;
  private final ArrayList<Tag> Tags = new ArrayList<>();




  public Date getDate() {
    return date;
  }

  public void setDate(Date date) {
    this.date = date;
  }

  public Point getPoint() {
    return point;
  }

  public void setPoint(Point point) {
    this.point = point;
  }

  public Date getTimestamp() {
    return date;
  }

  public void setTimestamp(Date timestamp) {
    this.date = timestamp;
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