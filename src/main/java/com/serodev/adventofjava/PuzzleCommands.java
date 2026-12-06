package com.serodev.adventofjava;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.core.io.ClassPathResource;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.Option;
import org.springframework.shell.jline.tui.component.flow.ComponentFlow;
import org.springframework.stereotype.Component;

import com.serodev.adventofjava.puzzle.Puzzle;
import com.serodev.adventofjava.puzzle.PuzzleRegister;

@Component
public class PuzzleCommands {

    private final PuzzleRegister register;
    private final ComponentFlow.Builder flowBuilder;

    public PuzzleCommands(PuzzleRegister register, ComponentFlow.Builder flowBuilder) {
        super();
        this.register = register;
        this.flowBuilder = flowBuilder;
    }

    @Command(name = "solve", description = "Solve the problem for the selected year, day and problem set")
    public String sayHello(@Option(longName = "year", shortName = 'y', description = "Puzzle year") Integer year,
            @Option(longName = "day", shortName = 'd', description = "Puzzle day (1-25)") Integer day,
            @Option(longName = "problem", shortName = 'p', description = "Problem number (1-2)") Integer problem) {
        year = year != null ? year : select("year", "Select a year", register.getYears());
        day = day != null ? day : select("day", "Select a day", register.getDays(year));
        problem = problem != null ? problem : select("problem", "Select a problem", register.getProblems(year, day));

        Puzzle puzzle = register.get(year, day, problem);
        List<String> input = readInput(year, day);
        return "%d day %02d problem %d => %s".formatted(year, day, problem, puzzle.solve(input));
    }

    private int select(String key, String message, List<Integer> values) {
        if (values.isEmpty()) {
            throw new IllegalStateException("No registered puzzles match that selection.");
        }
        Map<String, String> items = values.stream()
                .collect(Collectors.toMap(String::valueOf, String::valueOf,
                        (a, b) -> a, LinkedHashMap::new));

        var result = flowBuilder.clone().reset()
                .withSingleItemSelector(key)
                .name(message)
                .selectItems(items)
                .and()
                .build()
                .run();

        return Integer.parseInt(result.getContext().get(key, String.class));
    }

    private List<String> readInput(int year, int day) {
        var resource = new ClassPathResource("input/%d/day%02d.input.txt".formatted(year, day));
        if (!resource.exists()) {
            throw new IllegalStateException("Input file not found: " + resource);
        }
        try (var reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            return reader.lines().toList();
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read " + resource, e);
        }
    }
}
