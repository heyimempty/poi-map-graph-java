package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;
import edu.princeton.cs.algs4.LinearProbingHashST;
import edu.princeton.cs.algs4.RedBlackBST;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * This is the node class which represents an node in OSM
 */
public class Node implements Serializable {

    private Point point;
    private Integer id;
    private Integer index;
    private final RedBlackBST<Integer, Date> nodeVisitHistory = new RedBlackBST<>();
    private final LinearProbingHashST<String, ArrayList<String>> tags = new LinearProbingHashST<>();

    //Constructor

    /**
     * Node constructor
     *
     * @param point Point
     * @param id    Id
     */
    public Node(Point point, int id) {
        this.point = point;
        this.id = id;
    }


    //Helpful Methods

    /**
     * Method that verify is node tags make it so it is a POI
     *
     * @return null if not poi or POITypes if POI
     */
    public POITypes verifyPoi() {
        for (String aux : tags.keys()) {
            for (String key : tags.get(aux)) {
                for (POITypes poiTypes : POITypes.values()) {
                    if (poiTypes.name().equals(key)) {
                        return poiTypes;
                    }
                }
            }
        }
        return null;
    }
    //Add

    /**
     * This method adds a tag to the node
     *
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
     *
     * @param date date
     * @param user user that visits
     */
    public void addVisit(Date date, User user) {
        nodeVisitHistory.put(user.getId(), date);
    }


    //Remove

    /**
     * This method removes a tag from the node
     *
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
     *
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

    public RedBlackBST<Integer, Date> getNodeVisitHistory() {
        return nodeVisitHistory;
    }

    public Integer getIndex() {
        return index;
    }

    public void setIndex(Integer index) {
        this.index = index;
    }


    //ToString


    @Override
    public String toString() {
        return "Node{" +
                "point=" + point +
                ", id=" + id +
                ", index=" + index +
                ", nodeVisitHistory=" + nodeVisitHistory +
                ", tags = " + toStringTags() +
                '}';
    }

    public String toStringTags() {
        StringBuilder output = new StringBuilder();
        Iterator<String> iter;
        for (String key : tags.keys()) {
            iter = tags.get(key).iterator();
            output.append(key + "=");
            while (iter.hasNext()) {
                output.append(iter.next() + ",");
            }
        }
        if (output.length() > 0) {
            output.deleteCharAt(output.length() - 1);
            return output.toString();
        } else return "0";

    }


}