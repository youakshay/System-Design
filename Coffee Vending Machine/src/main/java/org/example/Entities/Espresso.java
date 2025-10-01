package org.example.Entities;

import org.example.Service.InventoryService;

import java.util.HashMap;
import java.util.Map;

public class Espresso implements Coffee{
    Map<Ingredient, Integer> recipee = new HashMap<>();
    InventoryService inventoryService = InventoryService.getInstance();

    public Espresso() {
        recipee.put(Ingredient.MILK, 0);
        recipee.put(Ingredient.WATER, 100);
        recipee.put(Ingredient.FOAM, 0);
        recipee.put(Ingredient.BEANS, 10);
    }

    @Override
    public void serveCoffee() {
        System.out.println("Espresso served...");
    }

    @Override
    public Map<Ingredient, Integer> getRecipee() {
        return recipee;
    }

}
