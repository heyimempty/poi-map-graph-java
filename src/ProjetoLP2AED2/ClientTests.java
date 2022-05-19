package ProjetoLP2AED2;

import edu.princeton.cs.algs4.DirectedEdge;
import edu.princeton.cs.algs4.EdgeWeightedDigraph;
import edu.princeton.cs.algs4.In;


/**
 * This is the ClientTests class to implement all the required testrs
 */
public class ClientTests {

    public static void main(String[] args) {

        Database db = Database.newDatabase();

        Integer a,b;

        db.readNodes();
        db.readWays();
        a=db.getNodeIdbyIndex(0);
        b=db.getNodeIdbyIndex(1);
        db.createGraphFile();
        In in = new In ("Data/Graph.txt");
        EdgeWeightedDigraph EWD = new EdgeWeightedDigraph(in);
        Map map = new Map(EWD);







    }
}

