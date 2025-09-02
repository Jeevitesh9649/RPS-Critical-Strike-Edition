import java.util.Random;

public class ComputerAI {
    private final String[] moves = {"rock", "paper", "scissors"};
    private final Random random = new Random();

    public String getMove() {
        return moves[random.nextInt(moves.length)];
    }
}
