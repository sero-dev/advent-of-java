package com.serodev.adventofjava;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.shell.jline.tui.component.flow.ComponentFlow;

import com.serodev.adventofjava.puzzle.PuzzleRegister;

@Component
public class PuzzleRunner implements CommandLineRunner {

    private static Logger logger = LoggerFactory.getLogger(PuzzleRunner.class);
    private final ComponentFlow.Builder componentFlowBuilder;
    private final PuzzleRegister register;

    public PuzzleRunner(PuzzleRegister register, ComponentFlow.Builder componentFlowBuilder) {
        this.register = register;
        this.componentFlowBuilder = componentFlowBuilder;
        super();
    }

    @Override
    public void run(String... args) throws Exception {
        Map<String, String> options = Map.of(
                "Create New Project", "create",
                "Import Existing", "import",
                "Exit", "exit");

        ComponentFlow flow = componentFlowBuilder.clone().reset()
                .withSingleItemSelector("action")
                .name("What would you like to do?")
                .selectItems(options)
                .and()

                .withStringInput("targetName")
                .name("Enter project name:")
                .defaultValue("my-service")
                .and()

                .build();

        ComponentFlow.ComponentFlowResult result = flow.run();

        String action = result.getContext().get("action", String.class);
        String name = result.getContext().get("targetName", String.class);

        System.out.printf("Running '%s' on '%s'...%n", action, name);
        // App automatically exits when run() finishes
    }
}
