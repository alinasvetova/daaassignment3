import java.util.*;

public class Graph {
    public final int id;
    public final List<String> nodes;
    public final List<Edge> edges;

    private final Map<String, List<Edge>> adjList = new HashMap<>();

    public static class GraphInput {
        public int id;
        public List<String> nodes;
        public List<EdgeInput> edges;
    }

    public static class EdgeInput {
        public String from;
        public String to;
        public int weight;
    }

    public Graph(GraphInput input) {
        this.id = input.id;
        this.nodes = input.nodes;
        this.edges = new ArrayList<>();

        for (EdgeInput edgeInput : input.edges) {
            Edge edge = new Edge(edgeInput.from, edgeInput.to, edgeInput.weight);
            this.edges.add(edge);

            adjList.computeIfAbsent(edge.from, k -> new ArrayList<>()).add(edge);
            adjList.computeIfAbsent(edge.to, k -> new ArrayList<>()).add(edge);
        }
    }

    public List<Edge> getEdgesFromNode(String node) {
        return adjList.getOrDefault(node, Collections.emptyList());
    }

    public int getVerticesCount() {
        return nodes.size();
    }

    public int getEdgesCount() {
        return edges.size();
    }
}