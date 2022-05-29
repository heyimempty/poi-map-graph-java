package ProjetoLP2AED2;

import edu.princeton.cs.algs4.Date;
import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.RedBlackBST;
import edu.princeton.cs.algs4.ST;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * This class represents a way in OSM
 */
public class Way extends DirectedEdge implements Serializable {

    private int id;
    private Node nodeOrg;
    private Node nodeDest;
    private final ST<String, ArrayList<String>> tags = new ST<>();
    private final RedBlackBST<Integer, Date> visitHistory = new RedBlackBST<>();


    //Constructor
    public Way(int id, Node nodeOrg, Node nodeDest, double weight) {
        super(nodeOrg.getIndex(), nodeDest.getIndex(), weight);
        this.id = id;
        this.nodeOrg = nodeOrg;
        this.nodeDest = nodeDest;
    }

    //Add

    /**
     * This method adds a tag to the way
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
     * This method adds a user visit to the way
     *
     * @param date date
     * @param user user that visits
     */
    public void addVisit(Date date, User user) {
        visitHistory.put(user.getId(), date);
    }


    //Remove

    /**
     * This method removes a tag from the way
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
     * This method removes a user visit from the way
     *
     * @param user user that visited
     */
    public void removeVisit(User user) {
        this.visitHistory.delete(user.getId());
    }


    //Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Node getNodeOrg() {
        return nodeOrg;
    }

    public void setNodeOrg(Node nodeOrg) {
        this.nodeOrg = nodeOrg;
    }

    public Node getNodeDest() {
        return nodeDest;
    }

    public void setNodeDest(Node nodeDest) {
        this.nodeDest = nodeDest;
    }

    public ST<String, ArrayList<String>> getTags() {
        return tags;
    }

    public RedBlackBST<Integer, Date> getVisitHistory() {
        return visitHistory;
    }


    @Override
    public String toString() {
        return "Way{" +
                "id=" + id +
                ", nodeOrg=" + nodeOrg +
                ", nodeDest=" + nodeDest +
                ", tags=" + toStringTags() +
                ", visitHistory=" + visitHistory +
                ", weight =" + weight() +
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
        output.deleteCharAt(output.length() - 1);
        return output.toString();
    }
}