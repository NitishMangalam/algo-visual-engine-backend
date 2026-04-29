package com.nitish.algo.api;

import com.nitish.algo.core.graph.GraphService;
import com.nitish.algo.model.TrackExecutionTime;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/graph")
@CrossOrigin(origins = "http://localhost:4200")
public class GraphController {

    private final GraphService graphService;

    public GraphController(GraphService graphService) {
        this.graphService = graphService;
    }

    // 1. Add a Node (City)
    @PostMapping("/node")
    public String addNode(@RequestParam String name) {
        graphService.addNode(name);
        return "City '" + name + "' added to the map.";
    }

    // 2. Add an Edge (Road)
    @PostMapping("/edge")
    public String addEdge(@RequestParam String source,
                          @RequestParam String destination,
                          @RequestParam int weight) {
        graphService.addEdge(source, destination, weight);
        return "Road created from " + source + " to " + destination + " (Weight: " + weight + ")";
    }

    // 3. Find Shortest Path (The Magic)
    @GetMapping("/shortest-path")
    @TrackExecutionTime
    public List<String> getShortestPath(@RequestParam String start,
                                        @RequestParam String end) {
        return graphService.getShortestPath(start, end);
    }
}