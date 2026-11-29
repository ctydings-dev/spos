package org.util;

import java.util.UUID;

public class CassGenUtils {

    public static boolean hasValue(String value) {
        if (value == null) {
            return false;
        }

        return value.trim().length() > 0;

    }


    public static UUID toUUID(String key) {
        key = key.trim();
        return UUID.fromString(key);
    }

}
