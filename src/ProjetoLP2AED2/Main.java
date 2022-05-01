package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;


public class Main {

    public static void main(String[] args){
        Database db = new Database();
        Point abc = new Point(10,20);
        Date date = new Date(10,20,2001);

        Node node = new Node (abc,date,"Gil",12345);
        Date before = new Date(9,20,2001);
        Date after = new Date(11,20,2001);


        POI poi = new POI(abc,date,"gil",12345,POITypes.Museum);
        POI poi2 = new POI(abc,date,"gil",12345,POITypes.Park);
        POI poi3 = new POI(abc,date,"gil",12345,POITypes.School);
        db.addPOI(poi);
        db.addPOI(poi2);
        db.addPOI(poi3);







    }
}
