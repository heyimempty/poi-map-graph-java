package ProjetoLP2AED2;


/**
 * This class represents a point of interest in OSM
 */
public class Poi extends Node {

    public POITypes name;

    //Constructor

    /**
     * Poi Constructor
     *
     * @param point point
     * @param id    id
     * @param name  PoiType
     */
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

    //Print methods
    @Override
    public String toString() {
        return "Poi={" +
                "name=" + name +
                ", point=" + getPoint() +
                ", id=" + getId() +
                ", dates=" + getVisitHistory().size() +
                ", tags=" + getTags() +
                '}';
    }
}