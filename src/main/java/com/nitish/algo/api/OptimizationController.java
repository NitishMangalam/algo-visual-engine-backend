package com.nitish.algo.api;

import com.nitish.algo.core.dp.KnapsackService;
import com.nitish.algo.model.Item;
import com.nitish.algo.model.TrackExecutionTime;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/optimize")
@CrossOrigin(origins = "http://localhost:4200")
public class OptimizationController {

    private final KnapsackService knapsackService;

    public OptimizationController(KnapsackService knapsackService) {
        this.knapsackService = knapsackService;
    }

    @PostMapping("/knapsack")
    @TrackExecutionTime
    public String solve(@RequestParam int capacity, @RequestBody List<Item> items) {
        int maxValue = knapsackService.solveKnapsack(capacity, items);
        return "The maximum value you can carry is: $" + maxValue;
    }
}