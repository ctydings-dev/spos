package org.server.db;

import java.util.UUID;

public class Logger {


    public static void addLog(String tableName, LogType type, String message) {

        User user = new User(DBObject.getCurrentUser());

        Log toAdd = new Log(tableName, user, type, message);

        toAdd.save();
    }

    public static void addLog(String tableName, UUID row, LogType type, String message) {

        User user = new User(DBObject.getCurrentUser());

        Log toAdd = new Log(tableName, row, user, type, message);

        toAdd.save();
    }


}
