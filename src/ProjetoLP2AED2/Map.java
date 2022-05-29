package ProjetoLP2AED2;

import edu.princeton.cs.algs4.DijkstraSP;
import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.In;

import java.io.Serializable;

/**
 * This class represents a MAP in osm
 */
public class Map implements Serializable {

    private Database database = Database.getInstance();

    private EdgeWeightedDigraph EWD;

    /**
     * Map constructor that receives a EdgeWeightedDigraph
     *
     * @param EWD EdgeWeightedDigraph
     */
    public Map(EdgeWeightedDigraph EWD) {
        this.EWD = EWD;
    }

    /**
     * Map constructor that receives a In file path
     *
     * @param in In file path
     */
    public Map(In in) {
        EdgeWeightedDigraph EWD = new EdgeWeightedDigraph(in);
        this.EWD = EWD;
    }


    //Path functions

    /**
     * Method that calculates the smallest distance between two nodes in a EdgeWeightedDigraph
     *
     * @param EWD EdgeWeightedDigraph
     * @param a   Origin Node
     * @param b   Destiny Node
     * @return Double weight
     */
    public double smallestDistanceBetweenNodes(EdgeWeightedDigraph EWD, Node a, Node b) {
        DijkstraSP sp = new DijkstraSP(EWD, a.getIndex());
        return sp.distTo(b.getIndex());
    }

    /**
     * Method that calculates shortest path between two ndoes
     *
     * @param a Origin Node
     * @param b Destiny Node
     * @return Iterable path of directed Edges
     */
    public Iterable<DirectedEdge> shortestPath(Node a, Node b) {
        DijkstraSP sp = new DijkstraSP(EWD, a.getIndex());
        return sp.pathTo(b.getIndex());
    }

    /**
     * Method that checks if all Nodes are connected in a certain EdgeWeightedDigraph
     *
     * @param EWD EdgeWeightedDigraph
     * @return Boolean true or false
     */
    public boolean allNodesConnected(EdgeWeightedDigraph EWD) {
        DijkstraSP sp = new DijkstraSP(EWD, 0);
        for (int i = 0; i < EWD.V(); i++) {
            if (!sp.hasPathTo(i)) {
                return false;
            }
        }
        return true;
    }

    //Add and Remove Tags

    /**
     * Method that adds a tag to a certain vertex
     *
     * @param vertex Vertex
     * @param tag    Tag
     */
    public void addVertexTag(Integer vertex, Tag tag) {
        Integer nodeid = database.getNodeIdbyIndex(vertex);
        database.getListNodes().get(nodeid).addTag(tag);
    }

    /**
     * Method that removes a tag from a certain vertex
     *
     * @param vertex Vertex
     * @param tag    Tag
     */
    public void removeVertexTag(Integer vertex, Tag tag) {
        Integer nodeid = database.getNodeIdbyIndex(vertex);
        database.getListNodes().get(nodeid).removeTag(tag);
    }

    /**
     * Method that adds a tag to a certain Edge
     *
     * @param v   Vertex origin
     * @param w   Vertex destiny
     * @param tag The tag
     */
    public void addEdgeTag(Integer v, Integer w, Tag tag) {
        Integer wayid = database.getWayIdbyEdge(v, w);
        database.getListNodes().get(wayid).addTag(tag);
    }

    /**
     * Method that removes a tag from a certain Edge
     *
     * @param v   Vertex origin
     * @param w   Vertex destiny
     * @param tag The tag
     */
    public void removeEdgeTag(Integer v, Integer w, Tag tag) {
        Integer wayid = database.getWayIdbyEdge(v, w);
        database.getListNodes().get(wayid).removeTag(tag);
    }

    //Getters and Setters
    public EdgeWeightedDigraph getEWD() {
        return EWD;
    }

    public void setEWD(EdgeWeightedDigraph EWD) {
        this.EWD = EWD;
    }


}
