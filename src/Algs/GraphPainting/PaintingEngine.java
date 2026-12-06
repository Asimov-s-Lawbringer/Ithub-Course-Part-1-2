package Algs.GraphPainting;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.Random;

public class PaintingEngine {
    {
        List<Integer> available_colors = IntStream.rangeClosed(0,100)
                .boxed()
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public void execute(PaintedGraph target_painted_graph){
        Random random_picker = new Random();

        Integer random_painted_node_number = random_picker.nextInt(100);

        PaintedNode random_painted_node = target_painted_graph.list_of_painted_nodes.get(random_painted_node_number);

//        for (PaintedNode current_painted_node : target_painted_graph.list_of_painted_nodes){
//            if (current_painted_node)
//        }

    }
}
