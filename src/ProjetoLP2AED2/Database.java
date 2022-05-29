package ProjetoLP2AED2;

import edu.princeton.cs.algs4.*;

import java.io.*;
import java.util.ArrayList;

/**
 * This is the database class which keeps all the data stored in one class
 */
public class Database implements Serializable {

    //Singleton class
    private static Database instance = new Database();

    private final LinearProbingHashST<Integer, Point> listPoints = new LinearProbingHashST<>();
    private final RedBlackBST<Date, Integer> listTimestamps = new RedBlackBST<>();
    private final LinearProbingHashST<Integer, Node> listNodes = new LinearProbingHashST<>();
    private final LinearProbingHashST<Integer, Way> listWays = new LinearProbingHashST<>();
    private final LinearProbingHashST<Integer, User> listUsers = new LinearProbingHashST<>();
    private final LinearProbingHashST<String, ArrayList<String>> supportedTagsByNodes = new LinearProbingHashST<>();
    private final LinearProbingHashST<String, ArrayList<String>> supportedTagsByWays = new LinearProbingHashST<>();


    //Constructor

    /**
     * Database Constructor
     */
    private Database() {
    }


    //Helpful Methods


    /**
     * Method to calculate the weight between two nodes
     *
     * @param a Node origin
     * @param b Node destiny
     * @return Double weight
     */
    public double getWeight(Node a, Node b) {

        double lon1 = Math.toRadians(a.getPoint().getX());
        double lon2 = Math.toRadians(b.getPoint().getX());
        double lat1 = Math.toRadians(a.getPoint().getY());
        double lat2 = Math.toRadians(b.getPoint().getY());
        double dlon = lon2 - lon1;
        double dlat = lat2 - lat1;

        double abc = Math.pow(Math.sin(dlat / 2), 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.pow(Math.sin(dlon / 2), 2);

        double c = 2 * Math.asin(Math.sqrt(abc));

        double r = 6371;
        return c * r * 1000;

    }

    /**
     * Method to get a Node id by its index value
     *
     * @param index Index
     * @return Node id
     */
    public Integer getNodeIdbyIndex(Integer index) {
        for (Integer key : listNodes.keys()) {
            if (listNodes.get(key).getIndex() == index) {
                return key;
            }
        }
        return null;
    }

    public Integer getWayIdbyEdge(Integer v, Integer w) {
        for (Integer key : listWays.keys()) {
            if (listWays.get(key).getNodeOrg().getIndex() == v && listWays.get(key).getNodeDest().getIndex() == w) {
                return key;
            }
        }
        return null;
    }


    //Search Methods

    /**
     * This class gets the visited points of interest by a user in a given period
     *
     * @param user   user
     * @param start  start of the period
     * @param finish end of the period
     * @return ArrayList that contains all the points of interest
     */
    public ArrayList<Poi> getVisitedPoiByUser(User user, Date start, Date finish) {
        ArrayList<Poi> VisitedPoiByUser = new ArrayList<>();
        for (Integer poiID : listNodes.keys()) {
            if (listNodes.get(poiID) instanceof Poi && listNodes.get(poiID).getVisitHistory().contains(user.getId()) && (start.isBefore(listNodes.get(poiID).getVisitHistory().get(user.getId())) || finish.isAfter(listNodes.get(poiID).getVisitHistory().get(user.getId())))) {
                VisitedPoiByUser.add((Poi) listNodes.get(poiID));
            }
        }
        return VisitedPoiByUser;
    }

    /**
     * This class gets the non visited points of interest by a user in a given period
     *
     * @param user   user
     * @param start  start of the period
     * @param finish end of the period
     * @return ArrayList that contains all the points of interest
     */
    public ArrayList<Poi> getNonVisitedPoiByUser(User user, Date start, Date finish) {
        ArrayList<Poi> NonVisitedPoiByUser = new ArrayList<>();
        for (Integer poiID : listNodes.keys()) {
            if (!listNodes.get(poiID).getVisitHistory().contains(user.getId()) && listNodes.get(poiID) instanceof Poi) {
                NonVisitedPoiByUser.add((Poi) listNodes.get(poiID));
            } else if (listNodes.get(poiID) instanceof Poi && listNodes.get(poiID).getVisitHistory().contains(user.getId()) && (start.isAfter(listNodes.get(poiID).getVisitHistory().get(user.getId())) || finish.isBefore(listNodes.get(poiID).getVisitHistory().get(user.getId())))) {
                NonVisitedPoiByUser.add((Poi) listNodes.get(poiID));
            }
        }
        return NonVisitedPoiByUser;
    }

    /**
     * This class gets the users that visited a certain point of interest in a given period
     *
     * @param poi    point of interest
     * @param start  start of the period
     * @param finish end of the period
     * @return ArrayList that contains all the users
     */
    public ArrayList<User> getUsersThatVisitedPoi(Poi poi, Date start, Date finish) {
        ArrayList<User> UsersThatVisitedPoi = new ArrayList<>();
        for (Integer userID : poi.getVisitHistory().keys()) {
            if (start.isBefore(poi.getVisitHistory().get(userID)) || finish.isAfter(poi.getVisitHistory().get(userID))) {
                UsersThatVisitedPoi.add(listUsers.get(userID));
            }
        }
        return UsersThatVisitedPoi;
    }

    /**
     * This class gets the non visited points of interest in a given period
     *
     * @param start  start of the period
     * @param finish end of the period
     * @return ArrayList that contains all the points of interest
     */
    public ArrayList<Poi> getNonVisitedPois(Date start, Date finish) {
        ArrayList<Poi> NonVisitedPois = new ArrayList<>();
        for (Integer poiID : listNodes.keys()) {
            if (listNodes.get(poiID).getVisitHistory().size() == 0 && listNodes.get(poiID) instanceof Poi) {
                NonVisitedPois.add((Poi) listNodes.get(poiID));
            } else {
                for (Integer userId : listNodes.get(poiID).getVisitHistory().keys()) {
                    if (listNodes.get(poiID) instanceof Poi && (start.isAfter(listNodes.get(poiID).getVisitHistory().get(userId)) || finish.isBefore(listNodes.get(poiID).getVisitHistory().get(userId)))) {
                        NonVisitedPois.add((Poi) listNodes.get(poiID));
                    }
                }
            }
        }
        return NonVisitedPois;
    }

    /**
     * This class gets the Top5 Users that visited the most points of interest in a given period
     *
     * @param start  start of the period
     * @param finish end of the period
     * @return ArrayList that contains all the users
     */
    public ArrayList<User> getTop5Users(Date start, Date finish) {
        ArrayList<User> Top5Users = new ArrayList<>();
        BST<Integer, Integer> UserVisits = new BST<>();
        Integer max, keyaux;
        for (Integer userID : listUsers.keys()) {
            UserVisits.put(userID, getVisitedPoiByUser(listUsers.get(userID), start, finish).size());
        }
        for (int i = 0; i < 5; i++) {
            max = 0;
            keyaux = 0;
            for (Integer userID : UserVisits.keys()) {
                if (UserVisits.get(userID) > max) {
                    max = UserVisits.get(userID);
                    keyaux = userID;
                }
            }
            Top5Users.add(listUsers.get(keyaux));
            UserVisits.delete(keyaux);
        }
        return Top5Users;
    }

    /**
     * This class gets the Top5 points of interest that were most visited
     *
     * @param start  start of the period
     * @param finish end of the period
     * @return ArrayList that contains all the points of interest
     */
    public ArrayList<Poi> getTop5Poi(Date start, Date finish) {
        ArrayList<Poi> Top5Poi = new ArrayList<>();
        BST<Integer, Integer> PoiVisits = new BST<>();
        Integer max, keyaux, aux;
        for (Integer poiID : listNodes.keys()) {
            aux = 0;
            for (Integer userID : listNodes.get(poiID).getVisitHistory().keys()) {
                if (listNodes.get(poiID) instanceof Poi && start.isBefore(listNodes.get(poiID).getVisitHistory().get(userID)) && finish.isAfter(listNodes.get(poiID).getVisitHistory().get(userID))) {
                    PoiVisits.put(poiID, ++aux);
                }
            }
        }
        for (int i = 0; i < 5; i++) {
            max = 0;
            keyaux = 0;
            for (Integer poiID : PoiVisits.keys()) {
                if (PoiVisits.get(poiID) > max) {
                    max = PoiVisits.get(poiID);
                    keyaux = poiID;
                }
            }
            Top5Poi.add((Poi) listNodes.get(keyaux));
            PoiVisits.delete(keyaux);
        }
        return Top5Poi;
    }

    /**
     * This class gets all the nodes that have a certain tag on them
     *
     * @param tag tag
     * @return ArrayList that contains all the nodes
     */
    public ArrayList<Node> getNodesThatHaveTag(Tag tag) {
        ArrayList<Node> NodesThatHaveTag = new ArrayList<>();
        for (Integer nodeID : listNodes.keys()) {
            if (listNodes.get(nodeID).getTags().get(tag.getKey()).contains(tag.getValue())) {
                NodesThatHaveTag.add(listNodes.get(nodeID));
            }
        }
        return NodesThatHaveTag;
    }

    /**
     * This class gets all the nodes that have a certain tag on them
     *
     * @param tag tag
     * @return ArrayList that contains all the nodes
     */
    public ArrayList<Way> getWaysThatHaveTag(Tag tag) {
        ArrayList<Way> WaysThatHaveTag = new ArrayList<>();
        for (Integer wayID : listWays.keys()) {
            if (listWays.get(wayID).getTags().get(tag.getKey()).contains(tag.getValue())) {
                WaysThatHaveTag.add(listWays.get(wayID));
            }
        }
        return WaysThatHaveTag;
    }


    /**
     * Method that gets the closest five traffic lights to a point
     *
     * @param point The point
     * @return List of Pois
     */
    public ArrayList<Poi> getClosestTrafficLight(Point point) {
        ArrayList<Poi> ClosestTrafficLight = new ArrayList<>();
        ArrayList<Poi> Top5Poi = new ArrayList<>();
        Tag aux = new Tag("highway", "traffic_signals");
        Poi max;
        float distance;
        for (Integer node : listNodes.keys()) {
            if (listNodes.get(node) instanceof Poi) {
                if ((listNodes.get(node)).getTags().contains(aux.getKey())) {
                    Top5Poi.add((Poi) listNodes.get(node));
                }
            }
        }
        for (int i = 0; i < 5; i++) {
            max = null;
            distance = 0;
            for (Poi poi : Top5Poi) {
                if (poi.getPoint().dist(point) < distance) {
                    max = poi;
                    distance = poi.getPoint().dist(point);
                }
            }
            ClosestTrafficLight.add(max);
            Top5Poi.remove(max);
        }
        return Top5Poi;
    }


    //Add to database

    /**
     * This class adds a point to the list of points
     *
     * @param point point
     */
    public void addPoint(Point point) {
        this.listPoints.put(this.listPoints.size(), point);
    }

    /**
     * This class adds a timestamp to the list of timestamps
     *
     * @param value key
     * @param date  date
     */
    public void addTimestamp(Integer value, Date date) {
        this.listTimestamps.put(date, value);
    }

    /**
     * This class adds a node to the list of node
     *
     * @param id   node id
     * @param node node
     */
    public void addNode(Integer id, Node node) {
        this.listNodes.put(id, node);
    }

    /**
     * This class adds a way to the list of ways
     *
     * @param id  way id
     * @param way way
     */
    public void addWay(Integer id, Way way) {
        this.listWays.put(id, way);
    }

    /**
     * This class adds a user to the list of users
     *
     * @param id   user id
     * @param user user
     */
    public void addUser(Integer id, User user) {
        this.listUsers.put(id, user);
    }

    /**
     * This class adds a tag to the list of supported tags by nodes
     *
     * @param tag tag
     */
    public void addSupportedTagsByNodes(Tag tag) {
        if (this.supportedTagsByNodes.get(tag.getKey()) == null) {
            this.supportedTagsByNodes.put(tag.getKey(), new ArrayList<>());
        }
        this.supportedTagsByNodes.get(tag.getKey()).add(tag.getValue());
    }

    /**
     * This class adds a tag to the list of supported tags by ways
     *
     * @param tag tag
     */
    public void addSupportedTagsByWays(Tag tag) {
        if (this.supportedTagsByWays.get(tag.getKey()) == null) {
            this.supportedTagsByWays.put(tag.getKey(), new ArrayList<>());
        }
        this.supportedTagsByWays.get(tag.getKey()).add(tag.getValue());
    }


    //Remove from database

    /**
     * This class removes a point from the list of points
     *
     * @param id Point id
     */
    public void removePoint(Integer id) {
        this.listPoints.delete(id);
    }

    /**
     * This class removes a timestamp from the list of timestamps
     *
     * @param date date
     */
    public void removeTimestamp(Date date) {
        this.listTimestamps.delete(date);
    }

    /**
     * This class removes a node from the list of nodes
     *
     * @param id node id
     */
    public void removeNode(Integer id) {
        this.listNodes.delete(id);
    }

    /**
     * This class removes a way from the list of ways
     *
     * @param id way id
     */
    public void removeWay(Integer id) {
        this.listWays.delete(id);
    }

    /**
     * This class removes a user from the list of users
     *
     * @param user user
     */
    public void removeUser(User user) {
        listUsers.delete(user.getId());
        for (Integer key : listNodes.keys()) {
            if (listNodes.get(key).getVisitHistory().contains(user.getId())) {
                listNodes.get(key).getVisitHistory().delete(user.getId());
            }
        }

    }

    /**
     * This class removes a tag from the supported tags by nodes
     *
     * @param tag tag
     */
    public void removeSupportedTagsByNodes(Tag tag) {
        this.supportedTagsByNodes.get(tag.getKey()).remove(tag.getValue());
        if (supportedTagsByNodes.get(tag.getKey()).size() == 0) {
            supportedTagsByNodes.delete(tag.getKey());
        }
    }

    /**
     * This class removes a tag from the supported tags by ways
     *
     * @param tag tag
     */
    public void removeSupportedTagsByWays(Tag tag) {
        this.supportedTagsByWays.get(tag.getKey()).remove(tag.getValue());
        if (supportedTagsByWays.get(tag.getKey()).size() == 0) {
            supportedTagsByWays.delete(tag.getKey());
        }
    }

    //Getters and Setters
    public LinearProbingHashST<Integer, Point> getListPoints() {
        return listPoints;
    }

    public RedBlackBST<Date, Integer> getListTimestamps() {
        return listTimestamps;
    }

    public LinearProbingHashST<Integer, Node> getListNodes() {
        return listNodes;
    }

    public LinearProbingHashST<Integer, Way> getListWays() {
        return listWays;
    }

    public LinearProbingHashST<Integer, User> getListUsers() {
        return listUsers;
    }

    public LinearProbingHashST<String, ArrayList<String>> getSupportedTagsByNodes() {
        return supportedTagsByNodes;
    }

    public LinearProbingHashST<String, ArrayList<String>> getSupportedTagsByWays() {
        return supportedTagsByWays;
    }

    //Print Methods

    public void printListPoints() {
        for (Integer key : listPoints.keys()) {
            System.out.println(listPoints.get(key).toString());
        }
    }

    public void printListTimestamps() {
        for (Date key : listTimestamps.keys()) {
            System.out.println(listTimestamps.get(key).toString());
        }
    }

    public void printListNodes() {
        for (Integer key : listNodes.keys()) {
            System.out.println(listNodes.get(key).toString());
        }
    }


    public void printListWays() {
        for (Integer key : listWays.keys()) {
            System.out.println(listWays.get(key).toString());
        }
    }

    public void printListUsers() {
        for (Integer key : listUsers.keys()) {
            System.out.println(listUsers.get(key).toString());
        }
    }

    public void now() {
        System.out.println("Printing current status");
        printListUsers();
        printListNodes();
        //printListPois();
        printListWays();
        printListTimestamps();
    }

    //Initialize Database

    /**
     * Method that initializes the database and Graphs
     */
    public void startDatabase() {
        readNodes();
        readWays();
        createGraphFile();
        createEdgeWeightedDigraphFile();
    }

    /**
     * Method that reads in the nodes
     */
    public void readNodes() {
        In infile = new In("Data/inputNodes.txt");
        String line;
        while ((line = infile.readLine()) != null) {
            String data[] = line.split(",");
            Integer id = Integer.parseInt(data[0]);
            Point point = new Point(Float.parseFloat(data[1]), Float.parseFloat(data[2]));
            addPoint(point);
            Node node = new Node(point, id);
            node.setIndex(listNodes.size());
            if (data.length > 3) {
                for (int i = 3; i < data.length; i = i + 2) {
                    Tag tag = new Tag(data[i], data[i + 1]);
                    node.addTag(tag);
                    addSupportedTagsByNodes(tag);
                }
            }
            POITypes aux = node.verifyPoi();
            if (aux == null) {
                addNode(node.getId(), node);
            } else {
                node = new Poi(node.getPoint(), node.getId(), aux);
                addNode(node.getId(), node);
            }
        }
        infile.close();
    }

    /**
     * Method that reads Ways from text file
     */
    public void readWays() {
        In infile = new In("Data/inputWays.txt");
        String line;
        while ((line = infile.readLine()) != null) {
            String data[] = line.split(",");
            Integer id = Integer.parseInt(data[0]);
            Node nodeOrg = listNodes.get(Integer.parseInt(data[1]));
            Node nodeDest = listNodes.get(Integer.parseInt(data[2]));
            Double weight = getWeight(nodeOrg, nodeDest);
            Way way = new Way(id, nodeOrg, nodeDest, weight);
            if (data.length > 4) {
                for (int i = 4; i < data.length; i = i + 2) {
                    Tag tag = new Tag(data[i], data[i + 1]);
                    way.addTag(tag);
                    addSupportedTagsByWays(tag);
                }
            }
            addWay(way.getId(), way);
        }
        infile.close();
    }

    /**
     * Method that reads Users from text file
     */
    public void readUsers() {
        In infile = new In("Data/inputUsers.txt");
        String line;
        while ((line = infile.readLine()) != null) {
            String data[] = line.split(",");
            String auxDate[] = data[1].split("/");
            String auxVehicle[] = data[2].split("/");
            String name = data[0];
            Date date = new Date(Integer.parseInt(auxDate[0]), Integer.parseInt(auxDate[1]), Integer.parseInt(auxDate[2]));
            VehicleTypes VT = VehicleTypes.valueOf(auxVehicle[0]);
            Double weight = Double.parseDouble(auxVehicle[1]);
            Vehicle vehicle = new Vehicle(VT, weight);
            Integer id = Integer.parseInt(data[3]);
            User user = new User(name, date, vehicle, id);
            listUsers.put(user.getId(), user);
        }
        infile.close();
    }


    /**
     * Method that saves Users to text file
     */
    public void saveUsers() {
        Out outfile = new Out("Data/outputUsers.txt");
        for (Integer key : listUsers.keys()) {
            outfile.println(listUsers.get(key).getName() + "," + listUsers.get(key).getBirthdate().toString() + ","
                    + listUsers.get(key).getVehicle().getType() + "/" + listUsers.get(key).getVehicle().getWeight() + "," +
                    listUsers.get(key).getId());
        }
        outfile.close();
    }

    /**
     * Method that saves Nodes to text file
     */
    public void saveNodes() {
        Out outfile = new Out("Data/outputNodes.txt");
        for (Integer key : listNodes.keys()) {
            outfile.println(listNodes.get(key).getId() + "," + listNodes.get(key).getPoint().getX() + "," + listNodes.get(key).getPoint().getY() + ",");

        }
        outfile.close();
    }

    /**
     * Method that creates a EWD file type from the list of nodes and ways
     */
    public void createEdgeWeightedDigraphFile() {
        Out outfile = new Out("<path-to-repo>\\ProjetoLP2AED2\\src\\Data\\EdgeWeightedDigraph.txt");

        outfile.println(getListNodes().size());
        outfile.println(getListWays().size());
        for (Integer key : listWays.keys()) {
            outfile.println(listWays.get(key).getNodeOrg().getIndex() + " " + listWays.get(key).getNodeDest().getIndex() + " " + listWays.get(key).weight());
        }
        outfile.close();

    }

    /**
     * Method that creates a Graph file type from the list of nodes and ways
     */
    public void createGraphFile() {
        Out outfile = new Out("<path-to-repo>\\ProjetoLP2AED2\\src\\Data\\Graph.txt");

        outfile.println(getListNodes().size());
        outfile.println(getListWays().size());
        for (Integer key : listWays.keys()) {
            outfile.println(listWays.get(key).getNodeOrg().getIndex() + " " + listWays.get(key).getNodeDest().getIndex());
        }
        outfile.close();

    }

    //Save Database

    /**
     * Get Database singleton instance
     *
     * @return Database Instance
     */
    public static Database getInstance() {
        return instance;
    }

    /**
     * Method to write database object in bin file
     */
    public void serializeDB() {
        Database database = Database.getInstance();
        try {
            //Saving of object in a file
            FileOutputStream file = new FileOutputStream("src/Data/database.bin");
            ObjectOutputStream out = new ObjectOutputStream(file);
            // Method for serialization of object
            out.writeObject(database);
            out.close();
            file.close();
            System.out.println("Object has been serialized");

        } catch (IOException ex) {
            System.out.println("IOException is caught");
            ex.printStackTrace();
        }

    }

    /**
     * Auxiliar singleton method
     *
     * @return Database Instance
     */
    protected Object readResolve() {
        return getInstance();
    }

    /**
     * Method to read database object in bin file
     */
    public void deserializeDB() {
        try {
            // Reading the object from a file
            FileInputStream file = new FileInputStream("src/Data/database.bin");
            ObjectInputStream in = new ObjectInputStream(file);
            // Method for deserialization of object
            Database database = (Database) in.readObject();
            in.close();
            file.close();
        } catch (IOException ex) {
            System.out.println("IOException is caught");
            ex.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.out.println("ClassNotFoundException is caught");

        }
    }
}


