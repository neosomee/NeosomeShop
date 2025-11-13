package com.example.shop.services;

import com.example.shop.ShoppingCart;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ShoppingCartServices {
    private final ShoppingCart shoppingCart;

    public ShoppingCartServices(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void addItems(List<Integer> ids) {
        this.shoppingCart.addItem(ids);
    }

    public List<Integer> getItems() {
        return this.shoppingCart.getItems();
    }
}

