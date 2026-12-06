package Algs.Kruskal;

import Algs.Node;

import java.util.HashMap;

public class DisjoinedSet {
    Node AllFatherNode;

    //Documentation:
    //Key NODE Value PARENT
    HashMap<Node, Node> disjoinedSetMap = new HashMap<>();

    public DisjoinedSet(Node allFatherNode) {
        AllFatherNode = allFatherNode;
        //TODO always empty?
        disjoinedSetMap.replaceAll((key,value) -> AllFatherNode);
    }

    public Node findParent(Node target_node){
            return disjoinedSetMap.get(target_node);
    }

    public void union(Node nodeToConnect){
        disjoinedSetMap.put(nodeToConnect,AllFatherNode);
    }

}
