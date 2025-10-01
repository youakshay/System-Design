package org.example;

import org.example.status.AtmStatus;
import org.example.status.IdleAtmStatus;

public class AtmMachine {
    AtmStatus currentStatus;

    public AtmMachine() {
        currentStatus = new IdleAtmStatus(this);
    }

    public void withdrawMoney(int money){
        currentStatus.withdrawMoney(money);
    }

    public void enterPin(int pin){
        currentStatus.enterPin(pin);
    }

    public void insertCard(long cardNo){
        currentStatus.insertCard(cardNo);
    }

    public void setStatus(AtmStatus status){
        this.currentStatus = status;
    }
}
