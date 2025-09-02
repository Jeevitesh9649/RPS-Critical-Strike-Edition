public class Rules {
    public static int getWinner(String player, String ai) {
        if (player.equals(ai)) return 0;

        switch (player) {
            case "rock":
                return (ai.equals("scissors")) ? 1 : -1;
            case "paper":
                return (ai.equals("rock")) ? 1 : -1;
            case "scissors":
                return (ai.equals("paper")) ? 1 : -1;
        }
        return -1;
    }
}
