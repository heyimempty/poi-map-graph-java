package ProjetoLP2AED2;
import edu.princeton.cs.algs4.*;
import java.util.ArrayList;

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
    public void addTag(Tag tag) {
        if (this.tags.get(tag.getKey()) == null) {
            this.tags.put(tag.getKey(), new ArrayList<>());
        }
        this.tags.get(tag.getKey()).add(tag.getValue());
    }

    public void addVisit(Date date, User user) {
        nodeVisitHistory.put(user.getId(), date);
    }


    //Remove
    public void removeTag(Tag tag) {
        this.tags.get(tag.getKey()).remove(tag.getValue());
        if (tags.get(tag.getKey()).size() == 0) {
            tags.delete(tag.getKey());
        }
    }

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