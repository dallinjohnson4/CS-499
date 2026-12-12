package project;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class NameTrie {
    private static class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        Set<String> contactIds = new HashSet<>();
    }

    private final TrieNode root = new TrieNode();

    public void insert(String name, String contactId) {
        if (name == null || contactId == null) return;
        TrieNode current = root;
        for (char ch : name.toLowerCase().toCharArray()) {
            current = current.children.computeIfAbsent(ch, c -> new TrieNode());
            current.contactIds.add(contactId);
        }
    }

    public void remove(String name, String contactId) {
        if (name == null || contactId == null) return;
        TrieNode current = root;
        for (char ch : name.toLowerCase().toCharArray()) {
            TrieNode next = current.children.get(ch);
            if (next == null) return;
            next.contactIds.remove(contactId);
            if (next.contactIds.isEmpty()) {
                current.children.remove(ch);
                return;
            }
            current = next;
        }
    }

    public Set<String> searchPrefix(String prefix) {
        if (prefix == null || prefix.isEmpty()) {
            return Collections.emptySet();
        }
        TrieNode current = root;
        for (char ch : prefix.toLowerCase().toCharArray()) {
            current = current.children.get(ch);
            if (current == null) {
                return Collections.emptySet();
            }
        }
        return Collections.unmodifiableSet(new HashSet<>(current.contactIds));
    }
}
