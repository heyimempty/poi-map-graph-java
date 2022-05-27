package ProjetoLP2AED2;

import edu.princeton.cs.algs4.DijkstraSP;
import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.In;

import java.io.Serializable;


public class Map implements Serializable {

    private Database database = Database.getInstance();

    private EdgeWeightedDigraph EWD;

    public Map(EdgeWeightedDigraph EWD) {
        this.EWD = EWD;
    }

    public Map(In in) {
        EdgeWeightedDigraph EWD = new EdgeWeightedDigraph(in);
        this.EWD=EWD;
    }


    //Path functions

    public double smallestDistanceBetweenNodes(EdgeWeightedDigraph EWD, Node a, Node b){
        DijkstraSP sp = new DijkstraSP(EWD,a.getIndex());
        return sp.distTo(b.getIndex());
    }

    public Iterable<DirectedEdge> shortestPath(Node a, Node b){
        DijkstraSP sp = new DijkstraSP(EWD,a.getIndex());
        return sp.pathTo(b.getIndex());
    }

    public boolean allNodesConnected(EdgeWeightedDigraph EWD){
        DijkstraSP sp = new DijkstraSP(EWD,0);
        for(int i = 0 ; i< EWD.V();i++){
            if(!sp.hasPathTo(i)){
                return false;
            }
        }
        return true;
    }

    //Add and Remove Tags
    public void addVertexTag(Integer vertex, Tag tag){
        Integer nodeid = database.getNodeIdbyIndex(vertex);
        database.getListNodes().get(nodeid).addTag(tag);
    }

    public void removeVertexTag(Integer vertex,Tag tag){
        Integer nodeid = database.getNodeIdbyIndex(vertex);
        database.getListNodes().get(nodeid).removeTag(tag);
    }

    public void addEdgeTag(Integer v,Integer w,Tag tag){
        Integer wayid = database.getWayIdbyEdge(v,w);
        database.getListNodes().get(wayid).addTag(tag);
    }

    public void removeEdgeTag(Integer v,Integer w,Tag tag){
        Integer wayid = database.getWayIdbyEdge(v,w);
        database.getListNodes().get(wayid).removeTag(tag);
    }



    //Getters and Setters
    public EdgeWeightedDigraph getEWD() {
        return EWD;
    }

    public void setEWD(EdgeWeightedDigraph EWD) {
        this.EWD = EWD;
    }

    //Save

}
