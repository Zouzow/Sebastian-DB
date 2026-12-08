package org.neezo.commands;

import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.Collections;
import java.util.List;

/**
 * Base abstract implementation of {@link SlashCommand} that stores immutable
 * command metadata (name, description, and options) for concrete command subclasses.
 */
public abstract class AbstractSlashCommand implements SlashCommand {
    private final String name;
    private final String description;
    private final List<OptionData> options;

    /**
     * Constructs a slash command with its core metadata and optional arguments.
     *
     * @param name        the unique lowercase name of the slash command
     * @param description the short description displayed in Discord
     * @param options     zero or more {@link OptionData} parameters accepted by the command
     */
    protected AbstractSlashCommand(String name, String description, OptionData... options) {
        this.name = name;
        this.description = description;
        this.options = List.of(options);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public List<OptionData> getOptions() {
        return Collections.unmodifiableList(options);
    }
}
