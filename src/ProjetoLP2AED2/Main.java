package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;




public class Main {

    public static void main(String[] args){


    }









    public static void testGetPoiByUser(){
        Database db = new Database();


        Date visit = new Date (10,20,2015);
        Date a = new Date (9,20,2015);
        Date b = new Date (11,20,2015);
        Point abc = new Point(10,20);

        Logs logs = new Logs();
        Date birthdate = new Date( 11,10,2001);

        User empty = new User("gil",birthdate,logs,VehicleTypes.Car,1);

        Poi poi1 = new Poi(abc,1,POITypes.Museum);
        Poi poi2 = new Poi(abc,2,POITypes.Museum);
        Poi poi3 = new Poi(abc,3,POITypes.Museum);
        Poi poi4 = new Poi(abc,4,POITypes.Museum);
        Poi poi5 = new Poi(abc,5,POITypes.Museum);

        db.addPoi(poi1.getId(),poi1);
        db.addPoi(poi2.getId(),poi2);
        db.addPoi(poi3.getId(),poi3);
        db.addPoi(poi4.getId(),poi4);
        db.addPoi(poi5.getId(),poi5);

        poi1.addVisit(visit,empty);
        poi2.addVisit(visit,empty);
        poi3.addVisit(visit,empty);
        poi4.addVisit(visit,empty);

        db.getVisitedPoiByUser(empty,a,b);




    }

    public static void testGetTop5Users(){
        Database db = new Database();

        Date visit = new Date (10,20,2015);
        Date a = new Date (9,20,2015);
        Date b = new Date (11,20,2015);
        Point abc = new Point(10,20);

        Logs logs = new Logs();
        Date birthdate = new Date( 11,10,2001);

        User empty = new User("gil",birthdate,logs,VehicleTypes.Car,1);
        User joao = new User("joao",birthdate,logs,VehicleTypes.Car,2);
        User miguel = new User("miguel",birthdate,logs,VehicleTypes.Car,3);
        User carlos = new User("carlos",birthdate,logs,VehicleTypes.Car,4);
        User tiago = new User("tiago",birthdate,logs,VehicleTypes.Car,5);

        db.addUser(empty.getId(),empty);
        db.addUser(joao.getId(),joao);
        db.addUser(miguel.getId(),miguel);
        db.addUser(carlos.getId(),carlos);
        db.addUser(tiago.getId(),tiago);

        Poi poi1 = new Poi(abc,1,POITypes.Museum);
        Poi poi2 = new Poi(abc,2,POITypes.Museum);
        Poi poi3 = new Poi(abc,3,POITypes.Museum);
        Poi poi4 = new Poi(abc,4,POITypes.Museum);
        Poi poi5 = new Poi(abc,5,POITypes.Museum);

        db.addPoi(poi1.getId(),poi1);
        db.addPoi(poi2.getId(),poi2);
        db.addPoi(poi3.getId(),poi3);
        db.addPoi(poi4.getId(),poi4);
        db.addPoi(poi5.getId(),poi5);

        poi1.addVisit(visit,empty);
        poi1.addVisit(visit,joao);
        poi1.addVisit(visit,miguel);
        poi1.addVisit(visit,carlos);
        poi1.addVisit(visit,tiago);

        poi2.addVisit(visit,empty);
        poi2.addVisit(visit,joao);
        poi2.addVisit(visit,miguel);
        poi2.addVisit(visit,carlos);

        poi3.addVisit(visit,empty);
        poi3.addVisit(visit,joao);
        poi3.addVisit(visit,miguel);

        poi4.addVisit(visit,empty);
        poi4.addVisit(visit,joao);

        poi5.addVisit(visit,empty);

        db.getTop5Users(a,b);
    }

    public static void testGetTop5Poi(){
        Database db = new Database();

        Date visit = new Date (10,20,2015);
        Date a = new Date (9,20,2015);
        Date b = new Date (11,20,2015);
        Point abc = new Point(10,20);

        Logs logs = new Logs();
        Date birthdate = new Date( 11,10,2001);

        User empty = new User("gil",birthdate,logs,VehicleTypes.Car,1);
        User joao = new User("joao",birthdate,logs,VehicleTypes.Car,2);
        User miguel = new User("miguel",birthdate,logs,VehicleTypes.Car,3);
        User carlos = new User("carlos",birthdate,logs,VehicleTypes.Car,4);
        User tiago = new User("tiago",birthdate,logs,VehicleTypes.Car,5);

        db.addUser(empty.getId(),empty);
        db.addUser(joao.getId(),joao);
        db.addUser(miguel.getId(),miguel);
        db.addUser(carlos.getId(),carlos);
        db.addUser(tiago.getId(),tiago);

        Poi poi1 = new Poi(abc,1,POITypes.Museum);
        Poi poi2 = new Poi(abc,2,POITypes.Museum);
        Poi poi3 = new Poi(abc,3,POITypes.Museum);
        Poi poi4 = new Poi(abc,4,POITypes.Museum);
        Poi poi5 = new Poi(abc,5,POITypes.Museum);

        db.addPoi(poi1.getId(),poi1);
        db.addPoi(poi2.getId(),poi2);
        db.addPoi(poi3.getId(),poi3);
        db.addPoi(poi4.getId(),poi4);
        db.addPoi(poi5.getId(),poi5);

        poi1.addVisit(visit,empty);
        poi1.addVisit(visit,joao);
        poi1.addVisit(visit,miguel);
        poi1.addVisit(visit,carlos);
        poi1.addVisit(visit,tiago);

        poi2.addVisit(visit,empty);
        poi2.addVisit(visit,joao);
        poi2.addVisit(visit,miguel);
        poi2.addVisit(visit,carlos);

        poi3.addVisit(visit,empty);
        poi3.addVisit(visit,joao);
        poi3.addVisit(visit,miguel);

        poi4.addVisit(visit,empty);
        poi4.addVisit(visit,joao);

        poi5.addVisit(visit,empty);

        db.getTop5Poi(a,b);

    }
}
