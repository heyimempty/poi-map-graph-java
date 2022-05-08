package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;


/**
 * This is the ClientTests class to implement all the required testrs
 */
public class ClientTests {

    public static void main(String[] args) {

        //1231333
        testGetWaysThatHaveTag();

    }


    public static void testGetVisitedPoiByUser() {
        Database db = new Database();

        Date visit = new Date(10, 20, 2015);
        Date a = new Date(9, 20, 2015);
        Date b = new Date(11, 20, 2015);
        Point abc = new Point(10, 20);

        Logs logs = new Logs();
        Date birthdate = new Date(11, 10, 2001);
        Vehicle car = new Vehicle(VehicleTypes.Car, 100);

        User empty = new User("gil", birthdate, logs, car, 1);
        db.addUser(empty.getId(), empty);

        Poi poi1 = new Poi(abc, 1, POITypes.Museum);
        Poi poi2 = new Poi(abc, 2, POITypes.Museum);
        Poi poi3 = new Poi(abc, 3, POITypes.Museum);
        Poi poi4 = new Poi(abc, 4, POITypes.Museum);
        Poi poi5 = new Poi(abc, 5, POITypes.Museum);

        db.addPoi(poi1.getId(), poi1);
        db.addPoi(poi2.getId(), poi2);
        db.addPoi(poi3.getId(), poi3);
        db.addPoi(poi4.getId(), poi4);
        db.addPoi(poi5.getId(), poi5);

        poi1.addVisit(visit, empty);
        poi2.addVisit(visit, empty);
        poi3.addVisit(visit, empty);
        poi4.addVisit(visit, empty);

        System.out.println(db.getVisitedPoiByUser(empty, a, b).toString());
    }

    public static void testGetNonVisitedPoiByUser() {
        Database db = new Database();

        Date visit = new Date(10, 20, 2015);
        Date a = new Date(9, 20, 2015);
        Date b = new Date(11, 20, 2015);
        Point abc = new Point(10, 20);

        Logs logs = new Logs();
        Date birthdate = new Date(11, 10, 2001);
        Vehicle car = new Vehicle(VehicleTypes.Car, 100);

        User empty = new User("gil", birthdate, logs, car, 1);
        db.addUser(empty.getId(), empty);

        Poi poi1 = new Poi(abc, 1, POITypes.Museum);
        Poi poi2 = new Poi(abc, 2, POITypes.Museum);
        Poi poi3 = new Poi(abc, 3, POITypes.Museum);
        Poi poi4 = new Poi(abc, 4, POITypes.Museum);
        Poi poi5 = new Poi(abc, 5, POITypes.Museum);

        db.addPoi(poi1.getId(), poi1);
        db.addPoi(poi2.getId(), poi2);
        db.addPoi(poi3.getId(), poi3);
        db.addPoi(poi4.getId(), poi4);
        db.addPoi(poi5.getId(), poi5);

        poi1.addVisit(visit, empty);
        poi2.addVisit(visit, empty);

        System.out.println(db.getNonVisitedPoiByUser(empty, a, b).toString());

    }

    public static void testGetUsersThatVisitedPoi() {
        Database db = new Database();

        Date visit = new Date(10, 20, 2015);
        Date a = new Date(9, 20, 2015);
        Date b = new Date(11, 20, 2015);
        Point abc = new Point(10, 20);

        Logs logs = new Logs();
        Date birthdate = new Date(11, 10, 2001);
        Vehicle car = new Vehicle(VehicleTypes.Car, 100);

        User empty = new User("gil", birthdate, logs, car, 1);
        User joao = new User("joao", birthdate, logs, car, 2);
        db.addUser(empty.getId(), empty);
        db.addUser(joao.getId(), joao);

        Poi poi1 = new Poi(abc, 1, POITypes.Museum);
        db.addPoi(poi1.getId(), poi1);

        poi1.addVisit(visit, empty);
        poi1.addVisit(visit, joao);

        System.out.print(db.getUsersThatVisitedPoi(poi1, a, b).toString());

    }

    public static void testGetNonVisitedPoi() {

        Database db = new Database();

        Date a = new Date(9, 20, 2015);
        Date b = new Date(11, 20, 2015);
        Point abc = new Point(10, 20);
        Date visit = new Date(5, 10, 2001);

        Logs logs = new Logs();
        Date birthdate = new Date(11, 10, 2001);
        Vehicle car = new Vehicle(VehicleTypes.Car, 100);
        User empty = new User("gil", birthdate, logs, car, 1);
        db.addUser(empty.getId(), empty);

        Poi poi1 = new Poi(abc, 1, POITypes.Museum);
        Poi poi2 = new Poi(abc, 2, POITypes.Museum);
        Poi poi3 = new Poi(abc, 3, POITypes.Museum);
        Poi poi4 = new Poi(abc, 4, POITypes.Museum);
        Poi poi5 = new Poi(abc, 5, POITypes.Museum);

        db.addPoi(poi1.getId(), poi1);
        db.addPoi(poi2.getId(), poi2);
        db.addPoi(poi3.getId(), poi3);
        db.addPoi(poi4.getId(), poi4);
        db.addPoi(poi5.getId(), poi5);

        poi1.addVisit(visit, empty);
        System.out.print(db.getNonVisitedPois(a, b).toString());
    }

    public static void testGetTop5Users() {
        Database db = new Database();

        Date visit = new Date(10, 20, 2015);
        Date a = new Date(9, 20, 2015);
        Date b = new Date(11, 20, 2015);
        Point abc = new Point(10, 20);

        Logs logs = new Logs();
        Date birthdate = new Date(11, 10, 2001);
        Vehicle car = new Vehicle(VehicleTypes.Car, 100);

        User empty = new User("gil", birthdate, logs, car, 1);
        User joao = new User("joao", birthdate, logs, car, 2);
        User miguel = new User("miguel", birthdate, logs, car, 3);
        User carlos = new User("carlos", birthdate, logs, car, 4);
        User tiago = new User("tiago", birthdate, logs, car, 5);

        db.addUser(empty.getId(), empty);
        db.addUser(joao.getId(), joao);
        db.addUser(miguel.getId(), miguel);
        db.addUser(carlos.getId(), carlos);
        db.addUser(tiago.getId(), tiago);

        Poi poi1 = new Poi(abc, 1, POITypes.Museum);
        Poi poi2 = new Poi(abc, 2, POITypes.Museum);
        Poi poi3 = new Poi(abc, 3, POITypes.Museum);
        Poi poi4 = new Poi(abc, 4, POITypes.Museum);
        Poi poi5 = new Poi(abc, 5, POITypes.Museum);

        db.addPoi(poi1.getId(), poi1);
        db.addPoi(poi2.getId(), poi2);
        db.addPoi(poi3.getId(), poi3);
        db.addPoi(poi4.getId(), poi4);
        db.addPoi(poi5.getId(), poi5);

        poi1.addVisit(visit, empty);
        poi1.addVisit(visit, joao);
        poi1.addVisit(visit, miguel);
        poi1.addVisit(visit, carlos);
        poi1.addVisit(visit, tiago);

        poi2.addVisit(visit, empty);
        poi2.addVisit(visit, joao);
        poi2.addVisit(visit, miguel);
        poi2.addVisit(visit, carlos);

        poi3.addVisit(visit, empty);
        poi3.addVisit(visit, joao);
        poi3.addVisit(visit, miguel);

        poi4.addVisit(visit, empty);
        poi4.addVisit(visit, joao);

        poi5.addVisit(visit, empty);

        System.out.print(db.getTop5Users(a, b).toString());
    }

    public static void testGetTop5Poi() {
        Database db = new Database();

        Date visit = new Date(10, 20, 2015);
        Date a = new Date(9, 20, 2015);
        Date b = new Date(11, 20, 2015);
        Point abc = new Point(10, 20);

        Logs logs = new Logs();
        Date birthdate = new Date(11, 10, 2001);

        Vehicle car = new Vehicle(VehicleTypes.Car, 100);

        User empty = new User("gil", birthdate, logs, car, 1);
        User joao = new User("joao", birthdate, logs, car, 2);
        User miguel = new User("miguel", birthdate, logs, car, 3);
        User carlos = new User("carlos", birthdate, logs, car, 4);
        User tiago = new User("tiago", birthdate, logs, car, 5);

        db.addUser(empty.getId(), empty);
        db.addUser(joao.getId(), joao);
        db.addUser(miguel.getId(), miguel);
        db.addUser(carlos.getId(), carlos);
        db.addUser(tiago.getId(), tiago);

        Poi poi1 = new Poi(abc, 1, POITypes.Museum);
        Poi poi2 = new Poi(abc, 2, POITypes.Museum);
        Poi poi3 = new Poi(abc, 3, POITypes.Museum);
        Poi poi4 = new Poi(abc, 4, POITypes.Museum);
        Poi poi5 = new Poi(abc, 5, POITypes.Museum);

        db.addPoi(poi1.getId(), poi1);
        db.addPoi(poi2.getId(), poi2);
        db.addPoi(poi3.getId(), poi3);
        db.addPoi(poi4.getId(), poi4);
        db.addPoi(poi5.getId(), poi5);

        poi1.addVisit(visit, empty);
        poi1.addVisit(visit, joao);
        poi1.addVisit(visit, miguel);
        poi1.addVisit(visit, carlos);
        poi1.addVisit(visit, tiago);

        poi2.addVisit(visit, empty);
        poi2.addVisit(visit, joao);
        poi2.addVisit(visit, miguel);
        poi2.addVisit(visit, carlos);

        poi3.addVisit(visit, empty);
        poi3.addVisit(visit, joao);
        poi3.addVisit(visit, miguel);

        poi4.addVisit(visit, empty);
        poi4.addVisit(visit, joao);

        poi5.addVisit(visit, empty);

        System.out.print(db.getTop5Poi(a, b).toString());
    }

    public static void testGetNodesThatHaveTag() {
        Database db = new Database();

        Point abc = new Point(10, 20);

        Logs logs = new Logs();
        Date birthdate = new Date(11, 10, 2001);

        Vehicle car = new Vehicle(VehicleTypes.Car, 100);

        User empty = new User("gil", birthdate, logs, car, 1);

        db.addUser(empty.getId(), empty);

        Node node11 = new Node(abc, 1);
        Node node112 = new Node(abc, 3);

        Tag test = new Tag("Estrada","Singular");
        Tag test1 = new Tag("Estrada","Singular2");

        node11.addTag(test);
        node11.addTag(test1);
        node112.addTag(test);
        db.addNode(node112.getId(), node112);
        db.addNode(node11.getId(),node11);




        System.out.print(db.getNodesThatHaveTag(test1).toString());
    }


    public static void testGetWaysThatHaveTag() {
        Database db = new Database();

        Point abc = new Point(10, 20);
        Logs logs = new Logs();
        Date birthdate = new Date(11, 10, 2001);

        Vehicle car = new Vehicle(VehicleTypes.Car, 100);

        User empty = new User("gil", birthdate, logs, car, 1);

        db.addUser(empty.getId(), empty);

        Node node11 = new Node(abc, 1);
        Node node112 = new Node(abc, 3);

        Tag test = new Tag("Estrada","Singular");
        Tag test1 = new Tag("Estrada","Singular2");

        Way way1 = new Way(1,node11,node112,100.0);
        way1.addTag(test);

        db.addWay(way1.getId(), way1);

        System.out.print(db.getWaysThatHaveTag(test).toString());
    }
}
