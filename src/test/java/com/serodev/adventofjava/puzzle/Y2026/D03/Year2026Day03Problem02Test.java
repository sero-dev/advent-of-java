package com.serodev.adventofjava.puzzle.Y2026.D03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

@DisplayName("2026 Day 03 Problem 02")
class Year2026Day03Problem02Test {

    private final Year2026Day03Problem02 puzzle = new Year2026Day03Problem02();

    @ParameterizedTest(name = "input {index} should return 1")
    @MethodSource("inputsThatReturnOne")
    @DisplayName("solve should return 1 for multiple inputs")
    void solveReturnsOneForMultipleInputs(List<String> input) {
        Object result = puzzle.solve(input);

        assertEquals(1, result);
    }

    @ParameterizedTest(name = "input {index} should return 6")
    @MethodSource("inputsThatReturnSix")
    @DisplayName("solve should return 6 for multiple inputs")
    void solveReturnsSixForMultipleInputs(List<String> input) {
        Object result = puzzle.solve(input);

        assertEquals(6, result);
    }

    @ParameterizedTest(name = "input {index} should return 5")
    @MethodSource("inputsThatReturnFive")
    @DisplayName("solve should return 5 for multiple inputs")
    void solveReturnsFiveForMultipleInputs(List<String> input) {
        Object result = puzzle.solve(input);

        assertEquals(5, result);
    }

    @ParameterizedTest(name = "input {index} should return 196")
    @MethodSource("inputsThatReturn196")
    @DisplayName("solve should return 196 for multiple inputs")
    void solveReturns196ForMultipleInputs(List<String> input) {
        Object result = puzzle.solve(input);

        assertEquals(196, result);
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
                        ".#...",
                        "....#",
                        ".....",
                        "#....",
                        "...#."),
                List.of(
                        "..#..",
                        ".....",
                        "#...#",
                        ".....",
                        "..#.."),
                List.of(
                        "....#..",
                        ".......",
                        "#......",
                        ".......",
                        "......#",
                        ".......",
                        "..#...."));
    }

    private static Stream<List<String>> inputsThatReturnSix() {
        return Stream.of(
                List.of(
                        "#..#..#",
                        ".......",
                        ".......",
                        "#..#..#",
                        ".......",
                        ".......",
                        "#..#..#"),
                List.of(
                        "..#....",
                        "....#..",
                        ".#....#",
                        "...#...",
                        "#....#.",
                        "..#....",
                        "....#.."));
    }

    private static Stream<List<String>> inputsThatReturnFive() {
        return Stream.of(
                List.of(
                        "#.###",
                        ".##.#",
                        "##.##",
                        ".#.#.",
                        ".##.#"));
    }

    private static Stream<List<String>> inputsThatReturn196() {
        return Stream.of(
                List.of(
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######",
                        "#######"));
    }
}
