package ProjetoLP2AED2;

import edu.princeton.cs.algs4.*;


public class Map extends EdgeWeightedDigraph {

    //Constructors
    public Map(int V) {
        super(V);
    }

    public Map(int V, int E) {
        super(V, E);
    }

    public Map(In in) {
        super(in);
    }

    public Map(EdgeWeightedDigraph G) {
        super(G);
    }


}
