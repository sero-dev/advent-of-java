package com.serodev.adventofjava.puzzle.Y2026.D03;

import java.util.List;

import org.springframework.stereotype.Component;

import com.serodev.adventofjava.puzzle.Puzzle;
import com.serodev.adventofjava.puzzle.PuzzleMetadata;

@Component
public class Year2026Day03Problem01 implements Puzzle {

    @Override
    public PuzzleMetadata metadata() {
        return new PuzzleMetadata(2026, 03, 01);
    }

    @Override
    public Object solve(List<String> input) {
        int count = 0;

        for (int x = 0; x < input.size() - 1; x++) {
            String row = input.get(x);

            for (int y = 0; y < row.length() - 1; y++) {
                if (row.charAt(y) != '#')
                    continue;

                for (int y1 = y + 1; y1 < row.length(); y1++) {
                    if (row.charAt(y1) != '#')
                        continue;

                    int distance = y1 - y;

                    if (x + distance > input.size() - 1)
                        continue;

                    char bl = input.get(x + distance).charAt(y);
                    char br = input.get(x + distance).charAt(y1);

                    if (bl == '#' && br == '#')
                        count++;
                }
            }
        }
        return count;
    }
}
