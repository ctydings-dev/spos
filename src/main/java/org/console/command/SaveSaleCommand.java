package org.console.command;

import org.bl.SaleManager;
import org.server.db.Sale;

import java.util.List;

public class SaveSaleCommand extends Command {

    private CreateSaleCommand creator;

    public SaveSaleCommand(CreateSaleCommand cmd) {
        super(cmd.getTerminal());
        this.creator = cmd;

    }


    @Override
    public String getCommandName() {
        return "SAVE_SALE";
    }


    @Override
    public boolean execute(List<CommandArgument> args) {

        if (this.creator.hasDTO() == false) {
            throw new IllegalArgumentException("No sale has been created to save!");
        }


        SaleManager mgr = new SaleManager(this.creator.getDTO());
        Sale processed = mgr.processSale();
        this.getTerminal().setLastValue(processed.getCode());
        this.creator.clearDTO();

        return true;
    }
}