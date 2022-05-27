package JavaFx_Graph;

import edu.princeton.cs.algs4.In;
import javafx.event.ActionEvent;
import javafx.scene.Group;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;

public class Controller {

    protected static final int GROUP_MARGIN = 10;

    private GeoGraph gG;
    public Group graphGroup;
    private double radius = 10;

    public void createGraphGroup(){

        graphGroup.getChildren().clear();

        for(int i=0; i <gG.V(); i++){
            System.out.println(i);
            Circle c = new Circle(gG.getVertexPosX(i), gG.getVertexPosY(i), radius);
            c.setFill(Color.WHITE);

            StackPane stack = new StackPane();
            stack.setLayoutX(gG.getVertexPosX(i) - radius);
            stack.setLayoutY(gG.getVertexPosY(i) - radius);
            stack.getChildren().addAll(c, new Text(i + ""));

            graphGroup.getChildren().add(stack);

            if(gG.E() > 0){
                for(Integer adj: gG.adj(i)) {
                    Line line = new Line(gG.getVertexPosX(i), gG.getVertexPosY(i), gG.getVertexPosX(adj), gG.getVertexPosY(adj));
                    graphGroup.getChildren().add(line);
                }
            }
        }
    }

    private void createNewGraph(In in){
            gG = new GeoGraph(in);
    }

    public void handleStartEventAction(ActionEvent actionEvent) {
        try {
            In infile = new In("/Data/Graph.txt");
            createNewGraph(infile);
            infile.close();
            createGraphGroup();
        }catch(NumberFormatException e){
            e.printStackTrace();
        }
    }

}
