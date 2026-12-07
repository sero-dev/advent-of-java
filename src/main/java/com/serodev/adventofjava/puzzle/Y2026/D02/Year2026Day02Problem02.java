package com.serodev.adventofjava.puzzle.Y2026.D02;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.serodev.adventofjava.puzzle.Puzzle;
import com.serodev.adventofjava.puzzle.PuzzleMetadata;

@Component
public class Year2026Day02Problem02 implements Puzzle {

    private static Map<Character, Integer> positions = new HashMap<>(Map.of(
            'r', 0,
            'o', 1,
            'y', 2,
            'g', 3,
            'b', 4,
            'v', 5));

    @Override
    public PuzzleMetadata metadata() {
        return new PuzzleMetadata(2026, 02, 02);
    }

    @Override
    public Object solve(List<String> input) {
        char[] instructionSet = reorderForMaxDistance(input.get(0).toCharArray());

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

    private char[] reorderForMaxDistance(char[] instructionSet) {
        char[] newInstructionSet = new char[instructionSet.length];
        HashMap<Character, Integer> occurrences = new HashMap<Character, Integer>();
        for (char instruction : instructionSet) {
            occurrences.merge(instruction, 1, Integer::sum);
        }

        int index = 0;
        for (char color : new char[] { 'r', 'v', 'b', 'g', 'y', 'o' }) {
            for (int i = 0; i < occurrences.getOrDefault(color, 0); i++) {
                newInstructionSet[index++] = color;
            }
        }
        return newInstructionSet;
    }
}
