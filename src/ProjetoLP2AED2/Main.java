package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;

import java.util.ArrayList;


public class Main {

    public static void main(String[] args){
        Database db = new Database();
        Logs logs = new Logs();
        Point abc = new Point(10,20);

        Date start = new Date(9,20,2001);
        Date end = new Date(11,20,2001);
        Date date = new Date(10,20,2001);

        Tag tag = new Tag("addr","joao");
        Poi poi = new Poi(abc,date,12345,tag,POITypes.Museum);
        Poi poi3 = new Poi(abc,date,1234225,tag,POITypes.Museum);
        Poi poi4 = new Poi(abc,date,12322452,tag,POITypes.Museum);
        Poi poi2 = new Poi(abc,date,1234563,tag,POITypes.Park);
        User gil = new User("Gil",date,logs,VehicleTypes.Car,123);
        User joao = new User("joao",date,logs,VehicleTypes.Car,456);
        User teste = new User("teste",date,logs,VehicleTypes.Car,4564);
        User joao22 = new User("joao22",date,logs,VehicleTypes.Car,45655);
        User joao33 = new User("joao33",date,logs,VehicleTypes.Car,4561);
        User joao44 = new User("joao44",date,logs,VehicleTypes.Car,4562);

        db.addPoi(poi2.getId(),poi2);
        db.addPoi(poi3.getId(), poi3);
        db.addPoi(poi4.getId(),poi4);
        db.addPoi(poi.getId(),poi);

        db.addUser(gil.getId(), gil);
        db.addUser(joao.getId(), joao);
        db.addUser(teste.getId(), teste);
        db.addUser(joao22.getId(), joao22);
        db.addUser(joao33.getId(), joao33);
        db.addUser(joao44.getId(), joao44);



        db.addVisitedPoi(gil,poi);
        db.addVisitedPoi(gil,poi2);
        db.addVisitedPoi(gil,poi3);
        db.addVisitedPoi(gil,poi4);

        db.addVisitedPoi(joao,poi);
        db.addVisitedPoi(joao,poi2);
        db.addVisitedPoi(joao,poi3);

        db.addVisitedPoi(joao22,poi2);
        db.addVisitedPoi(joao22,poi);

        db.addVisitedPoi(joao33,poi);

        db.addVisitedPoi(joao44,poi);


        System.out.println("Pois visitados pelo user " + gil.getId() + " foram estes " + db.getVisitedPoiByUser(gil,start,end).size());

        System.out.println("Pois nao visitados pelo user " + gil.getId() + " foram estes " + db.getUnvisitedPoiByUser(gil,start,end).size());

        System.out.println("Este poi " + poi.name + " foi visitado por  " + db.getUsersThatVisitedPoi(poi,start,end).size() + " pessoas");

        System.out.println("Pois nunca visitado entre o periodo " + start + " " + end + " foram " + db.getNonVisitedPois(start,end).size());

        System.out.println("Top5 users foram");

        db.getTop5Users(start,end);




    }
}
