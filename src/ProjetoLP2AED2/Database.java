package ProjetoLP2AED2;

import edu.princeton.cs.algs4.*;

import java.util.ArrayList;


public class Database {
    private final LinearProbingHashST<Integer, Point> listPoints = new LinearProbingHashST<>();
    private final RedBlackBST<Date, Integer> listTimestamps = new RedBlackBST<>();
    private final LinearProbingHashST<Integer, Node> listNodes = new LinearProbingHashST<>();
    private final LinearProbingHashST<Integer, Poi> listPois = new LinearProbingHashST<>();
    private final LinearProbingHashST<Integer, Way> listWays = new LinearProbingHashST<>();
    private final LinearProbingHashST<Integer, User> listUsers = new LinearProbingHashST<>();
    private final LinearProbingHashST<String, ArrayList<String>> supportedTagsByNodes = new LinearProbingHashST<>();
    private final LinearProbingHashST<String, ArrayList<String>> supportedTagsByWays = new LinearProbingHashST<>();


    //Constructor
    public Database() {
    }


    //Search Methods

    public ArrayList<Poi> getVisitedPoiByUser(User user, Date start, Date finish) {
        ArrayList<Poi> VisitedPoiByUser = new ArrayList<>();
        for (Integer poiID : listPois.keys()) {
            if (listPois.get(poiID).getVisitHistory().contains(user.getId()) && (start.isBefore(listPois.get(poiID).getVisitHistory().get(user.getId())) || finish.isAfter(listPois.get(poiID).getVisitHistory().get(user.getId())))) {
                VisitedPoiByUser.add(listPois.get(poiID));
            }
        }
        return VisitedPoiByUser;
    }

    public ArrayList<Poi> getNonVisitedPoiByUser(User user, Date start, Date finish) {
        ArrayList<Poi> NonVisitedPoiByUser = new ArrayList<>();
        for (Integer poiID : listPois.keys()) {
            if (!listPois.get(poiID).getVisitHistory().contains(user.getId())) {
                NonVisitedPoiByUser.add(listPois.get(poiID));
            } else if (listPois.get(poiID).getVisitHistory().contains(user.getId()) && (start.isAfter(listPois.get(poiID).getVisitHistory().get(user.getId())) || finish.isBefore(listPois.get(poiID).getVisitHistory().get(user.getId())))) {
                NonVisitedPoiByUser.add(listPois.get(poiID));
            }
        }
        return NonVisitedPoiByUser;
    }

    public ArrayList<User> getUsersThatVisitedPoi(Poi poi, Date start, Date finish) {
        ArrayList<User> UsersThatVisitedPoi = new ArrayList<>();
        for (Integer userID : poi.getVisitHistory().keys()) {
            if (start.isBefore(poi.getVisitHistory().get(userID)) || finish.isAfter(poi.getVisitHistory().get(userID))) {
                UsersThatVisitedPoi.add(listUsers.get(userID));
            }
        }
        return UsersThatVisitedPoi;
    }

    public ArrayList<Poi> getNonVisitedPois(Date start, Date finish) {
        ArrayList<Poi> NonVisitedPois = new ArrayList<>();
        for (Integer poiID : listPois.keys()) {
            if (listPois.get(poiID).getVisitHistory().size() == 0) {
                NonVisitedPois.add(listPois.get(poiID));
            } else {
                for (Integer userId : listPois.get(poiID).getVisitHistory().keys()) {
                    if (start.isAfter(listPois.get(poiID).getVisitHistory().get(userId)) || finish.isBefore(listPois.get(poiID).getVisitHistory().get(userId))) {
                        NonVisitedPois.add(listPois.get(poiID));
                    }
                }
            }
        }
        return NonVisitedPois;
    }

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

    public ArrayList<Poi> getTop5Poi(Date start, Date finish) {
        ArrayList<Poi> Top5Poi = new ArrayList<>();
        BST<Integer, Integer> PoiVisits = new BST<>();
        Integer max, keyaux, aux;
        for (Integer poiID : listPois.keys()) {
            aux = 0;
            for (Integer userID : listPois.get(poiID).getVisitHistory().keys()) {
                if (start.isBefore(listPois.get(poiID).getVisitHistory().get(userID)) && finish.isAfter(listPois.get(poiID).getVisitHistory().get(userID))) {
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
            Top5Poi.add(listPois.get(keyaux));
            PoiVisits.delete(keyaux);
        }
        return Top5Poi;
    }

    public ArrayList<Node> getNodesThatHaveTag(Tag tag) {
        ArrayList<Node> NodesThatHaveTag = new ArrayList<>();
        for (Integer nodeID : listNodes.keys()) {
            if (listNodes.get(nodeID).getTags().get(tag.getKey()).contains(tag.getValue())) {
                NodesThatHaveTag.add(listNodes.get(nodeID));
            }
        }
        return NodesThatHaveTag;
    }

    public ArrayList<Way> getWaysThatHaveTag(Tag tag) {
        ArrayList<Way> WaysThatHaveTag = new ArrayList<>();
        for (Integer wayID : listWays.keys()) {
            if (listWays.get(wayID).getTags().get(tag.getKey()).contains(tag.getValue())) {
                WaysThatHaveTag.add(listWays.get(wayID));
            }
        }
        return WaysThatHaveTag;
    }


    //Add to database

    public void addPoint(Point point) {
        this.listPoints.put(this.listPoints.size(), point);
    }

    public void addTimestamp(Integer value, Date date) {
        this.listTimestamps.put(date, value);
    }

    public void addNode(Integer id, Node node) {
        this.listNodes.put(id, node);
    }

    public void addPoi(Integer id, Poi poi) {
        this.listPois.put(id, poi);
    }

    public void addWay(Integer id, Way way) {
        this.listWays.put(id, way);
    }

    public void addUser(Integer id, User user) {
        this.listUsers.put(id, user);
    }

    public void addSupportedTagByNodes(Tag tag) {
        if (this.supportedTagsByNodes.get(tag.getKey()) == null) {
            this.supportedTagsByNodes.put(tag.getKey(), new ArrayList<>());
        }
        this.supportedTagsByNodes.get(tag.getKey()).add(tag.getValue());
    }

    public void addSupportedTagByWay(Tag tag) {
        if (this.supportedTagsByWays.get(tag.getKey()) == null) {
            this.supportedTagsByWays.put(tag.getKey(), new ArrayList<>());
        }
        this.supportedTagsByWays.get(tag.getKey()).add(tag.getValue());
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

    public LinearProbingHashST<Integer, Poi> getListPois() {
        return listPois;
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

    //Remove from database

    public void removePoint(Integer id) {
        this.listPoints.delete(id);
    }

    public void removeTimestamp(Date date) {
        this.listTimestamps.delete(date);
    }

    public void removeNode(Integer id) {
        this.listNodes.delete(id);
    }

    public void removePoi(Integer id) {
        this.listPois.delete(id);
    }

    public void removeWay(Integer id) {
        this.listWays.delete(id);
    }

    public void removeUser(User user) {
        listUsers.delete(user.getId());
        for (Integer key : listNodes.keys()) {
            if (listNodes.get(key).getVisitHistory().contains(user.getId())) {
                listNodes.get(key).getVisitHistory().delete(user.getId());
            }
        }
        for (Integer key : listPois.keys()) {
            if (listPois.get(key).getVisitHistory().contains(user.getId())) {
                listPois.get(key).getVisitHistory().delete(user.getId());
            }
        }
    }

    public void removeSupportedTagsByNodes(Tag tag) {
        this.supportedTagsByNodes.get(tag.getKey()).remove(tag.getValue());
        if (supportedTagsByNodes.get(tag.getKey()).size() == 0) {
            supportedTagsByNodes.delete(tag.getKey());
        }
    }

    public void removeSupportedTagsByWays(Tag tag) {
        this.supportedTagsByWays.get(tag.getKey()).remove(tag.getValue());
        if (supportedTagsByWays.get(tag.getKey()).size() == 0) {
            supportedTagsByWays.delete(tag.getKey());
        }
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

    public void printListPois() {
        for (Integer key : listPois.keys()) {
            System.out.println(listPois.get(key).toString());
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
        printListPois();
        printListWays();
        printListTimestamps();
    }

}