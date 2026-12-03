package org.console;

public class LineStringElement extends LineElement {
    private String content;

    private boolean isQuote;

    public LineStringElement(String content) {
        this.content = content;
        this.isQuote = false;
    }


    public LineStringElement(String content, boolean isQuote) {
        this.content = content;
        this.isQuote = isQuote;
    }


    public boolean isQuote() {
        return this.isQuote;
    }

    public int getLength() {
        return this.getContent().length();
    }

    public String getContent() {
        return this.content;
    }


    @Override
    public String toString() {
        return this.getContent();
    }

}
