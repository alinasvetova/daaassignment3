import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static class InputStats {
        public int vertices;
        public int edges;
    }

    public static class AlgorithmResult {
        public List<Map<String, Object>> mst_edges;
        public int total_cost;
        public int operations_count;
        public double execution_time_ms;
    }

    public static class GraphResult {
        public int graph_id;
        public InputStats input_stats;
        public AlgorithmResult prim;
        public AlgorithmResult kruskal;
    }

    public static class OutputContainer {
        public List<GraphResult> results;
    }

    private static List<Map<String, Object>> formatEdges(List<Edge> edges) {
        return edges.stream()
                .map(edge -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("from", edge.from);
                    map.put("to", edge.to);
                    map.put("weight", edge.weight);
                    return map;
                })
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        String inputFilePath = "ass_3_input.json";

        ObjectMapper mapper = new ObjectMapper();
        List<GraphResult> allResults = new ArrayList<>();

        try {
            Map<String, List<Graph.GraphInput>> wrapper = mapper.readValue(new File(inputFilePath), new com.fasterxml.jackson.core.type.TypeReference<Map<String, List<Graph.GraphInput>>>() {});
            List<Graph.GraphInput> inputGraphs = wrapper.get("graphs");

            for (Graph.GraphInput input : inputGraphs) {
                Graph graph = new Graph(input);
                GraphResult result = new GraphResult();
                result.graph_id = graph.id;

                result.input_stats = new InputStats();
                result.input_stats.vertices = graph.getVerticesCount();
                result.input_stats.edges = graph.getEdgesCount();

                MSTAlgorithms.MSTResult primRes = MSTAlgorithms.primMST(graph);
                result.prim = new AlgorithmResult();
                result.prim.total_cost = primRes.totalCost;
                result.prim.operations_count = primRes.operationsCount;
                result.prim.execution_time_ms = Math.round(primRes.executionTimeMs * 100.0) / 100.0;
                primRes.mstEdges.sort(Edge::compareTo);
                result.prim.mst_edges = formatEdges(primRes.mstEdges);

                MSTAlgorithms.MSTResult kruskalRes = MSTAlgorithms.kruskalMST(graph);
                result.kruskal = new AlgorithmResult();
                result.kruskal.total_cost = kruskalRes.totalCost;
                result.kruskal.operations_count = kruskalRes.operationsCount;
                result.kruskal.execution_time_ms = Math.round(kruskalRes.executionTimeMs * 100.0) / 100.0;
                kruskalRes.mstEdges.sort(Edge::compareTo);
                result.kruskal.mst_edges = formatEdges(kruskalRes.mstEdges);

                allResults.add(result);
            }

            OutputContainer output = new OutputContainer();
            output.results = allResults;

            mapper.writerWithDefaultPrettyPrinter().writeValue(new File("ass_3_output_generated.json"), output);

            System.out.println("Calculations complete. Results saved to ass_3_output_generated.json");

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error reading/writing JSON file: " + e.getMessage());
        }
    }
}