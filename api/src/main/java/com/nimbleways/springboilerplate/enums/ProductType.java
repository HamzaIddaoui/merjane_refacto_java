package com.nimbleways.springboilerplate.enums;

import com.nimbleways.springboilerplate.exception.IncorrectProductTypeException;

public enum ProductType {
    NORMAL("NORMAL"),
    EXPIRABLE("EXPIRABLE"),
    SEASONAL("SEASONAL");

    private String type;
    ProductType(String type) {
        this.type = type;
    }

    public String type(){
        return type;
    }

    public static ProductType fromType(String type){
        return switch (type) {
            case "NORMAL" -> NORMAL;
            case "EXPIRABLE" -> EXPIRABLE;
            case "SEASONAL" -> SEASONAL;
            default -> throw new IncorrectProductTypeException(type);
        };
    }


}
