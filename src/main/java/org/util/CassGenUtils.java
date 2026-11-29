package org.util;

public class CassGenUtils {

    public static boolean hasValue(String value) {
        if (value == null) {
            return false;
        }

        return value.trim().length() > 0;

    }

}
