package ProjetoLP2AED2;


import edu.princeton.cs.algs4.Date;

public class Poi extends Node {

  public POITypes name;

  //Constructor


  public Poi(Point point, Date date, Integer id, Tag tag, POITypes name) {
    super(point, date, id, tag);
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