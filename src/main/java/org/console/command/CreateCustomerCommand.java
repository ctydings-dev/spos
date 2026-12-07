package org.console.command;

import org.console.Terminal;
import org.dto.CustomerDTO;
import org.server.db.Customer;
import org.server.webservice.CustomerService;

import java.util.List;

public class CreateCustomerCommand extends Command {

    public CreateCustomerCommand(Terminal terminal) {
        super(terminal);

    }


    @Override
    public String getCommandName() {
        return "CREATE_CUSTOMER";
    }


    private CustomerDTO createSource(List<CommandArgument> source) {
        CustomerDTO ret = new CustomerDTO();
        int index = 0;
        if (source.size() == 4) {
            ret.code = source.get(0).getValue().toString();
            index++;
        }
        ret.firstName = source.get(index).getValue().toString();
        index++;
        ret.middleName = source.get(index).getValue().toString();
        index++;
        ret.lastName = source.get(index).getValue().toString();
        return ret;
    }


    @Override
    public boolean execute(List<CommandArgument> args) {

        if (args.size() != 3 || args.size() != 4) {
            throw new IllegalArgumentException("Must have 3 (first, middle, last) or 4 (code, first, middle, last) arguments.");
        }

        CustomerService service = new CustomerService();
        Customer cust = service.createCustomer(this.createSource(args));
        this.getTerminal().setLastValue(cust.getCode());
        return true;
    }
}
