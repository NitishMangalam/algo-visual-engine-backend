package com.nitish.algo.core.trie;
import com.nitish.algo.model.TrieNode;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TrieService {

    private final TrieNode root;
    public TrieService() {
        this.root=new TrieNode();
    }
    public void insert(String word) {
        TrieNode current = root;
        for (int i = 0; i <word.length() ; i++) {
            char ch=word.charAt(i);
            if (current.getChildren().get(ch)==null) {
                current.getChildren().put(ch,new TrieNode());
            }
            current=current.getChildren().get(ch);
        }
        current.setEndOfWord(true);
    }
public boolean search(String word) {
        TrieNode current=root;

    for (int i = 0; i <word.length() ; i++) {
        char ch= word.charAt(i);
        TrieNode node = current.getChildren().get(ch);

        if(node==null) {
            return false;
        }
        current=node;
    }
    return current.isEndOfWord();
}

public boolean startsWith(String prefix) {
        TrieNode current = root;
    for (int i = 0; i < prefix.length(); i++) {
        char ch=prefix.charAt(i);
        TrieNode node = current.getChildren().get(ch);
        if (node==null) {
            return false;
        }
        current=node;
    }
    return true;
}
public List<String> getSuggestions(String prefix) {
        List<String> suggestions = new ArrayList<>();
        TrieNode current = root;
    for (int i = 0; i < prefix.length() ; i++) {
        char ch = prefix.charAt(i);
        TrieNode node=current.getChildren().get(ch);
        if (node==null) {
            return suggestions;
        }
        current=node;
    }
    findWordsRecursive(current,prefix,suggestions);
    return suggestions;
}
private void findWordsRecursive(TrieNode node,String currentWord,List<String> suggestions) {
      if(node.isEndOfWord()) {
          suggestions.add(currentWord);

      }
      for (Character ch:node.getChildren().keySet()) {
          findWordsRecursive(node.getChildren().get(ch),currentWord+ch, suggestions);
      }
}
}
