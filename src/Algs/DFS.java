package Algs;

import java.util.List;
import java.util.Map;

public class DFS {
    // (Это чисто визуал)
    Map<String,List<String>> graph = Map.of(
            "A", List.of("B", "D", "E"),
            "B", List.of("A", "C", "D", "E"),
            "C", List.of("B", "F"),
            "D", List.of("A", "B"),
            "E", List.of("A", "B", "F"),
            "F", List.of("C", "E", "G", "H"),
            "G", List.of("F", "H"),
            "H", List.of("F", "G")
    );

    public static void dfs(Graph target_graph,Node start_point){

    }

    public static List<Node> recursiveDFSengine(Graph target_graph, Node target_node, List<Node> visited_nodes){
    visited_nodes.add(target_node);

    for (Node neighbor : target_node.list_of_fellows){
        if (!(visited_nodes.contains(neighbor))){
            recursiveDFSengine(target_graph,neighbor,visited_nodes);
        }
    }
    return visited_nodes;
    }


}
