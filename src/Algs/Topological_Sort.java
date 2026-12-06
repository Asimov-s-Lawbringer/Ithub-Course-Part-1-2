package Algs;

import java.util.*;

//public class Topological_Sort {
//    public static ArrayList<Node> execution(PointedGraph target_graph){
//        List<Node> visited_nodes = new ArrayList<>();
//        Queue<Node> processing_queue = new LinkedList<>();
//        Map<PointedNode,Integer> node_degrees = new HashMap<>();
//
//        //выставляем степени 0 изначально
//        for (PointedNode curr_node : target_graph.list_of_pointed_nodes){
//            node_degrees.put(curr_node,0);
//        }
//
//        //
//        for (PointedNode curr_node : target_graph.list_of_pointed_nodes){
//            for(PointedNode accessory_node : curr_node.list_of_accessory){
//                node_degrees.put(accessory_node, node_degrees.get(accessory_node) + 1);
//            }
//        }
//
//        for (PointedNode curr_node : target_graph.list_of_pointed_nodes){
//            if (node_degrees.containsKey(curr_node) &&  node_degrees.get(curr_node).equals(0)){
//                processing_queue.add(curr_node);
//                while (!(processing_queue.isEmpty())){
//                    // -- у соседей
//                    processing_queue.peek();
//                }
//            }
//        }
//    }
//}
