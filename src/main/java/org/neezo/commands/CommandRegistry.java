package org.neezo.commands;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Central registry that stores and exposes all active {@link SlashCommand}
 * instances indexed by their lowercase command name.
 */
public class CommandRegistry {
    private final Map<String, SlashCommand> commands = new HashMap<>();

    /**
     * Registers one or more slash commands into the registry, indexing each
     * command by its lowercase name.
     *
     * @param slashCommands the slash command instances to register
     */
    public void registerAll(SlashCommand... slashCommands) {
        for (SlashCommand slashCommand : slashCommands) {
            commands.put(slashCommand.getName().toLowerCase(), slashCommand);
        }
    }

    /**
     * Returns an unmodifiable view of all registered slash commands mapped
     * by their lowercase name.
     *
     * @return an unmodifiable map of command names to {@link SlashCommand} instances
     */
    public Map<String, SlashCommand> getCommands() {
        return Collections.unmodifiableMap(commands);
    }
}
