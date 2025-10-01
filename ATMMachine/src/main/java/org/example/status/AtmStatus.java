package org.example.status;

import org.example.AtmMachine;
import org.example.Service.BankingService;

public abstract class AtmStatus {
    BankingService bank;
    public AtmMachine machine;
    long cardNo;
    int pin;

    public AtmStatus(AtmMachine machine){
        this.machine = machine;
        this.bank = new BankingService();
    }

    public long getCardNo() {
        return cardNo;
    }

    public void setCardNo(long cardNo) {
        this.cardNo = cardNo;
    }

    public abstract void insertCard(long cardNo);
    public abstract void enterPin(int pin);
    public abstract void withdrawMoney(int money);
}
