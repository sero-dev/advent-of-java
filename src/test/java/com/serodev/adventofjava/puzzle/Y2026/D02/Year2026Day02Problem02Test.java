package com.serodev.adventofjava.puzzle.Y2026.D02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("2026 Day 01 Problem 02")
class Year2026Day02Problem02Test {

    private final Year2026Day02Problem02 puzzle = new Year2026Day02Problem02();

    @Test
    @DisplayName("solve should return 33 for instruction set vrvbvg")
    void solveTestForInput1() {
        List<String> input = List.of("vrvbvg");

        Object result = puzzle.solve(input);

        assertEquals(33, result);
    }

    @Test
    @DisplayName("solve should return 55 for instruction set groovyyoyo")
    void solveTestForInput2() {
        List<String> input = List.of("groovyyoyo");

        Object result = puzzle.solve(input);

        assertEquals(55, result);
    }

    @Test
    @DisplayName("solve should return 103 for instruction set roygbvroygbvroygbv")
    void solveTestForRepeatingInput() {
        List<String> input = List.of("roygbvroygbvroygbv");

        Object result = puzzle.solve(input);

        assertEquals(103, result);
    }
}
