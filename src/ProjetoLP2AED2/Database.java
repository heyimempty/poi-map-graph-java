package ProjetoLP2AED2;

import edu.princeton.cs.algs4.*;

import java.util.ArrayList;
import java.util.Objects;


public class Database {

    private BST<Integer, Point> listPoints = new BST<>();
    private RedBlackBST<Integer,Timestamp> listTimestamps = new RedBlackBST<>();
    private LinearProbingHashST<Integer,Node> listNodes = new LinearProbingHashST<>();
    private LinearProbingHashST<Integer,POI> listPois = new LinearProbingHashST<>();
    private LinearProbingHashST<Integer,Way> listWays = new LinearProbingHashST<>();
    private RedBlackBST<Integer,User> listUsers = new RedBlackBST<>();



    public ArrayList<POI> VisitedPOIsUser(String user,Date start, Date finish){
        ArrayList<POI> VisitedPOIsUser = new ArrayList<>();
        for(Integer i = 0; i < listPois.size(); i++) {
            if (Objects.equals(listPois.get(i).getUser(), user) && start.isBefore(listPois.get(i).getDate()) && finish.isAfter(listPois.get(i).getDate())){
                VisitedPOIsUser.add(listPois.get(i));

            }
        }
        return VisitedPOIsUser;
    }

    public ArrayList<POI> NonVisitedPOIsUser(String user,Date start, Date finish){
        ArrayList<POI> NonVisitedPOIsUser = new ArrayList<>();
        for(Integer i = 0; i < listPois.size(); i++) {
            if (!Objects.equals(listPois.get(i).getUser(), user) && start.isBefore(listPois.get(i).getDate()) && finish.isAfter(listPois.get(i).getDate())){
                NonVisitedPOIsUser.add(listPois.get(i));
            }
        }
        return NonVisitedPOIsUser;
    }

    public ArrayList<POI> UsersThatVisitedPOI (POI poi, Date start, Date finish){
        ArrayList<String> UsersThatVisitedPOI = new ArrayList<>();
        for(Integer i = 0; i < listPois.size(); i++) {
            if(listPois.get(i).
        }
    }





    public String getUserFromPOI(Integer key){
        return listPois.get(key).getUser();
    }

    public void addUser(User user){
        listUsers.put(listPois.size(),user);
    }

    public void addPOI(POI poi){
        listPois.put(listPois.size(),poi);
    }

    public void addPoint(Point point){
        listPoints.put(listPoints.size(),point);
    }

    public void addTimestamp(Timestamp timestamp) {
        listTimestamps.put(listTimestamps.size(), timestamp);
    }

    public void addNode(Node node) {
        listNodes.put(listNodes.size(), node);
    }

    public void addWay(Way way) {
        listWays.put(listWays.size(), way);
    }





    public BST<Integer, Point> getListPoints() {
        return listPoints;
    }

    public void setListPoints(BST<Integer, Point> listPoints) {
        this.listPoints = listPoints;
    }

    public RedBlackBST<Integer, Timestamp> getListTimestamps() {
        return listTimestamps;
    }

    public void setListTimestamps(RedBlackBST<Integer, Timestamp> listTimestamps) {
        this.listTimestamps = listTimestamps;
    }

    public LinearProbingHashST<Integer, Node> getListNodes() {
        return listNodes;
    }

    public void setListNodes(LinearProbingHashST<Integer, Node> listNodes) {
        this.listNodes = listNodes;
    }

    public LinearProbingHashST<Integer, Way> getListWays() {
        return listWays;
    }

    public void setListWays(LinearProbingHashST<Integer, Way> listWays) {
        this.listWays = listWays;
    }

    public LinearProbingHashST<Integer, POI> getListPois() {
        return listPois;
    }

    public void setListPois(LinearProbingHashST<Integer, POI> listPois) {
        this.listPois = listPois;
    }

    public RedBlackBST<Integer, User> getListUsers() {
        return listUsers;
    }

    public void setListUsers(RedBlackBST<Integer, User> listUsers) {
        this.listUsers = listUsers;
    }
}
