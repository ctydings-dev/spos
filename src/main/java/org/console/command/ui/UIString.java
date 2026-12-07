package org.console.command.ui;

import java.util.ArrayList;
import java.util.List;

public class UIString {

    private String value;

    public UIString(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }

    public int getLength() {
        return this.getValue().length();
    }

    public int getSplit(int start) {
        return getSplit(start, 0);
    }


    public int getSplit(int start, int ignore) {
        String sub = this.getValue().substring(ignore, start);
        if (sub.indexOf(' ') < 1) {
            return start;
        }


        while (start > 1) {

            if (this.getValue().charAt(start) == ' ') {
                return start;
            }
            start--;
        }

        if (start < 1) {
            return 1;
        }

        return start;
    }


    public String substring(int start, int end) {
        return this.getValue().substring(start, end);
    }

    public String substring(int start) {
        return this.getValue().substring(start, this.getLength());
    }


    public List<String> getFormatted(int size) {
        int total = this.getLength() / size + 1;
        List<String> ret = new ArrayList();
        if (total == 1) {
            ret.add(this.getValue());
            return ret;
        }

        int ignore = 0;
        String sub = "";
        while (this.getLength() - ignore > size) {
            int split = this.getSplit(ignore, ignore + size);
            sub = this.substring(ignore, split);
            ret.add(sub);
            ignore = split;
        }


        sub = this.substring(ignore);

        if (sub.length() > 0) {
            ret.add(sub);
        }


        return ret;
    }


}
