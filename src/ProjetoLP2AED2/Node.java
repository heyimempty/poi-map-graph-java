package ProjetoLP2AED2;
import edu.princeton.cs.algs4.*;
import java.util.ArrayList;

/**
 * This is the node class which represents an node in OSM
 */
public class Node {

    private Point point;
    private Integer id;
    private final RedBlackBST<Integer, Date> nodeVisitHistory = new RedBlackBST<>();
    private final LinearProbingHashST<String, ArrayList<String>> tags = new LinearProbingHashST<>();

    //Constructor
    public Node(Point point, Integer id) {
        this.point = point;
        this.id = id;
    }

    //Add

    /**
     * This method adds a tag to the node
     * @param tag tag
     */
    public void addTag(Tag tag) {
        if (this.tags.get(tag.getKey()) == null) {
            this.tags.put(tag.getKey(), new ArrayList<>());
        }
        this.tags.get(tag.getKey()).add(tag.getValue());
    }

    /**
     * This method adds a user visit to the node
     * @param date date
     * @param user user that visits
     */
    public void addVisit(Date date, User user) {
        nodeVisitHistory.put(user.getId(), date);
    }


    //Remove

    /**
     * This method removes a tag from the node
     * @param tag tag
     */
    public void removeTag(Tag tag) {
        this.tags.get(tag.getKey()).remove(tag.getValue());
        if (tags.get(tag.getKey()).size() == 0) {
            tags.delete(tag.getKey());
        }
    }

    /**
     * This method removes a user visit from the node
     * @param user user that visited
     */
    public void removeVisit(User user) {
        this.nodeVisitHistory.delete(user.getId());
    }


    //Getters and Setters
    public Point getPoint() {
        return point;
    }

    public void setPoint(Point point) {
        this.point = point;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public RedBlackBST<Integer, Date> getVisitHistory() {
        return nodeVisitHistory;
    }

    public LinearProbingHashST<String, ArrayList<String>> getTags() {
        return tags;
    }

    //ToString
    @Override
    public String toString() {
        return "Node={" +
                "point=" + point +
                ", id=" + id +
                ", dates=" + nodeVisitHistory.size() +
                ", tags=" + tags +
                '}';
    }

}