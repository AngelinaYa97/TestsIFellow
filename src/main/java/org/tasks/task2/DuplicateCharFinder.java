package org.tasks.task2;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharFinder {
    public static void main(String[] args) {
        String word = "Hello";
        Map<Character, Integer> counts = new HashMap<>();

        for (char c : word.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> e : counts.entrySet()) {
            if (e.getValue() > 1) {
                System.out.println(e.getKey());
            }
        }
    }
}
