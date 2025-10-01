package org.example.Service;

import org.example.Entity.Account;
import org.example.Entity.Card;

import java.util.HashMap;
import java.util.Map;

public class BankingService {
    Map<Long, Account> accountNoToAccount= new HashMap<>();
    Map<Long, Long> cardToAccount = new HashMap<>();

    public BankingService() {

    }

    public int checkBalance(Long accountNo){
        if(!accountNoToAccount.containsKey(accountNo)){
            System.out.println("Account does not exist!!!");
            return -1;
        }
        return accountNoToAccount.get(accountNo).getBalance();
    }

    public void withdrawMoney(int money, Long accountNo){
        if(!accountNoToAccount.containsKey(accountNo)){
            System.out.println("Account does not exist!!!");
            return;
        }
        Account account = accountNoToAccount.get(accountNo);
        int balance = account.getBalance();
        if(balance < money){
            System.out.println("Account does not have enough money!!!");
            return;
        }else{
            // withdraw
            account.setBalance(balance - money);
        }
    }

    public long addAccount(String username) {
        long min = 1000L, max = 20000L;
        long accountNo = min +  (long)(Math.random() * (max - min + 1));
        Account account = new Account(username, accountNo);
        accountNoToAccount.put(accountNo, account);
        return accountNo;
    }

    public Card generateAtmCard(long accountNO) {
        if(!accountNoToAccount.containsKey(accountNO)){
            System.out.println("No account found with this number");
            return new Card(-1, -1);
        }
        Account account = accountNoToAccount.get(accountNO);
        Card card = account.generateAtm();
        cardToAccount.put(card.cardNumber, accountNO);
        return card;
    }

    public boolean verify(long cardNo, int pin) {
        Account account = accountNoToAccount.get(cardToAccount.get(cardNo));
        return account.card.pin == pin;
    }

    public long cardToAccount(long cardNo){
        return cardToAccount.get(cardNo);
    }
}
