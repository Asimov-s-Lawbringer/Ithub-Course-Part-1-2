package Algs.Kruskal;

import Algs.Node;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

//public class KruskalEngine {
//    //TODO void -> collections
//    public static List<Edge> execute(KraskalGraph targetGraph){
//        List<Edge> finalResults = new ArrayList<>();
//
//        List<Edge> temporary_ordered_result = targetGraph.edgeList.stream()
//                .sorted(Comparator.comparing(Edge::getWeight))
//                .toList();
//
//        Edge AllFatherEdge = temporary_ordered_result.getFirst();
//        Node AllFatherNode = AllFatherEdge.getFrom();
//
//        DisjoinedSet disjoinedSet = new DisjoinedSet(AllFatherNode);
//
//        //TODO -> это плохо кончится, нужен clone
//        Iterator<Edge> edgeIterator = targetGraph.edgeList.iterator();
//        finalResults.add(AllFatherEdge);
//
//        while (edgeIterator.hasNext()){
//            Edge curr_edge = edgeIterator.next();
//
////            if (curr_edge.)
//        }
//    }
//}
