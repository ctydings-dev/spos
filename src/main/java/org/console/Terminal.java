package org.console;

import org.console.command.Command;
import org.console.command.CommandArgument;
import org.console.command.StringCommandArgument;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Terminal {


    private Map<String, Object> saved;

    private Map<String, Command> commands;

    private static final String LAST_NAME = "last";


    public Terminal() {
        this.saved = new HashMap();
        this.commands = new HashMap();
    }


    public void addCommand(Command command) {
        this.commands.put(command.getCommandName().trim().toUpperCase(), command);
    }


    protected List<CommandArgument> getArgs(LineElementList source) {

        List<CommandArgument> args = new ArrayList<>();

        for (LineElement element : source.getElements()) {

            String value = element.toString();

            if (element.isQuote() == false) {
                if (this.hasValue(value) == true) {

                    args.add(this.getValue(value));
                    continue;
                }
            }


            args.add(new StringCommandArgument(element.toString()));


        }
        return args;
    }


    public void println(String out) {

    }


    public void print(String out) {

    }

    public void executeCmd(LineCommand cmd) {
        Command toExecute = this.commands.get(cmd.getName().trim().toUpperCase());
        toExecute.execute(getArgs(cmd.getArgs()));
    }


    public CommandArgument getValue(String name) {
        name = name.trim().toUpperCase();
        return new CommandArgument(this.saved.get(name));

    }

    public CommandArgument getLastValue() {
        return this.getValue(LAST_NAME);
    }

    public void setLastValue(Object value) {
        this.storeValue(LAST_NAME, value);
    }


    public void storeValue(String name, Object value) {
        name = name.trim().toUpperCase();
        this.saved.put(name, value);

    }


    public boolean hasValue(String name) {
        name = name.trim().toUpperCase();
        return this.saved.containsKey(name);
    }


}
