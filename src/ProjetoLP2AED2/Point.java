package ProjetoLP2AED2;


import java.io.Serializable;

/**
 * This class represents a point in osm which are the two coordinates of a node
 */
public class Point implements Serializable {

  private float x;
  private float y;

  public Point(float x, float y) {
    this.x = x;
    this.y = y;
  }

  public float getX() {
    return this.x;
  }

  public void setX(float x) {
    this.x = x;
  }

  public float getY() {
    return this.y;
  }

  public void setY(float y) {
    this.y = y;
  }

  public float distX(Point p) {
    return (p.x - this.x);//Let it be negative when p.x is behind this.x (this.x goes back p.x)
    //return java.lang.Math.abs(p.x - this.x);
  }

  public float distY(Point p) {
    return (p.y-y);//Let it be negative when p.y is below this.y (this.y goes down to p.y)
    //return java.lang.Math.abs(p.y-y);
  }

  public float dist(Point p) {
    float dx =this.distX(p);
    float dy = this.distY(p);
    return (float) Math.sqrt(dx*dx + dy*dy);
  }

  public void moveX(float delta) {
    this.x += delta;
  }

  public void moveY(float delta) {
    this.y += delta;
  }

  public void move(float x, float y) {
    this.x += x;
    this.y += y;
  }

  public void printPoint() {
    System.out.println("x->" + this.getX() + " y->" + this.y);
  }

  @Override
  public String toString() {
    return "Point{" + "x=" + x + ", y=" + y + '}';
  }
}