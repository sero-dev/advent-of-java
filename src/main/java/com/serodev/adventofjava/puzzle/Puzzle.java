package com.serodev.adventofjava.puzzle;

import java.util.List;

public interface Puzzle {
    PuzzleMetadata metadata();

    Object solve(List<String> input);
}
