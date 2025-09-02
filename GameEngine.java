import java.util.Scanner;

public class GameEngine {
    private final Scanner scanner = new Scanner(System.in);
    private final ScoreBoard scoreBoard = new ScoreBoard();
    private final LeaderBoard leaderBoard = new LeaderBoard();

    public void startGame() {
        System.out.println("===============================");
        System.out.println(" ROCK PAPER SCISSORS XTREME 🎮");
        System.out.println("===============================");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        Player player = new Player(name);
        ComputerAI ai = new ComputerAI();

        boolean running = true;
        while (running) {
            System.out.println("\nChoose your move: rock / paper / scissors");
            System.out.println("Type 'exit' to quit.");
            String move = scanner.nextLine().toLowerCase();

            if (move.equals("exit")) {
                running = false;
                break;
            }

            String aiMove = ai.getMove();
            System.out.println("Computer chose: " + aiMove);

            int result = Rules.getWinner(move, aiMove);

            if (result == 1) {
                player.winRound();
                System.out.println("🎉 You Win this round!");
            } else if (result == -1) {
                player.loseRound();
                System.out.println("😢 You Lose this round!");
            } else {
                System.out.println("🤝 It's a Draw!");
            }

            PowerUp.applyPowerUps(player);
            scoreBoard.update(player);

            System.out.println("Current Score -> " + player.getName() +
                    ": " + player.getWins() + " | Computer: " + player.getLosses());

            if (player.getStreak() == 3) {
                System.out.println("⚡ Streak Bonus! Critical Strike next round!");
            }
        }

        leaderBoard.saveScore(player);
        leaderBoard.displayTopScores();
    }
}
