package ProjetoLP2AED2;



import edu.princeton.cs.algs4.Date;
import edu.princeton.cs.algs4.ST;


public class Node {

  private Point point;
  private Date date;
  private Integer id;
  private final ST<Integer, Tag> Tags = new ST<>();

  public Node(Point point, Date date, Integer id, Tag tag) {
    this.point = point;
    this.date = date;
    this.id = id;
    this.Tags.put(this.Tags.size(),tag);
  }

  public Point getPoint() {
    return point;
  }

  public void setPoint(Point point) {
    this.point = point;
  }

  public Date getDate() {
    return date;
  }

  public void setDate(Date date) {
    this.date = date;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public ST<Integer, Tag> getTags() {
    return Tags;
  }
}