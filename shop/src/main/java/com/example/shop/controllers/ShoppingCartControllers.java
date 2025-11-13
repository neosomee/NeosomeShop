package com.example.shop.controllers;

import com.example.shop.services.ShoppingCartServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/store/order")
public class ShoppingCartControllers {

    private final ShoppingCartServices shoppingCartServices;

    @Autowired
    public ShoppingCartControllers(final ShoppingCartServices shoppingCartServices) {
        this.shoppingCartServices = shoppingCartServices;
    }

    @GetMapping(path = "/add")
    public String addItems(@RequestParam(value="item") List<Integer> items) {
        this.shoppingCartServices.addItems(items);
        return "Successful added products";
    }

    @GetMapping(path = "/get")
    public List<Integer> getItems() {
        return shoppingCartServices.getItems();
    }
}
