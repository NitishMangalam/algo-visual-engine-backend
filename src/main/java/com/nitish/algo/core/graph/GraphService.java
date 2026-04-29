package com.nitish.algo.core.graph;
import com.nitish.algo.model.Edge;
import com.nitish.algo.model.Node;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GraphService {
    private final Map<String,Node> nodes;

    public GraphService() {
        this.nodes=new HashMap<>();
    }

    public void addNode(String name) {
        if (!nodes.containsKey(name)) {
            nodes.put(name, new Node(name));
        }
    }

    public void addEdge(String sourceName, String destinationName, int weight) {
        // Ensure both nodes exist before connecting them
        addNode(sourceName);
        addNode(destinationName);

        Node sourceNode = nodes.get(sourceName);
        Edge newEdge = new Edge(sourceName, destinationName, weight);

        // Tell the source city about its new road
        sourceNode.addNeighbor(newEdge);
    }

    public Map<String, Node> getNodes() {
        return nodes;
    }
    class NodeDistance implements Comparable<NodeDistance> {
        private final String nodeName;
        private final int distance;

        public NodeDistance(String nodeName, int distance) {
            this.nodeName = nodeName;
            this.distance = distance;
        }

        public String getNodeName() { return nodeName; }
        public int getDistance() { return distance; }

        @Override
        public int compareTo(NodeDistance other) {
            return Integer.compare(this.distance, other.distance);
        }
    }
    public List<String> getShortestPath(String start, String end) {
        // We delegate the "Math" to the Algorithm class
        return DijkstraAlgorithm.calculate(this.nodes, start, end);
    }
}
