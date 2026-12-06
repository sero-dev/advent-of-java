package com.serodev.adventofjava.puzzle;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.stereotype.Component;

@Component
public class PuzzleRegister {

    private final Map<PuzzleMetadata, Puzzle> puzzles = new HashMap<>();

    public PuzzleRegister(List<Puzzle> implementations) {
        implementations.forEach(this::register);
    }

    private void register(Puzzle puzzle) {
        var key = puzzle.metadata();

        if (puzzles.putIfAbsent(key, puzzle) != null) {
            throw new IllegalStateException("Duplicate puzzle: " + key);
        }
    }

    public Puzzle get(int year, int day, int problem) {
        return Optional.ofNullable(puzzles.get(new PuzzleMetadata(year, day, problem)))
                .orElseThrow(() -> new NoSuchElementException("Puzzle not found"));
    }

    public List<Integer> getYears() {
        return puzzles.keySet().stream()
                .map(PuzzleMetadata::year)
                .distinct()
                .sorted()
                .toList();
    }

    public List<Integer> getDays(int year) {
        return puzzles.keySet().stream()
                .filter(key -> key.year() == year)
                .map(PuzzleMetadata::day)
                .distinct()
                .sorted()
                .toList();
    }

    public List<Integer> getProblems(int year, int day) {
        return puzzles.keySet().stream()
                .filter(key -> key.year() == year)
                .filter(key -> key.day() == day)
                .map(PuzzleMetadata::problem)
                .sorted()
                .toList();
    }

    public int count() {
        return this.puzzles.size();
    }

    public boolean isEmpty() {
        return this.puzzles.isEmpty();
    }

}
