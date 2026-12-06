package Algs;

import java.util.HashMap;

public class WeightedGraph extends Graph{
    HashMap<Node, HashMap<Node,Integer>> hash_nodes_with_fellows = new HashMap<>();

    public void fillGraph(Node node_to_add, HashMap<Node,Integer> hash_list_of_fellows){
        hash_nodes_with_fellows.put(node_to_add,hash_list_of_fellows);
    }
}
