package com.serodev.adventofjava;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.serodev.adventofjava.puzzle.PuzzleRegister;

@Component
public class PuzzleRunner implements CommandLineRunner {

    private static Logger logger = LoggerFactory.getLogger(PuzzleRunner.class);
    private final PuzzleRegister register;

    public PuzzleRunner(PuzzleRegister register) {
        this.register = register;
        super();
    }

    @Override
    public void run(String... args) throws Exception {
        logger.info("Running PuzzleRunner");
        logger.info("{} puzzle(s) solutions found", register.count());
    }
}
