package Algs;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Dijkstra_alg {
//    public static Map<Node,Integer> execute(Graph target_graph, Node start_node){
//
//        Map<Node,Integer> list_of_targeted_nodes = new HashMap<>();
//
//        for (Node curr_node : target_graph.list_of_nodes){
//            list_of_targeted_nodes.put(curr_node,2147483647); //кладем максимальные значение
//        }
//
//        list_of_targeted_nodes.put(start_node,0); //перезаписываем стартовую как ноль
//
//        PriorityQueue<Node> unvisited_nodes = new PriorityQueue<>(Comparator.comparingInt(list_of_targeted_nodes::get));
//
//        for (int i =0; i < list_of_targeted_nodes.size();i++){
//            Node current_Node = unvisited_nodes.poll();
//            assert current_Node != null;
//            for (Node current_fellow : current_Node.list_of_fellows){
//                if (unvisited_nodes.contains(current_fellow)){
//                     if (list_of_targeted_nodes.get(current_fellow) < )
//                }
//            }
//        }
//    }
}
