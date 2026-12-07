package com.serodev.adventofjava.puzzle.Y2026.D01;

import java.util.HashMap;
import java.util.List;
import org.springframework.stereotype.Component;

import com.serodev.adventofjava.puzzle.Puzzle;
import com.serodev.adventofjava.puzzle.PuzzleMetadata;

@Component
public class Year2026Day01Problem02 implements Puzzle {

    @Override
    public PuzzleMetadata metadata() {
        return new PuzzleMetadata(2026, 01, 02);
    }

    @Override
    public Object solve(List<String> input) {
        HashMap<String, Integer> occurrences = new HashMap<String, Integer>();
        for (String line : input) {
            if (occurrences.putIfAbsent(line, 1) != null) {
                occurrences.replace(line, occurrences.get(line) + 1);
            }
        }

        return occurrences.entrySet()
                .stream()
                .sorted((a, b) -> a.getValue().compareTo(b.getValue()))
                .map(x -> Integer.parseInt(x.getKey()))
                .limit(3)
                .reduce(1, (a, b) -> a * b);
    }
}
