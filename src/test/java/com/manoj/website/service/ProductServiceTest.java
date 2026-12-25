package com.manoj.website.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceTest {
    public StoreService service=new StoreService();
    @Test
    void validPrice(){
        Double price=100.00;
        assertDoesNotThrow(()->service.validatePrice(price));
    }
    @Test
    void invalidPrice(){
        Double price=-100.0;
        assertThrows(IllegalArgumentException.class,()->service.validatePrice(price));
    }

}