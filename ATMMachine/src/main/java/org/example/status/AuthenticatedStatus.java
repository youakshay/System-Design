package org.example.status;

import org.example.AtmMachine;

public class AuthenticatedStatus extends AtmStatus{
    public AuthenticatedStatus(AtmMachine machine){
        super(machine);
    }
    @Override
    public void insertCard(long cardNo){
        System.out.println("Card Already Inserted.. Enter PIN now!!");
    }

    @Override
    public void enterPin(int pin){
        System.out.println("Pin already entered.. Withdraw money if you want");
    }

    @Override
    public void withdrawMoney(int money){
        bank.withdrawMoney(money, bank.cardToAccount(cardNo));
        System.out.println("Money Withdrawn Successfully!!!!");
        machine.setStatus(new IdleAtmStatus(machine));
    }
}
