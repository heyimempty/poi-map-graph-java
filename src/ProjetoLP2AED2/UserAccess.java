package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;
import edu.princeton.cs.algs4.LinearProbingHashST;
import edu.princeton.cs.algs4.RedBlackBST;

import java.util.ArrayList;

/**
 * This class controls User Acess to the database
 */
public class UserAccess {
    private Database database;

    public UserAccess() {
        Database.getInstance();
    }


//Admin user acess ------------------------

    //Add to database

    /**
     * Method that adds a Point to the database if the calee user is admin
     *
     * @param point Point
     * @param user  User
     */
    public void addPoint(Point point, User user) {
        if (user instanceof Admin) {
            database.addPoint(point);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that adds a Timestamp to the database if the calee user is admin
     *
     * @param value BST index
     * @param date  Date
     * @param user  User
     */
    public void addTimestamp(Integer value, Date date, User user) {
        if (user instanceof Admin) {
            database.addTimestamp(value, date);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that adds a Node to the database if the calee user is admin
     *
     * @param id   Node Id
     * @param node Node
     * @param user User
     */
    public void addNode(Integer id, Node node, User user) {
        if (user instanceof Admin) {
            database.addNode(id, node);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that adds a Way to the database if the calee user is admin
     *
     * @param id   Way Id
     * @param way  Way
     * @param user User
     */
    public void addWay(Integer id, Way way, User user) {
        if (user instanceof Admin) {
            database.addWay(id, way);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that adds a User to the database if the calee user is admin
     *
     * @param id        User Id
     * @param usertoadd User to add
     * @param user      Calee User
     */
    public void addUser(Integer id, User usertoadd, User user) {
        if (user instanceof Admin) {
            database.addUser(id, usertoadd);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that adds a Tag to the database of supported tags by nodes if the calee user is admin
     *
     * @param tag  Tag
     * @param user User
     */
    public void addSupportedTagByNodes(Tag tag, User user) {
        if (user instanceof Admin) {
            database.addSupportedTagsByNodes(tag);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that adds a Tag to the database of supported tags by ways if the calee user is admin
     *
     * @param tag  Tag
     * @param user User
     */

    public void addSupportedTagsByWays(Tag tag, User user) {
        if (user instanceof Admin) {
            database.addSupportedTagsByWays(tag);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    //Remove from database

    /**
     * Method that removes a Point from the database if the calee user is admin
     *
     * @param id   Point Id
     * @param user User
     */
    public void removePoint(Integer id, User user) {
        if (user instanceof Admin) {
            database.removePoint(id);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that removes a date from the database if the calee user is admin
     *
     * @param date Date
     * @param user User
     */
    public void removeTimestamp(Date date, User user) {
        if (user instanceof Admin) {
            database.removeTimestamp(date);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that removes a Node from the database if the calee user is admin
     *
     * @param id   Node id
     * @param user User
     */
    public void removeNode(Integer id, User user) {
        if (user instanceof Admin) {
            database.removeNode(id);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that removes a Way from the database if the calee user is admin
     *
     * @param id   Way id
     * @param user User
     */
    public void removeWay(Integer id, User user) {
        if (user instanceof Admin) {
            database.removeWay(id);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that removes a User from the database if the calee user is admin
     *
     * @param usertoremove User to remove
     * @param user         User
     */
    public void removeUser(User usertoremove, User user) {
        if (user instanceof Admin) {
            database.removeUser(usertoremove);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that removes a Tag from the database of supported tags by nodes if the calee user is admin
     *
     * @param tag  Tag
     * @param user User
     */
    public void removeSupportedTagsByNodes(Tag tag, User user) {
        if (user instanceof Admin) {
            database.removeSupportedTagsByNodes(tag);
        } else {
            System.out.println("User has insufficient permissions");
        }
    }

    /**
     * Method that removes a Tag from the database of supported tags by ways if the calee user is admin
     *
     * @param tag  Tag
     * @param user User
     */
    public void removeSupportedTagsByWays(Tag tag, User user) {
        if (user instanceof Admin) {
            database.removeSupportedTagsByWays(tag);
        } else {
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
