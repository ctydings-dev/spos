package org.console;

import java.util.List;

public class LineElement {

    private int length;

    private List<String> subElements;

    public LineElement() {
        length++;
    }

    public LineElement(int length) {
        length++;
    }


    public int getLength() {
        return this.length;
    }

    public boolean hasSubElements() {
        return false;
    }

    public boolean isCommand() {
        return false;


    }

    public boolean isQuote() {
        return false;
    }
}
