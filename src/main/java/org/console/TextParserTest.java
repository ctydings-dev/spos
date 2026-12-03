package org.console;

import org.console.command.CreateCustomerCommand;

public class TextParserTest {


    public static void test1() {

        TextParser parser = new TextParser(null);
        String line = "test()";


        LineElement parsed;
        //= parser.parseLine(line);


        line = "test(hello_dolly)";

        //  parsed = parser.parseLine(line);


        Terminal testTerminal = new Terminal();

        testTerminal.addCommand(new CreateCustomerCommand(testTerminal));
        line = "create_customer('A',TEST,'CUSTOMER')";
        parsed = parser.parseLine(line);

        testTerminal.executeCmd((LineCommand) parsed);

        System.out.println("DONE");
    }


}
