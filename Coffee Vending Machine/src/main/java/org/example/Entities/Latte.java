package org.example.Entities;

import org.example.Service.InventoryService;

import java.util.HashMap;
import java.util.Map;

public class Latte implements Coffee{
    Map<Ingredient, Integer> recipee = new HashMap<>();
    InventoryService inventoryService = InventoryService.getInstance();

    public Latte() {
        recipee.put(Ingredient.MILK, 100);
        recipee.put(Ingredient.WATER, 20);
        recipee.put(Ingredient.FOAM, 10);
        recipee.put(Ingredient.BEANS, 8);
    }

    @Override
    public void serveCoffee() {
        System.out.println("Latte served...");
    }

    @Override
    public Map<Ingredient, Integer> getRecipee() {
        return recipee;
    }

}
