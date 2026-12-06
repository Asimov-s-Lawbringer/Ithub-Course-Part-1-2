package Algs.DynamicProgramming;


import Algs.GraphPainting.PaintedEdge;

import java.util.List;

public class FindingAndCountingPaths {
    /**
     *
     * @param start_node
     * @param finish_node
     * @return Возвращается количество возможных путей до конечной точки.
     */
    public static Integer execute_recursive(PaintedNode start_node, PaintedNode finish_node){
        Integer current_known_paths_num = 0;

        if (start_node.name_name.equals(finish_node.name_name)){
            return 1;
        }
        for (PaintedNode current_node : start_node.list_of_neighbors){
            current_known_paths_num += execute_recursive(current_node,finish_node);
        }
        return current_known_paths_num;
    }

}
