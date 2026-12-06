package Algs.GraphPainting;

import Algs.Node;

public class PaintedNode extends Node {
    Integer color_id;

    public PaintedNode(String name, Integer color_id) {
        super(name);
        this.color_id = color_id;
    }

}
