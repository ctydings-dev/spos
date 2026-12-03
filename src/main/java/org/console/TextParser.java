package org.console;

import java.util.ArrayList;
import java.util.List;

public class TextParser {

    private char comment;

    private char escape;

    private char caller;

    private char parenOpen;

    private char parenClose;

    private char argument;

    public static final char DEFAULT_COMMENT = '\'';

    public static final char DEFAULT_ESCAPE = '\\';

    public static final char DEFAULT_CALLER = '.';

    public static final char DEFAULT_PAREN_OPEN = '(';
    public static final char DEFAULT_ARGUMENT = ',';


    public static final char DEFAULT_PAREN_CLOSE = ')';


    private Terminal terminal;


    public TextParser(Terminal terminal) {
        this.escape = DEFAULT_ESCAPE;
        this.comment = DEFAULT_COMMENT;
        this.terminal = terminal;
        this.caller = DEFAULT_CALLER;
        this.parenOpen = DEFAULT_PAREN_OPEN;
        this.parenClose = DEFAULT_PAREN_CLOSE;
        this.argument = DEFAULT_ARGUMENT;
    }


    public TextParser(Terminal terminal, char escape, char comment, char caller, char parenOpen, char parenClose, char argument) {
        this.escape = escape;
        this.comment = comment;
        this.terminal = terminal;
        this.caller = caller;
        this.parenOpen = parenOpen;
        this.parenClose = parenClose;
        this.argument = argument;
    }


    public TextParser clone() {

        return new TextParser(terminal, escape, comment, caller, parenOpen, parenClose, argument);

    }

    public boolean isCaller(char toCheck) {
        return toCheck == this.caller;
    }

    public boolean isEscape(char toCheck) {
        return toCheck == this.escape;
    }

    public boolean isComment(char toCheck) {
        return toCheck == this.comment;
    }

    public boolean isArgument(char toCheck) {
        return argument == toCheck;
    }

    public boolean isParenOpen(char toCheck) {
        return toCheck == this.parenOpen;

    }

    public boolean isParenClose(char toCheck) {
        return toCheck == this.parenClose;
    }


    public LineElement parseLine(String line) {
        boolean escapeMode = false;
        boolean paramMode = false;
        boolean commentMode = false;
        boolean isCommand = false;
        int index = 0;
        String bank = "";
        LineCommand subCommand = null;
        List<LineElement> args = new ArrayList();
        String commandName = "";
        LineElement sub = null;

        while (index < line.length()) {

            char pos = line.charAt(index);

            if (escapeMode == true) {
                bank += pos;
                index++;
                continue;
            }

            if (commentMode == true) {
                if (this.isComment(pos) == true) {

                    if (bank.length() > 0) {
                        args.add(new LineStringElement(bank, commentMode));
                    }
                    commentMode = false;
                    bank = "";
                    index++;
                    continue;
                }
                bank += pos;
                index++;
                continue;
            } else {
                if (this.isComment(pos) == true) {
                    index++;
                    commentMode = true;
                    continue;
                }


            }


            if (this.isArgument(pos) == true) {
                if (subCommand != null) {
                    args.add(subCommand);

                    index++;
                    continue;
                }

                if (bank.length() > 0) {
                    args.add(new LineStringElement(bank, commentMode));
                }
                bank = "";
                index++;
                continue;
            }

            if (this.isCaller(pos) == true) {
                commandName = bank;
                bank = "";
                index++;
                continue;
            }

            if (this.isParenClose(pos) == true) {
                index++;
                break;
            }

            if (this.isParenOpen(pos) == true) {
                index++;
                String subCommandLine = line.substring(index);
                TextParser subParser = this.clone();
                sub = subParser.parseLine(subCommandLine);
                index += sub.getLength();
                args.add(sub);
                LineElementList argList = new LineElementList(args);
                if (sub instanceof LineElementList) {
                    argList = (LineElementList) sub;
                }

                LineCommand cmd = new LineCommand(bank.trim(), argList);
                return cmd;
            }


            bank += pos;
            index++;

        }

        if (args.size() > 0) {
            if (bank.length() > 0) {
                args.add(new LineStringElement(bank, commentMode));
            }
            return new LineElementList(args);
        }

        return new LineStringElement(bank, commentMode);
    }


}
