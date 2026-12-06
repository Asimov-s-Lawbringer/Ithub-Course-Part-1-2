package Algs.Kruskal;

import Algs.Node;

import java.util.Objects;

public class Edge {
    private Node From;
    private Node To;
    private Integer Weight;

    public Edge(Node from, Node to, Integer weight) {
        From = from;
        To = to;
        Weight = weight;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Edge edge = (Edge) o;
        return Objects.equals(Weight, edge.Weight);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(Weight);
    }

    public Node getFrom() {
        return From;
    }

    public void setFrom(Node from) {
        From = from;
    }

    public Node getTo() {
        return To;
    }

    public void setTo(Node to) {
        To = to;
    }

    public Integer getWeight() {
        return Weight;
    }

    public void setWeight(Integer weight) {
        Weight = weight;
    }
}
