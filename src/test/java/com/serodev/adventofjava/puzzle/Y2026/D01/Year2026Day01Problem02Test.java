package com.serodev.adventofjava.puzzle.Y2026.D01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("2026 Day 01 Problem 02")
class Year2026Day01Problem02Test {

    private final Year2026Day01Problem02 puzzle = new Year2026Day01Problem02();

    @Test
    @DisplayName("solve should return product of bottom occurring numbers in list")
    void solveTest() {
        List<String> input = List.of(
                "57", "57", "55", "57", "76", "78", "57",
                "45", "43", "78", "43", "76", "43", "78",
                "57", "45", "57", "76", "43", "43", "76");

        Object result = puzzle.solve(input);

        assertEquals(193050, result);
    }
}
