package Algs;

import java.util.ArrayList;
import java.util.List;

public class PointedNode extends Node{
    List<PointedNode> list_of_accessory = new ArrayList<>();
    //public int degree; вынес в Мапу..

    public PointedNode(String name) {
        super(name);
    }
}
