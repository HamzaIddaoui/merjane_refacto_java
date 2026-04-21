package com.nimbleways.springboilerplate.exception;

import com.nimbleways.springboilerplate.enums.ProductType;

import java.util.Arrays;

public class IncorrectProductTypeException extends RuntimeException{

    public IncorrectProductTypeException(String productType){
    super(String.format("Unknown type '%s' expected one of these [%s]", productType, Arrays.toString(ProductType.values())));
    }
}
