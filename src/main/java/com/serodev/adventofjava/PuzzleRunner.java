package com.serodev.adventofjava;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PuzzleRunner implements CommandLineRunner {

    Logger logger = LoggerFactory.getLogger(PuzzleRunner.class);

    @Override
    public void run(String... args) throws Exception {
        logger.info("Running PuzzleRunner");

        Arrays.asList(args).stream().forEach(s -> logger.info(s));
    }

}
