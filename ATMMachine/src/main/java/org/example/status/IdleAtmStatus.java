package org.example.status;

import org.example.AtmMachine;

public class IdleAtmStatus extends AtmStatus{

    public IdleAtmStatus(AtmMachine machine){
        super(machine);
    }
    @Override
    public void insertCard(long cardNumber){
        this.cardNo = cardNumber;
        System.out.println("Card Inserted!!");
        machine.setStatus(new CardEnteredStatus(machine));
    }

    @Override
    public void enterPin(int pin){
        System.out.println("Enter card First!!!!");
    }

    @Override
    public void withdrawMoney(int money){
        System.out.println("Enter card and authenticate to withdraw!!!");
    }
}
