package com.nitish.algo.model;

// We implement Comparable so the PriorityQueue knows how to sort by distance
public class NodeDistance implements Comparable<NodeDistance> {
    private final String nodeName;
    private final int distance;

    public NodeDistance(String nodeName, int distance) {
        this.nodeName = nodeName;
        this.distance = distance;
    }

    public String getNodeName() {
        return nodeName;
    }

    public int getDistance() {
        return distance;
    }

    @Override
    public int compareTo(NodeDistance other) {
        // This ensures the PriorityQueue always gives us the SMALLEST distance first
        return Integer.compare(this.distance, other.distance);
    }
}