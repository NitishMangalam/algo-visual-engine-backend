package com.nitish.algo.model;

import java.util.ArrayList;
import java.util.List;

public class Node {
    private String name;
    private List<Edge> neighbors;

    public Node(String name) {
        this.name=name;
        this.neighbors = new ArrayList<>();
    }
    public void addNeighbor(Edge edge) {
        this.neighbors.add(edge);
    }
    public String getName() {
        return name;
    }
    public List<Edge> getNeighbors() {
        return neighbors;
    }
}
