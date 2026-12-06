package com.serodev.adventofjava.puzzle.Y2026.D01.P01;

import java.util.List;

import org.springframework.stereotype.Component;

import com.serodev.adventofjava.puzzle.Puzzle;
import com.serodev.adventofjava.puzzle.PuzzleMetadata;

@Component
public class Year2026Day01Problem01 implements Puzzle {

    @Override
    public PuzzleMetadata metadata() {
        return new PuzzleMetadata(2026, 01, 01);
    }

    @Override
    public Object solve(List<String> input) {
        return 1000;
    }

}
