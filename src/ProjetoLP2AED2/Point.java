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


    /**
     * Method that calculates distance of x to a certain point
     *
     * @param p Point
     * @return Float Distance
     */
    public float distX(Point p) {
        return (p.x - this.x);//Let it be negative when p.x is behind this.x (this.x goes back p.x)
        //return java.lang.Math.abs(p.x - this.x);
    }

    /**
     * Method that calculates distance of y to a certain point
     *
     * @param p Point
     * @return Float Distance
     */
    public float distY(Point p) {
        return (p.y - y);//Let it be negative when p.y is below this.y (this.y goes down to p.y)
        //return java.lang.Math.abs(p.y-y);
    }

    /**
     * Method that calculates distance of a point to anotherpoint
     *
     * @param p Point
     * @return Float Distance
     */
    public float dist(Point p) {
        float dx = this.distX(p);
        float dy = this.distY(p);
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Method that moves the x coordinate a certain delta
     *
     * @param delta delta
     */
    public void moveX(float delta) {
        this.x += delta;
    }

    /**
     * Method that moves the y coordinate a certain delta
     *
     * @param delta delta
     */
    public void moveY(float delta) {
        this.y += delta;
    }

    /**
     * Method that moves the coordinate a certain delta on x and y
     *
     * @param x delta x
     * @param y delta y
     */
    public void move(float x, float y) {
        this.x += x;
        this.y += y;
    }


    //Getters and Setters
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

    @Override
    public String toString() {
        return "Point{" + "x=" + x + ", y=" + y + '}';
    }
}