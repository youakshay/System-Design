public class Dice {
    int noOFDice;

    public Dice(int noOFDice) {
        this.noOFDice = noOFDice;
    }

    public int run() {
        return (int)(noOFDice * Math.random() * (6-1+1)) + 1;
    }
}
