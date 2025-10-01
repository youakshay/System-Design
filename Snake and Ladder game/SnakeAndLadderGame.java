import java.util.*;

public class SnakeAndLadderGame {
    private final GameBoard gameBoard;
    private final Dice dice;
    private List<User> users = new ArrayList<>();
    private Deque<User> pool = new ArrayDeque<>();


    public SnakeAndLadderGame(int sizeOfBoard,
                              int noOfDices) {
        this.gameBoard = new GameBoard(sizeOfBoard);
        this.dice = new Dice(noOfDices);
    }

    public void play() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of players!!");
        int noOfPlayers = input.nextInt();
        input.nextLine();

        for(int i=1;i<=noOfPlayers;i++) {

            System.out.println("Enter Username of player "+i);
            String username = input.nextLine();
            System.out.println("Enter Full Name of player "+i);
            String fullName = input.nextLine();
            User user = new User(username, fullName);
            users.add(user);
            pool.addLast(user);
        }

        while(pool.size() > 1) {
            User currUser = pool.pollFirst();
            System.out.println("Its " + currUser.fullname + " Turn!!!");
            int diceValue = dice.run();
            System.out.println("You got a " + diceValue);
            int newLocation = currUser.currLocation + diceValue;
            System.out.println("Your new postion " + newLocation);

            for(Jumper jumper: gameBoard.jumpers) {
                if(jumper.from == newLocation){
                    newLocation = jumper.to;
                    if(jumper.from < jumper.to) {
                        System.out.println("Wow you got a ladder!!!");
                    }else{
                        System.out.println("Ooops!! you got a snake bite!!");
                    }
                }
            }
            System.out.println("Your new position is "+ newLocation);

            if(newLocation == gameBoard.size) {
                System.out.println(currUser.fullname + "Won");
            }else if(newLocation < gameBoard.size) {
                currUser.currLocation = newLocation;
                pool.addLast(currUser);
            }else {
                pool.addLast(currUser);
            }
        }

    }

}
