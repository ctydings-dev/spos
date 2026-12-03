package org.console.command;

public class StringCommandArgument extends CommandArgument {

    public StringCommandArgument(String value) {
        super(value);
    }

    public String toString() {
        return this.getValue().toString();
    }

}
