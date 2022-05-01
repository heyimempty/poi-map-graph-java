package ProjetoLP2AED2;


import edu.princeton.cs.algs4.Date;

public class POI extends Node {

  public POITypes name;


  public POI(Point point, Date date, String user, int id, POITypes name) {
    super(point, date, user, id);
    this.name = name;
  }



  public POITypes getName() {
    return name;
  }

  public void setName(POITypes name) {
    this.name = name;
  }
}