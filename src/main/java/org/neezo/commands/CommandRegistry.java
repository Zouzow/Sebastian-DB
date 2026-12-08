package org.neezo.commands;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CommandRegistry {
    private final Map<String, SlashCommand> commands = new HashMap<>();

    public void registerAll(SlashCommand... slashCommands) {
        for (SlashCommand slashCommand : slashCommands) {
            commands.put(slashCommand.getName().toLowerCase(), slashCommand);
        }
    }

    public Map<String, SlashCommand> getCommands() {
        return Collections.unmodifiableMap(commands);
    }
}
