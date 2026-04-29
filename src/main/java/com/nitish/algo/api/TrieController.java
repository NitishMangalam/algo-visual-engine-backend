package com.nitish.algo.api;

import com.nitish.algo.core.trie.TrieService;
import org.springframework.web.bind.annotation.*;
import com.nitish.algo.model.TrackExecutionTime;
import java.util.List;

@RestController
@RequestMapping("/api/trie")
public class TrieController {
    private final TrieService trieService;

    public  TrieController(TrieService trieService) {
        this.trieService=trieService;
    }
    @PostMapping("/insert")
    public String insert(@RequestParam String word) {
        trieService.insert(word);
        return "Word '" + word + "' inserted successfully!";
    }
    @GetMapping("/search")
    @TrackExecutionTime
    public boolean search(@RequestParam String word) {
        return trieService.search(word);
    }
    @GetMapping("/starts-with")
    public boolean startsWith(@RequestParam String prefix) {
        return trieService.startsWith(prefix);
    }
    @GetMapping("/suggestions")
    @TrackExecutionTime
    public List<String> getSuggestions(@RequestParam String prefix) {
        return trieService.getSuggestions(prefix);
    }



}
