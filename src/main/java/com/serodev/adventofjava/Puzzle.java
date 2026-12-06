package com.serodev.adventofjava;

import java.util.List;

public interface Puzzle {
    int year();

    int day();

    int part();

    Object solve(List<String> input);
}