package org.console;

public class LineCommand extends LineElement {


    private LineElementList arguments;

    private String name;

    public LineCommand(String name) {
        this.name = name;
    }

    public LineCommand(String name, LineElementList args) {
        this.arguments = args;
        this.name = name;
    }


    public String getName() {
        return this.name;
    }


    public int getLength() {
        return this.getName().length() + this.arguments.getLength();
    }

    public LineElementList getArgs() {
        return this.arguments;
    }

    public LineElement execute() {
        return new LineStringElement("");
    }


}
