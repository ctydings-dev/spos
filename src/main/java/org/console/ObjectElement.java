package org.console;

public class ObjectElement extends LineElement {
    private Object value;

    public ObjectElement(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return this.value;
    }

    public int getLength() {
        return 0;
    }
}
