package org.example.Service;

import org.example.Entities.Coffee;
import org.example.Entities.Ingredient;

import java.util.*;

public class InventoryService {
    public static InventoryService instance;
    Map<Ingredient, Integer> inventoryCapacity = new HashMap<>();

    private InventoryService() {
        refillInventory();
    }

    public void refillInventory() {
        inventoryCapacity.put(Ingredient.MILK, 1000);
        inventoryCapacity.put(Ingredient.BEANS, 100);
        inventoryCapacity.put(Ingredient.WATER, 1000);
        inventoryCapacity.put(Ingredient.FOAM, 100);
    }

    public static InventoryService getInstance() {
        if(instance == null) {
            synchronized (InventoryService.class){
                if(instance == null){
                    instance = new InventoryService();
                }
            }
        }
        return instance;
    }

    public boolean testAvailability(Coffee coffee) {
        for(Map.Entry<Ingredient, Integer> entry: coffee.getRecipee().entrySet()){
            if(inventoryCapacity.get(entry.getKey()) < entry.getValue()){
                return false;
            }
        }
        return true;
    }

    public void useIngredient(Coffee coffee) {
        for(Map.Entry<Ingredient, Integer> entry: coffee.getRecipee().entrySet()){
            Ingredient ingredient = entry.getKey();
            int quantity = entry.getValue();
            inventoryCapacity.put(ingredient, inventoryCapacity.get(ingredient) - quantity);
        }
    }

}
