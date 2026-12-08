package org.neezo.commands;

import net.dv8tion.jda.api.interactions.commands.build.OptionData;

import java.util.Collections;
import java.util.List;

public abstract class AbstractSlashCommand implements SlashCommand {
    private final String name;
    private final String description;
    private final List<OptionData> options;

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
