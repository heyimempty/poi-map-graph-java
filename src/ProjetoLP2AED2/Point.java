package ProjetoLP2AED2;

public class Point {

  private float latitude;
  private float longitude;
  private Integer id;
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