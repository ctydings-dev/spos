package org.console.command;

import org.dto.SaleCreationLineItemDTO;
import org.server.db.InventoryPrice;
import org.server.db.Sku;
import org.server.db.SkuPrice;

import java.util.List;

public class AddSaleItemCommand extends Command {
    private CreateSaleCommand creator;


    public AddSaleItemCommand(CreateSaleCommand creator) {

        super(creator.getTerminal());
        this.creator = creator;
    }


    @Override
    public String getCommandName() {
        return "ADD_TO_SALE";
    }

    private SkuPrice getSkuPrice(String skuCode) {

        Sku sku = Sku.getSku(skuCode);
        if (sku == null) {
            throw new IllegalArgumentException("No sku " + skuCode + " found!");
        }
        List<SkuPrice> availablePrices = InventoryPrice.getSkuPrices(this.creator.getSourceInventory(), sku);

        if (availablePrices.size() < 1) {
            throw new IllegalArgumentException("This SKU has no associated prices!");
        }
        return InventoryPrice.getMaxSkuPrice(this.creator.getSourceInventory(), sku);
    }


    @Override
    public boolean execute(List<CommandArgument> args) {

        if (args.size() < 2) {
            this.getTerminal().println("Must provide SKU and qty!");
        }

        SaleCreationLineItemDTO item = new SaleCreationLineItemDTO();
        item.adjustment = 0;

        String skuCode = args.get(0).toString();
        item.qty = Integer.parseInt(args.get(0).toString());
        item.skuPrice = getSkuPrice(skuCode).toDTO();

        if (args.size() > 2) {
            item.adjustment = Double.parseDouble(args.get(2).toString());
        }
        this.creator.getDTO().items.add(item);

        return true;

    }

}
