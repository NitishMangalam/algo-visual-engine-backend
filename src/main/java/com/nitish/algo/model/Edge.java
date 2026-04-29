package com.nitish.algo.model;

public class Edge {
    private String source;
    private String destination;
    private int weight;

    // Constructor
    public Edge(String source, String destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    // Getters
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getWeight() { return weight; }
}