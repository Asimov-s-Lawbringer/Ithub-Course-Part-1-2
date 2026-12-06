package Algs.DynamicProgramming;

import Algs.Node;

import java.util.ArrayList;
import java.util.List;

public class PaintedNode extends Node {
    //Integer color_id;
    String name_name;
    List<PaintedNode> list_of_neighbors = new ArrayList<>();
    public PaintedNode(String name, String name_name) {
        super(name);
        this.name_name = name_name;
    }

    public void make_friend(PaintedNode target_node){
        list_of_neighbors.add(target_node);
    }
}
