package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AtmMachine atmMachine = new AtmMachine();
        Scanner input = new Scanner(System.in);

        while(true) {
            int choice;
            System.out.println("1. Create account");
            System.out.println("2. Check balance");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Generate card");
            System.out.println("5. Add balance");
            System.out.println("6. Exit");
            System.out.println("Enter your choice");

            choice = input.nextInt();

            if(choice == 1){

            }else if(choice == 2){

            }else if(choice == 3){

            }else if(choice == 4){

            }else if(choice == 5){

            }else{
                break;
            }
        }

    }
}