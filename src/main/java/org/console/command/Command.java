package org.console.command;

import org.console.Terminal;

import java.util.List;

public abstract class Command {

    protected Terminal terminal;


    public Command(Terminal terminal) {
        this.terminal = terminal;
    }


    public Terminal getTerminal() {
        return this.terminal;
    }

    public abstract String getCommandName();


    public abstract boolean execute(List<CommandArgument> args);


}
