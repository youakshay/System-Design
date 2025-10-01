package org.example.status;

import org.example.AtmMachine;

public class CardEnteredStatus extends AtmStatus{
    public CardEnteredStatus(AtmMachine machine){
        super(machine);
    }
    @Override
    public void insertCard(long cardNo){
        System.out.println("Card Already Inserted.. Enter PIN now!!");

    }

    @Override
    public void enterPin(int pin){
        if(bank.verify(cardNo, pin)){
            this.pin = pin;
            System.out.println("Pin verified");
        }else{
            System.out.println("Wrong pin entered!!!");
            return;
        }
        machine.setStatus(new AuthenticatedStatus(machine));
    }

    @Override
    public void withdrawMoney(int money){
        System.out.println("Enter PIN first to withdraw money");
    }
}
