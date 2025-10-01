package org.example.Entity;

public class Account {
    public Card card;
    String username;
    long accountNumber;
    int balance;

    public Account(String username, long accountNumber){
        this.username = username;
        this.accountNumber = accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance){
        this.balance = balance;
    }

    public Card generateAtm(){
        long min = 1000L, max = 20000L;
        long cardNo = min + (long)(Math.random() * (max - min + 1));
        int pin = 1000 + (int)(Math.random() * (9999 - 1000 + 1));
        this.card = new Card(cardNo, pin);
        return this.card;
    }
}
