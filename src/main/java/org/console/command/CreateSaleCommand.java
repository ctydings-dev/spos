package org.console.command;

import org.console.Terminal;
import org.dto.InventoryDTO;
import org.dto.SaleCreationDTO;
import org.server.db.Customer;
import org.server.db.Inventory;
import org.server.db.Sale;

import java.util.List;

public class CreateSaleCommand extends Command {


    SaleCreationDTO dto;

    private InventoryDTO source;

    public CreateSaleCommand(Terminal terminal, InventoryDTO source) {
        super(terminal);
        this.dto = null;
        this.source = source;
    }

    public InventoryDTO getSource() {
        return this.source;
    }


    public SaleCreationDTO getDTO() {
        return this.dto;
    }

    public void clearDTO() {
        this.dto = null;
    }

    public boolean hasDTO() {
        return this.getDTO() != null;
    }

    @Override
    public String getCommandName() {
        return "CREATE_SALE";
    }


    public Inventory getSourceInventory() {
        return Inventory.getInventory(this.source);
    }


    private void createSale(List<CommandArgument> source) {
        Customer cust = Customer.getCustomerByCode(source.get(0).toString());

        String code = Sale.createCode();

        String saleName = code;

        String saleDesc = "";

        for (int index = 1; index < source.size() - 1; index++) {


            String name = source.get(index).getValue().toString();
            String value = source.get(index).getValue().toString();

            if (name.equalsIgnoreCase("CODE")) {
                code = value;
            }


            if (name.equalsIgnoreCase("name")) {
                saleName = value;
            }

            if (name.equalsIgnoreCase("DESC")) {
                saleDesc = value;
            }
        }

        this.dto = new SaleCreationDTO();
        dto.buyer = Inventory.getInventoryForCustomer(cust).toDTO();
        dto.seller = this.getSourceInventory().toDTO();
        dto.code = code;
        dto.description = saleDesc;
        dto.name = saleName;
    }


    @Override
    public boolean execute(List<CommandArgument> args) {

        if (args.size() < 1) {
            this.getTerminal().println("No customer provided! Will attempt to use last entry");
            args.add(this.getTerminal().getLastValue());
        }

        this.createSale(args);
        //  this.getTerminal().setLastValue(created.getCode());
        return true;
    }
}