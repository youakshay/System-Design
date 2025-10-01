import java.util.Scanner;

public class Main {


    public static void main(String[] args) {
        System.out.println("Welcome to the game");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter size of the Board!!");
        int size = input.nextInt();
        System.out.println("Enter number of dices!!");
        int noOfDices = input.nextInt();
        SnakeAndLadderGame snakeAndLadderGame = new SnakeAndLadderGame(size, noOfDices);
        snakeAndLadderGame.play();
        input.close();
    }
}
