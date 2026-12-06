package Algs;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Node {
    String name; //A
    List<Node> list_of_fellows = new ArrayList<>(); //[B,C,D]
    NodeStatus nodeStatus = NodeStatus.NOT_VISITED;
    //<Node>previous_node ?

    public Node(String name) {
        this.name = name;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return Objects.equals(name, node.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public String toString() {
        return "Node{" +
                "name='" + name + '\'' +
                '}';
    }
}
