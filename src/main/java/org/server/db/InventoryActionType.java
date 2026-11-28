package org.server.db;

public enum InventoryActionType {

   ADDITION(true), DELETION(false),SALE_IN(true), SALE_OUT(false),SHIPMENT_IN(true), SHIPMENT_OUT(false), CORRECTION(false), TRANSFER(true), PURCHASE_ORDER(true) ;


   private boolean isAddition;

    InventoryActionType(boolean isAddition){
      this.isAddition = isAddition;
   }

   public int convertQty(int qty){
       if( this.isAddition  == true){
          return qty;
       }

       return qty* -1;
   }


   public boolean isPO() {
        return this == PURCHASE_ORDER;
   }


}
