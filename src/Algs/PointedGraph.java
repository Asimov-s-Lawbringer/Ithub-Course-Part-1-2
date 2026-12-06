package Algs;

import java.util.ArrayList;
import java.util.List;

public class PointedGraph extends Graph{
    List<PointedNode> list_of_pointed_nodes = new ArrayList<>();

    public void addEdge(PointedNode from,PointedNode to){
        if (list_of_nodes.contains(from) && list_of_nodes.contains(to)){
            from.list_of_accessory.add(to);
        }
    }

    public void addPointedNode(PointedNode pointedNodeToAdd){
        list_of_pointed_nodes.add(pointedNodeToAdd);
    }
}
