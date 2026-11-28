package org.dto;

public class SkuDTO extends ActiveBaseDTO{

    public String sku;

    public String upc;

    public String description;

    public String mfgCode;




    public SkuDTO(){


    }

    public SkuDTO(ActiveBaseDTO base){
        super(base);
    }



}
