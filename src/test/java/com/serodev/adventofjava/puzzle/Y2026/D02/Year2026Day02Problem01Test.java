package com.serodev.adventofjava.puzzle.Y2026.D02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("2026 Day 02 Problem 01")
class Year2026Day02Problem01Test {

    private final Year2026Day02Problem01 puzzle = new Year2026Day02Problem01();

    @Test
    @DisplayName("solve should return 11 for instruction set roygbv")
    void solveTestForInput1() {
        List<String> input = List.of("roygbv");

        Object result = puzzle.solve(input);

        assertEquals(11, result);
    }

    @Test
    @DisplayName("solve should return 30 for instruction set vbgyor")
    void solveTestForInput2() {
        List<String> input = List.of("vbgyor");

        Object result = puzzle.solve(input);

        assertEquals(30, result);
    }

    @Test
    @DisplayName("solve should return 35 for instruction set vvvvvv")
    void solveTestForRepeatingInput() {
        List<String> input = List.of("vvvvvv");

        Object result = puzzle.solve(input);

        assertEquals(35, result);
    }
}
