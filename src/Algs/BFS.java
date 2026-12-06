package Algs;

import java.util.List;
import java.util.Map;

public class BFS {
    Map<String, List<String>> graph = Map.of(
            "A", List.of("B", "D", "E"),
            "B", List.of("A", "C", "D", "E"),
            "C", List.of("B", "F"),
            "D", List.of("A", "B"),
            "E", List.of("A", "B", "F"),
            "F", List.of("C", "E", "G", "H"),
            "G", List.of("F", "H"),
            "H", List.of("F", "G")
    );


}
