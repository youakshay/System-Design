package org.example.Entities;

import org.example.Service.CoffeeVendingService;
import org.example.Service.InventoryService;

import java.util.*;

public class Cappuccino implements Coffee{
    Map<Ingredient, Integer> recipee = new HashMap<>();
    InventoryService inventoryService = InventoryService.getInstance();

    public Cappuccino() {
        recipee.put(Ingredient.MILK, 100);
        recipee.put(Ingredient.WATER, 20);
        recipee.put(Ingredient.FOAM, 10);
        recipee.put(Ingredient.BEANS, 10);
    }

    @Override
    public void serveCoffee() {
        System.out.println("Cappuccino served...");
    }

    @Override
    public Map<Ingredient, Integer> getRecipee() {
        return recipee;
    }
}
