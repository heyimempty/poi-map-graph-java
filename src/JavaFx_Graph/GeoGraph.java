package JavaFx_Graph;

import ProjetoLP2AED2.Database;
import edu.princeton.cs.algs4.Graph;
import edu.princeton.cs.algs4.In;


public class GeoGraph extends Graph {

    private double[] positionsX;
    private double[] positionsY;
    private Database database = Database.getInstance();


    public GeoGraph(In in) {
        super(in);
        database.startDatabase();
        positionsX=new double[database.getListNodes().size()];
        positionsY=new double[database.getListNodes().size()];
        for(Integer key : database.getListNodes().keys()){
            setVertexPosition(database.getListNodes().get(key).getIndex(),
                    database.getListNodes().get(key).getPoint().getX(),(database.getListNodes().get(key).getPoint().getY()));
        }

    }

    public double getVertexPosX(int vertexIDx) { return positionsX[vertexIDx];}

    public double getVertexPosY(int vertexIDx){ return positionsY[vertexIDx];}

    private void setVertexPosition(int vertexIDx, double x, double y){
        positionsX[vertexIDx] = x;
        positionsY[vertexIDx] = y;
    }

    public boolean containsEdge(int v, int a){
        for(Integer adj: this.adj(v))
            if(adj == a) return true;

        for(Integer adj: this.adj(a))
            if(adj == v) return true;

        return false;
    }
}
