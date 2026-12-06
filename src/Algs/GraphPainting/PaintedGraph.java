package Algs.GraphPainting;

import Algs.Graph;

import java.util.ArrayList;
import java.util.List;

public class PaintedGraph {
    List<PaintedNode> list_of_painted_nodes = new ArrayList<>();
    List<PaintedEdge> list_of_painted_edges = new ArrayList<>();

    public void fill_painted_graph_edge(PaintedEdge painted_edge_to_add){
        list_of_painted_edges.add(painted_edge_to_add);
    }

    public void fill_painted_graph_nodes(PaintedNode painted_node_to_add){
        list_of_painted_nodes.add(painted_node_to_add);
    }
}
