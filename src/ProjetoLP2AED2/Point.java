package ProjetoLP2AED2;


import java.io.Serializable;

/**
 * This class represents a point in osm which are the two coordinates of a node
 */
public class Point implements Serializable {

  private float latitude;
  private float longitude;

  //Constructor
  public Point(float latitude, float longitude) {
    this.latitude = latitude;
    this.longitude = longitude;
  }

  //Getters and Setters
  public float getLatitude() {
    return latitude;
  }

  public void setLatitude(float latitude) {
    this.latitude = latitude;
  }

  public float getLongitude() {
    return longitude;
  }

  public void setLongitude(float longitude) {
    this.longitude = longitude;
  }

  @Override
  public String toString() {
    return "Point{" +
            "latitude=" + latitude +
            ", longitude=" + longitude +
            '}';
  }
}