package ProjetoLP2AED2;
import edu.princeton.cs.algs4.Date;
import edu.princeton.cs.algs4.LinearProbingHashST;
import edu.princeton.cs.algs4.RedBlackBST;

import java.util.ArrayList;

public class UserAccess {
    private Database database;

    public UserAccess() {
        Database.getInstance();
    }


//Admin user acess ------------------------

    //Add to database

    public void addPoint(Point point,User user){
        if(user instanceof Admin) {
            database.addPoint(point);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void addTimestamp(Integer value, Date date, User user){
        if(user instanceof Admin) {
            database.addTimestamp(value,date);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void addNode(Integer id, Node node,User user){
        if(user instanceof Admin) {
            database.addNode(id,node);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void addWay(Integer id, Way way,User user){
        if(user instanceof Admin) {
            database.addWay(id,way);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void addUser(Integer id, User usertoadd,User user){
        if(user instanceof Admin) {
            database.addUser(id,usertoadd);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void addSupportedTagByNodes(Tag tag,User user){
        if(user instanceof Admin) {
            database.addSupportedTagsByNodes(tag);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void addSupportedTagsByWays(Tag tag,User user){
        if(user instanceof Admin) {
            database.addSupportedTagsByWays(tag);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    //Remove from database

    public void removePoint(Integer id,User user){
        if(user instanceof Admin) {
            database.removePoint(id);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void removeTimestamp(Date date,User user){
        if(user instanceof Admin) {
            database.removeTimestamp(date);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void removeNode(Integer id,User user){
        if(user instanceof Admin) {
            database.removeNode(id);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void removeWay(Integer id,User user){
        if(user instanceof Admin) {
            database.removeWay(id);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void removeUser(User usertoremove,User user){
        if(user instanceof Admin) {
            database.removeUser(usertoremove);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void removeSupportedTagsByNodes(Tag tag,User user){
        if(user instanceof Admin) {
            database.removeSupportedTagsByNodes(tag);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }

    public void removeSupportedTagsByWays(Tag tag,User user){
        if(user instanceof Admin) {
            database.removeSupportedTagsByWays(tag);
        }else{
            System.out.println("User has insufficient permissions");
        }
    }



    //Basic user acess

    public LinearProbingHashST<Integer, Point> getListPoints() {
        return database.getListPoints();
    }

    public RedBlackBST<Date, Integer> getListTimestamps() {
        return database.getListTimestamps();
    }

    public LinearProbingHashST<Integer, Node> getListNodes() {
        return database.getListNodes();
    }

    public LinearProbingHashST<Integer, Way> getListWays() {
        return database.getListWays();
    }

    public LinearProbingHashST<Integer, User> getListUsers() {
        return database.getListUsers();
    }

    public LinearProbingHashST<String, ArrayList<String>> getSupportedTagsByNodes() {
        return database.getSupportedTagsByNodes();
    }

    public LinearProbingHashST<String, ArrayList<String>> getSupportedTagsByWays() {
        return database.getSupportedTagsByWays();
    }







}
