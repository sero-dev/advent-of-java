package com.serodev.adventofjava.puzzle.Y2026.D03;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.serodev.adventofjava.puzzle.Puzzle;
import com.serodev.adventofjava.puzzle.PuzzleMetadata;

@Component
public class Year2026Day03Problem02 implements Puzzle {

    private static final char TREE = '#';

    @Override
    public PuzzleMetadata metadata() {
        return new PuzzleMetadata(2026, 03, 02);
    }

    @Override
    public Object solve(List<String> input) {
        List<int[]> trees = new ArrayList<>();
        Set<Long> occupied = new HashSet<>();

        for (int row = 0; row < input.size(); row++) {
            String line = input.get(row);
            for (int column = 0; column < line.length(); column++) {
                if (line.charAt(column) == TREE) {
                    trees.add(new int[] { row, column });
                    occupied.add(key(row, column));
                }
            }
        }

        int sideMatches = 0;
        for (int i = 0; i < trees.size(); i++) {
            int[] first = trees.get(i);
            for (int j = i + 1; j < trees.size(); j++) {
                int[] second = trees.get(j);
                int deltaRow = second[0] - first[0];
                int deltaColumn = second[1] - first[1];

                if (occupied.contains(key(first[0] - deltaColumn, first[1] + deltaRow))
                        && occupied.contains(key(second[0] - deltaColumn, second[1] + deltaRow))) {
                    sideMatches++;
                }
                if (occupied.contains(key(first[0] + deltaColumn, first[1] - deltaRow))
                        && occupied.contains(key(second[0] + deltaColumn, second[1] - deltaRow))) {
                    sideMatches++;
                }
            }
        }

        return sideMatches / 4;
    }

    private static long key(int row, int column) {
        return ((long) row << 32) | (column & 0xffffffffL);
    }
}
