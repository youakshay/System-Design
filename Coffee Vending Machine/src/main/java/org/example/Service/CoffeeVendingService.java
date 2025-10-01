package org.example.Service;

import org.example.Entities.Cappuccino;
import org.example.Entities.Coffee;
import org.example.Entities.Espresso;

import java.util.Scanner;

public class CoffeeVendingService {
    InventoryService inventoryService = InventoryService.getInstance();
    PaymentService paymentService = new PaymentService();

    public CoffeeVendingService(){

    }

    public void dispenseCoffee() {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("Select coffee type from the menu");
            System.out.println("1. Cappuccino ");
            System.out.println("2. Espresso ");
            System.out.println("3. Latte ");
            System.out.println("4. Refill");


            int choice = input.nextInt();
            Coffee coffee;

            switch (choice){
                case 1:
                    coffee = new Cappuccino();
                    if(!inventoryService.testAvailability(coffee)) {
                        System.out.println("Please refill.. Not enough ingredients for this coffee...");
                    }else{
                        inventoryService.useIngredient(coffee);
                        coffee.serveCoffee();
                    }
                    break;
                case 2:
                    coffee = new Espresso();
                    if(!inventoryService.testAvailability(coffee)) {
                        System.out.println("Please refill.. Not enough ingredients for this coffee...");
                    }else{
                        inventoryService.useIngredient(coffee);
                        coffee.serveCoffee();
                    }
                    break;
                case 3:
                    coffee = new Espresso();
                    if(!inventoryService.testAvailability(coffee)) {
                        System.out.println("Please refill.. Not enough ingredients for this coffee...");
                    }else{
                        inventoryService.useIngredient(coffee);
                        coffee.serveCoffee();
                    }
                    break;
                case 4:
                    inventoryService.refillInventory();
                    break;
            }
        }
    }
}
