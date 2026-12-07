package com.serodev.adventofjava.puzzle.Y2026.D02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.serodev.adventofjava.puzzle.Puzzle;
import com.serodev.adventofjava.puzzle.PuzzleMetadata;

@Component
public class Year2026Day02Problem02 implements Puzzle {

    @Override
    public PuzzleMetadata metadata() {
        return new PuzzleMetadata(2026, 02, 02);
    }

    @Override
    public Object solve(List<String> input) {
        char[] instructionSet = maximizeDistance(input.get(0).toCharArray());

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

    private char[] maximizeDistance(char[] instructionSet) {
        char[] newInstructionSet = new char[instructionSet.length];
        HashMap<Character, Integer> occurrences = new HashMap<Character, Integer>();
        for (char instruction : instructionSet) {
            if (occurrences.putIfAbsent(instruction, 1) != null) {
                occurrences.replace(instruction, occurrences.get(instruction) + 1);
            }
        }

        int index = 0;
        for (int i = 0; i < occurrences.getOrDefault('r', 0); i++)
            newInstructionSet[index++] = 'r';
        for (int i = 0; i < occurrences.getOrDefault('v', 0); i++)
            newInstructionSet[index++] = 'v';
        for (int i = 0; i < occurrences.getOrDefault('b', 0); i++)
            newInstructionSet[index++] = 'b';
        for (int i = 0; i < occurrences.getOrDefault('g', 0); i++)
            newInstructionSet[index++] = 'g';
        for (int i = 0; i < occurrences.getOrDefault('y', 0); i++)
            newInstructionSet[index++] = 'y';
        for (int i = 0; i < occurrences.getOrDefault('o', 0); i++)
            newInstructionSet[index++] = 'o';
        return newInstructionSet;
    }
}
