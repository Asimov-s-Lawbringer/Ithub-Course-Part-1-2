package Algs;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Graph test_graph = new Graph();
        Node node_A = new Node("A");
        Node node_B = new Node("B");
        Node node_C = new Node("C");
        Node node_D = new Node("D");
        Node node_E = new Node("E");
        Node node_F = new Node("F");
        Node node_G = new Node("G");
        Node node_H = new Node("H");

        node_A.list_of_fellows.addAll(List.of(node_B, node_D, node_E));
        node_B.list_of_fellows.addAll(List.of(node_A, node_C, node_D, node_E));
        node_C.list_of_fellows.addAll(List.of(node_B, node_F));
        node_D.list_of_fellows.addAll(List.of(node_A, node_B));
        node_E.list_of_fellows.addAll(List.of(node_A, node_B, node_F));
        node_F.list_of_fellows.addAll(List.of(node_C, node_E, node_G, node_H));
        node_G.list_of_fellows.addAll(List.of(node_F, node_H));
        node_H.list_of_fellows.addAll(List.of(node_F, node_G));

        test_graph.fillGraph(node_A);
        test_graph.fillGraph(node_B);
        test_graph.fillGraph(node_C);
        test_graph.fillGraph(node_D);
        test_graph.fillGraph(node_E);
        test_graph.fillGraph(node_F);
        test_graph.fillGraph(node_G);
        test_graph.fillGraph(node_H);

        List<Node> visited_nodes = new ArrayList<>();
        System.out.println(DFS.recursiveDFSengine(test_graph,node_A,visited_nodes));

    }
}

