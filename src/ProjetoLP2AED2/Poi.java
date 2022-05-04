package ProjetoLP2AED2;

public class Poi extends Node {

  public POITypes name;

  //Constructor

  public Poi(Point point, Integer id, POITypes name) {
    super(point, id);
    this.name = name;
  }

  //Getter and Setter
  public POITypes getName() {
    return name;
  }

  public void setName(POITypes name) {
    this.name = name;
  }
}