package ProjetoLP2AED2;

import edu.princeton.cs.algs4.*;

import java.util.ArrayList;


public class Database {

    private final BST<Integer, Point> listPoints = new BST<>();
    private final RedBlackBST<Integer,Timestamp> listTimestamps = new RedBlackBST<>();
    private final ST<Integer,Node> listNodes = new ST<>();
    private final ST<Integer,Poi> listPois = new ST<>();
    private final ST<Integer,Way> listWays = new ST<>();
    private final RedBlackBST<Integer,User> listUsers = new RedBlackBST<>();
    private final LinearProbingHashST<User,ArrayList<Node>> visitedNodes = new LinearProbingHashST<>();
    private final LinearProbingHashST<User,ArrayList<Poi>> visitedPoi = new LinearProbingHashST<>();


    // Database Search


    public ArrayList<Poi> getVisitedPoiByUser(User user,Date start, Date finish) {
        ArrayList<Poi> VisitedPoiByUser = new ArrayList<>();
        for (Integer key : listPois.keys()) {
            if (visitedPoi.get(user).contains(listPois.get(key)) && start.isBefore(listPois.get(key).getDate()) && finish.isAfter(listPois.get(key).getDate())) {
                VisitedPoiByUser.add(listPois.get(key));
            }
        }
        return VisitedPoiByUser;
    }


    public ArrayList<Poi> getUnvisitedPoiByUser(User user,Date start, Date finish) {
        ArrayList<Poi> UnvisitedPoiByUser = new ArrayList<>();
        for(Integer key : listPois.keys()){
            if(!visitedPoi.get(user).contains(listPois.get(key)) && start.isBefore(listPois.get(key).getDate()) && finish.isAfter(listPois.get(key).getDate())){
                UnvisitedPoiByUser.add(listPois.get(key));
            }
        }
        return UnvisitedPoiByUser;
    }

    public ArrayList<User> getUsersThatVisitedPoi(Poi poi, Date start, Date finish){
        ArrayList<User> UsersThatVisitedPoi = new ArrayList<>();
        for(User key : visitedPoi.keys()){
            if(visitedPoi.get(key).contains(poi) && start.isBefore(poi.getDate()) && finish.isAfter(poi.getDate())){
                UsersThatVisitedPoi.add(key);
            }
        }
        return UsersThatVisitedPoi;
    }


    public ArrayList<Poi> getNonVisitedPois(Date start, Date finish){
        ArrayList<Poi> NonVisitedPois = new ArrayList<>();
        for (Integer key : listPois.keys()){
            for(User key2 : visitedPoi.keys()){
                if(!visitedPoi.get(key2).contains(listPois.get(key))){
                    if(!NonVisitedPois.contains(listPois.get(key))){
                        NonVisitedPois.add(listPois.get(key));
                    }
                }else if(visitedPoi.get(key2).contains(listPois.get(key)) && start.isAfter(listPois.get(key).getDate()) && finish.isBefore(listPois.get(key).getDate())){
                    if(!NonVisitedPois.contains(listPois.get(key))){
                        NonVisitedPois.add(listPois.get(key));
                    }
                }
            }
        }
        return NonVisitedPois;
    }

    public ArrayList<User> getTop5Users(Date start, Date finish) {
        ArrayList<User> Top5Users = new ArrayList<>();
        BST<Integer, Integer> aux = new BST<>();
        Integer max, keyaux;
        for (User key : visitedPoi.keys()) {
            aux.put(key.getId(), getVisitedPoiByUser(key, start, finish).size());
        }
        for (int i = 0; i < 5; i++) {
            max = 0;
            keyaux=0;
            for (Integer key : aux.keys()) {
                if (aux.get(key) > max) {
                    max = aux.get(key);
                    keyaux = key;
                }
            }
            System.out.println(listUsers.get(keyaux).getName());
            Top5Users.add(listUsers.get(keyaux));
            aux.delete(keyaux);
        }
        return Top5Users;
    }


        // Remove from database
    public void deletePoint (Integer key){
        this.listPoints.delete(key);
    }

    public void deleteTimestamp (Integer key){
        this.listTimestamps.delete(key);
    }

    public void deleteNode (Integer key){
        this.listNodes.delete(key);
    }

    public void deletePoi (Integer key){
        this.listPois.delete(key);
    }

    public void deleteWay (Integer key){
        this.listWays.delete(key);
    }

    public void deleteUser (Integer key){
        this.listUsers.delete(key);
    }



    // Add to database

    public void addPoint (Point point){
        this.listPoints.put(this.listPoints.size(),point);
    }

    public void addTimestamp(Integer key,Timestamp timestamp){
        this.listTimestamps.put(key,timestamp);
    }

    public void addNode(Integer key,Node node){
        this.listNodes.put(key,node);
    }

    public void addPoi(Integer key,Poi poi){
        this.listPois.put(key,poi);
    }

   public void addWay(Integer key,Way way){
        this.listWays.put(key,way);
   }

   public void addUser(Integer key,User user){
        this.listUsers.put(key,user);
   }

   public void addVisitedNode (User user, Node node){
       if(this.visitedNodes.get(user) == null) {
           this.visitedNodes.put(user, new ArrayList<>());
       }
        this.visitedNodes.get(user).add(node);
   }

   public void addVisitedPoi (User user,Poi poi){
        if(this.visitedPoi.get(user) == null) {
            this.visitedPoi.put(user, new ArrayList<>());
        }
        this.visitedPoi.get(user).add(poi);
   }


// Getters and Setters
    public LinearProbingHashST<User, ArrayList<Poi>> getVisitedPOI() {
        return visitedPoi;
    }

    public LinearProbingHashST<User, ArrayList<Node>> getVisitedNodes() {
        return visitedNodes;
    }


    public BST<Integer, Point> getListPoints() {
        return listPoints;
    }

    public RedBlackBST<Integer, Timestamp> getListTimestamps() {
        return listTimestamps;
    }

    public ST<Integer, Node> getListNodes() {
        return listNodes;
    }

    public ST<Integer, Poi> getListPois() {
        return listPois;
    }

    public ST<Integer, Way> getListWays() {
        return listWays;
    }

    public RedBlackBST<Integer, User> getListUsers() {
        return listUsers;
    }
}
