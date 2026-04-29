package com.nitish.algo.core.graph;

import com.nitish.algo.model.Edge;
import com.nitish.algo.model.Node;
import java.util.*;
import com.nitish.algo.model.NodeDistance;

public class DijkstraAlgorithm {

    public static List<String> calculate(Map<String, Node> nodes, String start, String end) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> predecessors = new HashMap<>();

        // We use a Diamond Operator here for the PriorityQueue
        PriorityQueue<NodeDistance> pq = new PriorityQueue<>();

        for (String name : nodes.keySet()) {
            distances.put(name, Integer.MAX_VALUE);
        }

        distances.put(start, 0);
        pq.add(new NodeDistance(start, 0));

        while (!pq.isEmpty()) {
            NodeDistance current = pq.poll();
            String u = current.getNodeName();

            if (u.equals(end)) break;
            if (current.getDistance() > distances.get(u)) continue;

            Node currentNode = nodes.get(u);
            for (Edge edge : currentNode.getNeighbors()) {
                String v = edge.getDestination();
                int newDist = distances.get(u) + edge.getWeight();

                if (newDist < distances.get(v)) {
                    distances.put(v, newDist);
                    predecessors.put(v, u);
                    pq.add(new NodeDistance(v, newDist));
                }
            }
        }
        return buildPath(predecessors, end, nodes);
    }

    private static List<String> buildPath(Map<String, String> predecessors, String end, Map<String, Node> nodes) {
        LinkedList<String> path = new LinkedList<>();
        if (!predecessors.containsKey(end) && !nodes.containsKey(end)) return path;

        String step = end;
        path.add(step);
        while (predecessors.containsKey(step)) {
            step = predecessors.get(step);
            path.addFirst(step);
        }
        return path;
    }
}