package org.console;

import java.util.List;

public class LineElementList extends LineElement {

    private List<LineElement> arguments;

    public LineElementList(List<LineElement> args) {
        this.arguments = args;

    }

    protected int getArgumentLength() {
        int ret = 0;

        for (int x = 0; x < arguments.size(); x++) {
            ret += arguments.get(x).getLength();
        }
        if (arguments.size() > 1) {
            ret += arguments.size() - 1;
        }
        return ret;
    }

    public int getLength() {
        return getArgumentLength();
    }

    public List<LineElement> getElements() {
        return this.arguments;
    }

}
