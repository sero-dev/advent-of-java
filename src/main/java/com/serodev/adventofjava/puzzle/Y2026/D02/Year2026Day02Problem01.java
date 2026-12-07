package com.serodev.adventofjava.puzzle.Y2026.D02;

import java.util.HashMap;
import java.util.List;
import org.springframework.stereotype.Component;

import com.serodev.adventofjava.puzzle.Puzzle;
import com.serodev.adventofjava.puzzle.PuzzleMetadata;

@Component
public class Year2026Day02Problem01 implements Puzzle {

    @Override
    public PuzzleMetadata metadata() {
        return new PuzzleMetadata(2026, 02, 01);
    }

    @Override
    public Object solve(List<String> input) {
        char[] instructionSet = input.get(0).toCharArray();
        HashMap<Character, Integer> positions = new HashMap<>();
        positions.put('r', 0);
        positions.put('o', 1);
        positions.put('y', 2);
        positions.put('g', 3);
        positions.put('b', 4);
        positions.put('v', 5);

        int current = 0;
        int distance = 0;
        for (char instruction : instructionSet) {
            int next = positions.get(instruction);
            if (current < next) {
                distance += next - current;
            } else if (current > next) {
                distance += 6 - current + next;
            } else {
                distance += 6;
            }
            current = next;
        }

        return distance;
    }
}
