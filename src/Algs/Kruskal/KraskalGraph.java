package Algs.Kruskal;

import Algs.Node;

import java.util.ArrayList;
import java.util.List;

public class KraskalGraph {
    List<Edge> edgeList = new ArrayList<>();
    List<Node> nodeList = new ArrayList<>();

    public void addEdges(Edge edgeToAdd){
        edgeList.add(edgeToAdd);
    }

    public void addNodes(Node nodeToAdd){
        nodeList.add(nodeToAdd);
    }

}
