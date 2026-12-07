package org.console.command;

import org.console.Terminal;

import java.util.List;

public class SaveCommand extends Command {

    public SaveCommand(Terminal terminal) {
        super(terminal);

    }


    @Override
    public String getCommandName() {
        return "SAVE";
    }


    // private CustomerDTO createSource(List<CommandArgument> source) {

    // }


    @Override
    public boolean execute(List<CommandArgument> args) {

        if (args.size() != 2) {
            throw new IllegalArgumentException("Save argument must have 2 arguments");
        }

        String name = args.get(0).toString();
        this.getTerminal().storeValue(name, args.get(1));


        return true;
    }
}
