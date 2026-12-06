package Algs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

//public class Prim_MST_Alg {
//    static List<Node> list_of_visited_Nodes = new ArrayList<>();
//    static HashMap<Node, HashMap<Node,Integer>> mst_nodes_result_TREE;
//    static PriorityQueue<HashMap<Node,Integer>> priorityQueue = new PriorityQueue<>();
//    public static  HashMap<Node, HashMap<Node,Integer>>  execute(WeightedGraph target_graph, Node start_node){
//        list_of_visited_Nodes.add(start_node);
//        while (list_of_visited_Nodes.size() != target_graph.hash_nodes_with_fellows.size() || !target_graph.hash_nodes_with_fellows.keySet().containsAll(list_of_visited_Nodes)){
//            for (Node current_fellow : start_node.list_of_fellows){
//                if (!list_of_visited_Nodes.contains(current_fellow)){
//
//                    priorityQueue.add(target_graph.hash_nodes_with_fellows.get(current_fellow));
//                    // тут не феллоу, тут Сет из хемшапы во главе с ним из графа
//
//                }
//            }
//        }
//    }
//}
