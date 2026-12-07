package org.console.command.ui;

import java.util.ArrayList;
import java.util.List;

public class UIController {

    private int width;

    private int height;

    public List<UIString> content;

    public Printable printer;


    public String input;

    public UIController(int width, int height) {
        this.content = new ArrayList<>();
        this.width = width;
        this.height = height;
        this.input = "";
    }


    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public String getInput() {
        return this.input;
    }


    public List<UIString> getOutput() {
        return this.content;
    }


    public void addToOutput(String toAdd) {
        this.getOutput().add(new UIString(toAdd));
    }


    public void clearInput() {
        this.input = "";
    }


    public void appendInput(String toAdd) {
        this.input += toAdd;
    }

    public String[] getContent() {

        String[] ret = new String[1];

        ret[0] = this.getInput();


        for (int index = this.getOutput().size() - 1; index >= 0; index--) {
            UIString element = this.getOutput().get(index);
            ret = addOutput(element, ret, this.getWidth(), this.getHeight());
            if (ret.length >= this.getHeight()) {
                return ret;
            }
        }
        return ret;
    }


    private static String[] addOutput(UIString element, String[] toSave, int width, int maxSize) {

        List<String> formatted = element.getFormatted(width);

        while (toSave.length + formatted.size() > maxSize) {
            if (formatted.size() == 0) {
                return toSave;
            }
            formatted.removeFirst();
        }

        String[] ret = new String[toSave.length + formatted.size()];


        for (int index = 0; index < formatted.size(); index++) {
            ret[index] = formatted.get(index);
        }


        for (int index = 0; index < toSave.length; index++) {
            ret[index + formatted.size()] = toSave[index];
        }


        return ret;
    }


}
