import java.util.*;

public class MSTAlgorithms {

    public static class MSTResult {
        public List<Edge> mstEdges = new ArrayList<>();
        public int totalCost = 0;
        public int operationsCount = 0;
        public double executionTimeMs = 0.0;
    }

    public static MSTResult kruskalMST(Graph graph) {
        MSTResult result = new MSTResult();
        long startTime = System.nanoTime();

        List<Edge> sortedEdges = new ArrayList<>(graph.edges);
        Collections.sort(sortedEdges);
        result.operationsCount += sortedEdges.size() * Math.log(sortedEdges.size()) / Math.log(2);

        DSU dsu = new DSU(graph.nodes);

        for (Edge edge : sortedEdges) {
            if (result.mstEdges.size() == graph.getVerticesCount() - 1) break;

            String u = edge.from;
            String v = edge.to;

            if (dsu.find(u).equals(dsu.find(v)) == false) {
                dsu.union(u, v);
                result.mstEdges.add(edge);
                result.totalCost += edge.weight;
            }
            result.operationsCount++;
        }

        result.operationsCount += dsu.operationsCount;
        result.executionTimeMs = (System.nanoTime() - startTime) / 1_000_000.0;
        return result;
    }

    public static MSTResult primMST(Graph graph) {
        MSTResult result = new MSTResult();
        long startTime = System.nanoTime();

        String startNode = graph.nodes.get(0);

        PriorityQueue<Edge> pq = new PriorityQueue<>();

        Set<String> visited = new HashSet<>();

        visited.add(startNode);
        result.operationsCount++;

        for (Edge edge : graph.getEdgesFromNode(startNode)) {
            pq.add(edge);
            result.operationsCount++;
        }

        while (!pq.isEmpty() && result.mstEdges.size() < graph.getVerticesCount() - 1) {
            Edge edge = pq.poll();
            result.operationsCount++;

            String u = edge.from;
            String v = edge.to;
            String nextNode = visited.contains(u) ? v : u;

            if (visited.contains(nextNode)) {
                result.operationsCount++;
                continue;
            }

            visited.add(nextNode);
            result.mstEdges.add(edge);
            result.totalCost += edge.weight;
            result.operationsCount += 2;

            for (Edge nextEdge : graph.getEdgesFromNode(nextNode)) {
                String neighbor = nextEdge.from.equals(nextNode) ? nextEdge.to : nextEdge.from;

                if (!visited.contains(neighbor)) {
                    pq.add(nextEdge);
                    result.operationsCount++;
                }
            }
        }

        result.executionTimeMs = (System.nanoTime() - startTime) / 1_000_000.0;
        return result;
    }
}