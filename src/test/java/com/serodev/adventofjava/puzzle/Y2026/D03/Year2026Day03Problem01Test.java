package com.serodev.adventofjava.puzzle.Y2026.D03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("2026 Day 03 Problem 01")
class Year2026Day03Problem01Test {

    private final Year2026Day03Problem01 puzzle = new Year2026Day03Problem01();

    @ParameterizedTest(name = "input {index} should return 1")
    @MethodSource("inputsThatReturnOne")
    @DisplayName("solve should return 1 for multiple inputs")
    void solveReturnsOneForMultipleInputs(List<String> input) {
        Object result = puzzle.solve(input);

        assertEquals(1, result);
    }

    @ParameterizedTest(name = "input {index} should return 2")
    @MethodSource("inputsThatReturnTwo")
    @DisplayName("solve should return 2 for multiple inputs")
    void solveReturnsTwoForMultipleInputs(List<String> input) {
        Object result = puzzle.solve(input);

        assertEquals(2, result);
    }

    @ParameterizedTest(name = "input {index} should return 5")
    @MethodSource("inputsThatReturnFive")
    @DisplayName("solve should return 5 for multiple inputs")
    void solveReturnsFiveForMultipleInputs(List<String> input) {
        Object result = puzzle.solve(input);

        assertEquals(5, result);
    }

    @ParameterizedTest(name = "input {index} should return 30")
    @MethodSource("inputsThatReturnThirty")
    @DisplayName("solve should return 30 for multiple inputs")
    void solveReturnsThirtyForMultipleInputs(List<String> input) {
        Object result = puzzle.solve(input);

        assertEquals(30, result);
    }

    private static Stream<List<String>> inputsThatReturnOne() {
        return Stream.of(
                List.of(
                        "#...#",
                        ".....",
                        ".....",
                        ".....",
                        "#...#"),
                List.of(
                        ".#..#",
                        ".....",
                        ".....",
                        ".#..#",
                        "....."),
                List.of(
                        ".....",
                        ".....",
                        ".##..",
                        ".##..",
                        "....."),
                List.of(
                        "#.###",
                        ".##.#",
                        "##.##",
                        ".#.#.",
                        ".##.#"));
    }

    private static Stream<List<String>> inputsThatReturnTwo() {
        return Stream.of(
                List.of(
                        "#..#",
                        ".##.",
                        ".##.",
                        "#..#"),
                List.of(
                        "#...#",
                        ".....",
                        "..#.#",
                        ".....",
                        "#.#.#"),
                List.of(
                        "#...#..",
                        ".......",
                        "..#...#",
                        ".......",
                        "#...#..",
                        ".......",
                        "..#...#"),
                List.of(
                        ".##..",
                        ".##.#",
                        ".....",
                        "#.##.",
                        "..##."));
    }

    private static Stream<List<String>> inputsThatReturnFive() {
        return Stream.of(
                List.of(
                        "#.#.#",
                        ".....",
                        "#.#.#",
                        ".....",
                        "#.#.#"));
    }

    private static Stream<List<String>> inputsThatReturnThirty() {
        return Stream.of(
                List.of(
                        "#####",
                        "#####",
                        "#####",
                        "#####",
                        "#####"));
    }
}
